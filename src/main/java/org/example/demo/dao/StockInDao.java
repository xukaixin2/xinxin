package org.example.demo.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.demo.entity.StockIn;
import org.example.demo.entity.StockInItem;

import java.util.List;

@Mapper
public interface StockInDao {
    List<StockIn> queryAll();
    StockIn queryById(@Param("id") Integer id);
    List<StockInItem> queryItemsByStockInId(@Param("stockInId") Integer stockInId);
    int insert(StockIn stockIn);
    int insertItems(@Param("stockInId") Integer stockInId, @Param("items") List<StockInItem> items);
}
