package org.example.demo.service;


import org.example.demo.entity.Shop;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ShopService {
    List<Shop> getShopList();
    List<Shop> getShopListByAreaId(int areaId);
    Shop getShopById(int shopId);
    boolean modifyShop(Shop shop);
    List<Shop> getShopListByName(String shopName);

    @Transactional
        //加上事务控制  当抛出RuntimeException异常  事务就会回滚
    boolean addShop(Shop shop);

    boolean deleteShop(int shopId);
}
