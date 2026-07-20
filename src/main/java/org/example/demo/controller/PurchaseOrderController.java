package org.example.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.example.demo.dao.PurchaseOrderDao;
import org.example.demo.dao.StockInDao;
import org.example.demo.entity.PurchaseOrder;
import org.example.demo.entity.PurchaseOrderItem;
import org.example.demo.entity.StockIn;
import org.example.demo.entity.StockInItem;
import org.example.demo.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/superadmin/purchase")
public class PurchaseOrderController {
    @Autowired
    private PurchaseOrderDao purchaseOrderDao;
    @Autowired
    private StockInDao stockInDao;
    @Autowired
    private StockService stockService;

    private String genNo(String prefix) {
        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        return prefix + date + String.format("%03d", System.currentTimeMillis() % 1000);
    }

    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("orderList", purchaseOrderDao.queryAll());
        return result;
    }

    @GetMapping("/detail")
    public Map<String, Object> detail(@RequestParam Integer orderId) {
        Map<String, Object> result = new HashMap<>();
        PurchaseOrder order = purchaseOrderDao.queryById(orderId);
        if (order != null) {
            order.setItems(purchaseOrderDao.queryItemsByOrderId(orderId));
        }
        result.put("success", true);
        result.put("order", order);
        return result;
    }

    @PostMapping("/add")
    @Transactional
    public Map<String, Object> add(@RequestBody PurchaseOrder order,
                                   HttpServletRequest request) {
        Map<String, Object> result = new HashMap<>();
        HttpSession session = request.getSession(false);
        Integer userId = (Integer) session.getAttribute("userId");
        order.setOrderNo(genNo("PO"));
        order.setCreateBy(userId);
        if (order.getStatus() == null) order.setStatus("待审核");
        if (order.getTotalAmount() == null && order.getItems() != null) {
            double total = order.getItems().stream()
                    .mapToDouble(it -> it.getQuantity() * it.getUnitPrice()).sum();
            order.setTotalAmount(total);
        }
        purchaseOrderDao.insertOrder(order);
        if (order.getItems() != null && !order.getItems().isEmpty()) {
            purchaseOrderDao.insertItems(order.getOrderId(), order.getItems());
        }
        result.put("success", true);
        result.put("orderId", order.getOrderId());
        return result;
    }

    @PostMapping("/update")
    @Transactional
    public Map<String, Object> update(@RequestBody PurchaseOrder order) {
        Map<String, Object> result = new HashMap<>();
        purchaseOrderDao.updateOrder(order);
        // 明细：先删后插
        purchaseOrderDao.deleteItemsByOrderId(order.getOrderId());
        if (order.getItems() != null && !order.getItems().isEmpty()) {
            double total = order.getItems().stream()
                    .mapToDouble(it -> it.getQuantity() * it.getUnitPrice()).sum();
            order.setTotalAmount(total);
            purchaseOrderDao.updateOrder(order);
            purchaseOrderDao.insertItems(order.getOrderId(), order.getItems());
        }
        result.put("success", true);
        return result;
    }

    @PostMapping("/approve")
    @Transactional
    public Map<String, Object> approve(@RequestParam Integer orderId,
                                       HttpServletRequest request) {
        Map<String, Object> result = new HashMap<>();
        PurchaseOrder order = purchaseOrderDao.queryById(orderId);
        if (order == null) {
            result.put("success", false); result.put("msg", "订单不存在"); return result;
        }
        if (!"待审核".equals(order.getStatus())) {
            result.put("success", false); result.put("msg", "订单状态不是待审核，无法审核");
            return result;
        }
        HttpSession session = request.getSession(false);
        Integer userId = (Integer) session.getAttribute("userId");

        // 1. 生成入库单
        StockIn stockIn = new StockIn();
        stockIn.setStockInNo(genNo("SI"));
        stockIn.setOrderId(orderId);
        stockIn.setShopId(order.getShopId());
        stockIn.setStockInDate(LocalDate.now().toString());
        stockIn.setStatus("已入库");
        stockIn.setCreateBy(userId);

        List<PurchaseOrderItem> items = purchaseOrderDao.queryItemsByOrderId(orderId);
        List<StockInItem> siItems = new ArrayList<>();
        double totalQty = 0;
        for (PurchaseOrderItem it : items) {
            StockInItem si = new StockInItem();
            si.setItemId(it.getItemId());
            si.setQuantity(it.getQuantity());
            si.setUnitPrice(it.getUnitPrice());
            si.setAmount(it.getAmount());
            si.setSort(it.getSort());
            siItems.add(si);
            totalQty += it.getQuantity();
        }
        stockIn.setTotalQuantity(totalQty);
        stockIn.setTotalAmount(order.getTotalAmount());
        stockInDao.insert(stockIn);
        stockInDao.insertItems(stockIn.getStockInId(), siItems);

        // 2. 逐物料入库更新库存
        for (StockInItem si : siItems) {
            stockService.stockIn(si.getItemId(), stockIn.getShopId(), si.getQuantity(),
                    "采购入库", "purchase_order", orderId, userId);
        }

        // 3. 更新采购单状态
        purchaseOrderDao.updateStatus(orderId, "已入库");

        result.put("success", true);
        result.put("stockInId", stockIn.getStockInId());
        return result;
    }

    @PostMapping("/close")
    public Map<String, Object> close(@RequestParam Integer orderId) {
        Map<String, Object> result = new HashMap<>();
        PurchaseOrder order = purchaseOrderDao.queryById(orderId);
        if (!"待审核".equals(order.getStatus()) && !"已审核".equals(order.getStatus())) {
            result.put("success", false); result.put("msg", "只能关闭待审核或已审核状态的订单");
            return result;
        }
        purchaseOrderDao.updateStatus(orderId, "已关闭");
        result.put("success", true);
        return result;
    }

}
