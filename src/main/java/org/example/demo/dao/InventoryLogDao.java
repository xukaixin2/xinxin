package org.example.demo.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.demo.entity.InventoryLog;

import java.util.List;

@Mapper
public interface InventoryLogDao {
    int insert(InventoryLog log);

    /** 查指定物料+商店的当前库存（SUM） */
    Double getCurrentStock(@Param("itemId") Integer itemId, @Param("shopId") Integer shopId);

    Double sumQuantity(@Param("itemId") Integer itemId, @Param("shopId") Integer shopId);

    int updateItemStock(@Param("itemId") Integer itemId, @Param("stockQty") Double stockQty);

    /** 库存流水列表 */
    List<InventoryLog> queryAll(@Param("itemId") Integer itemId, @Param("shopId") Integer shopId);
}
