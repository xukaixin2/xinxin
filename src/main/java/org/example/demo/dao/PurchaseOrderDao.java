package org.example.demo.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.demo.entity.PurchaseOrder;
import org.example.demo.entity.PurchaseOrderItem;

import java.util.List;

@Mapper
public interface PurchaseOrderDao {
    /* ── 订单主表 ── */
    List<PurchaseOrder> queryAll();
    PurchaseOrder queryById(@Param("orderId") Integer orderId);
    List<PurchaseOrderItem> queryItemsByOrderId(@Param("orderId") Integer orderId);
    int insertOrder(PurchaseOrder order);
    int updateOrder(PurchaseOrder order);
    int updateStatus(@Param("orderId") Integer orderId, @Param("status") String status);

    /* ── 订单明细 ── */
    int insertItems(@Param("orderId") Integer orderId, @Param("items") List<PurchaseOrderItem> items);
    int deleteItemsByOrderId(@Param("orderId") Integer orderId);
}
