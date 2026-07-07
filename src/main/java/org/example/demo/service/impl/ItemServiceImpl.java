package org.example.demo.service.impl;

import org.example.demo.dao.ItemDao;
import org.example.demo.entity.Item;
import org.example.demo.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {
    @Autowired
    private ItemDao itemDao;
    @Override
    public List<Item> getItemList() {
        return itemDao.queryItem();
    }

    @Override
    public List<Item> getItemListByItemId(int itemId) {
        return itemDao.queryItemByItemId(itemId);
    }

    @Override
    public Item getItemById(int itemId) {
        return itemDao.queryItemById(itemId);
    }

    @Override
    public Item getItemByName(String itemName) {
        return itemDao.queryItemByName(itemName);
    }

    @Override
    public boolean addItem(Item item) {
        return false;
    }

    @Override
    public boolean deleteItem(Item item) {
        return false;
    }

    @Transactional
    @Override
    public boolean modifyItem(Item item){
        return false;
    }
}
