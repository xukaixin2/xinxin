package org.example.demo.dao;

import org.example.demo.entity.Item;

import java.util.List;

public interface ItemDao {
    List<Item> queryItem();//列出所有物品
    int insertItem(Item item);
    Item queryItemById(int itemId);
    List<Item> queryItemByItemId(int itemId);
    List<Item> queryItemByName(String itemName);
    List<Item> queryItemByCode(String itemCode);
    int deleteItem(int itemId);
    int updateItem(Item item);
    int deleteItemByItemId(int itemId);
}
