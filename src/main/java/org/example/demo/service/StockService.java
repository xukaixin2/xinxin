package org.example.demo.service;

import org.example.demo.dao.InventoryLogDao;
import org.example.demo.entity.InventoryLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StockService {

    @Autowired
    private InventoryLogDao inventoryLogDao;

    /**
     * 入库（quantity 正数）/ 出库（quantity 负数）
     * 统一入口，由 Controller 直接调用
     */
    @Transactional
    public void stockIn(Integer itemId, Integer shopId, Double quantity,
                        String changeType, String refType, Integer refId,
                        Integer userId) {
        Double currentStock = inventoryLogDao.getCurrentStock(itemId, shopId);
        InventoryLog log = new InventoryLog();
        log.setItemId(itemId);
        log.setShopId(shopId);
        log.setChangeType(changeType);
        log.setChangeQuantity(quantity);
        log.setBeforeQuantity(currentStock);
        log.setAfterQuantity(currentStock + quantity);
        log.setRefType(refType);
        log.setRefId(refId);
        log.setCreateBy(userId);
        inventoryLogDao.insert(log);

        Double newStock = inventoryLogDao.sumQuantity(itemId, shopId);
        inventoryLogDao.updateItemStock(itemId, newStock);
    }

    /**
     * 出库（quantity 传正数，内部转负）
     */
    @Transactional
    public void stockOut(Integer itemId, Integer shopId, Double quantity,
                         String changeType, String refType, Integer refId,
                         Integer userId) {
        Double negQty = -Math.abs(quantity);
        Double currentStock = inventoryLogDao.getCurrentStock(itemId, shopId);
        InventoryLog log = new InventoryLog();
        log.setItemId(itemId);
        log.setShopId(shopId);
        log.setChangeType(changeType);
        log.setChangeQuantity(negQty);
        log.setBeforeQuantity(currentStock);
        log.setAfterQuantity(currentStock + negQty);
        log.setRefType(refType);
        log.setRefId(refId);
        log.setCreateBy(userId);
        inventoryLogDao.insert(log);

        Double newStock = inventoryLogDao.sumQuantity(itemId, shopId);
        inventoryLogDao.updateItemStock(itemId, newStock);
    }

}
