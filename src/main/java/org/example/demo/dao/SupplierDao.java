package org.example.demo.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.demo.entity.Supplier;

import java.util.List;

@Mapper

public interface SupplierDao {
    List<Supplier> queryAll();
    Supplier queryById(@Param("id") Integer id);
    List<Supplier> queryByKeyword(@Param("keyword") String keyword);
    int insert(Supplier supplier);
    int update(Supplier supplier);
    int updateStatus(@Param("id") Integer id, @Param("status") String status);
}
