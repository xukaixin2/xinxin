package org.example.demo.controller;

import org.example.demo.dao.InventoryLogDao;
import org.example.demo.dao.StockInDao;
import org.example.demo.entity.StockIn;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/superadmin/stock")
public class StockInController {
    @Autowired
    private StockInDao stockInDao;
    @Autowired
    private InventoryLogDao inventoryLogDao;

    @GetMapping("/in/list")
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("stockInList", stockInDao.queryAll());
        return result;
    }

    @GetMapping("/in/detail")
    public Map<String, Object> detail(@RequestParam Integer id) {
        Map<String, Object> result = new HashMap<>();
        StockIn stockIn = stockInDao.queryById(id);
        if (stockIn != null) {
            stockIn.setItems(stockInDao.queryItemsByStockInId(id));
        }
        result.put("success", true);
        result.put("stockIn", stockIn);
        return result;
    }

    @GetMapping("/log/list")
    public Map<String, Object> logList(
            @RequestParam(required = false) Integer itemId,
            @RequestParam(required = false) Integer shopId) {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("logList", inventoryLogDao.queryAll(itemId, shopId));
        return result;
    }

    @GetMapping("/current")
    public Map<String, Object> currentStock(@RequestParam Integer itemId,
                                            @RequestParam Integer shopId) {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("stockQty", inventoryLogDao.getCurrentStock(itemId, shopId));
        return result;
    }
}
