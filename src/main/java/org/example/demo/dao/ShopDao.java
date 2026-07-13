package org.example.demo.dao;

import org.example.demo.entity.Shop;

import java.util.List;

public interface ShopDao {
  Shop queryShopById(int shopId);
  List<Shop> queryShop();//列举所有
  List<Shop> queryShopByAreaId(int areaId);
  int insertShop(Shop shop);
  int updateShop(Shop shop);
  List<Shop> queryShopByName(String shopName);
  int deleteShop(int shopId);
  int deleteShopByAreaId(int areaId);
}
