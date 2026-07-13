package org.example.demo.service;

import org.example.demo.entity.Item;

import java.util.List;

public interface ItemService {
    List<Item> getItemList();
    List<Item> getItemListByItemId(int itemId);
    Item getItemById(int itemId);
    List<Item> getItemListByName(String itemName);
    List<Item> getItemListByCode(String itemCode);
    boolean addItem(Item item);
    boolean deleteItem(int itemId);
    boolean modifyItem(Item item);

}
