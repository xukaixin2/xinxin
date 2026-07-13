package org.example.demo.service.impl;

import org.example.demo.dao.ItemDao;
import org.example.demo.entity.Item;
import org.example.demo.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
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
    public List<Item> getItemListByName(String itemName) {
        return itemDao.queryItemByName(itemName);
    }

    @Override
    public List<Item> getItemListByCode(String itemCode) {
        return itemDao.queryItemByCode(itemCode);
    }

    @Transactional
    @Override
    public boolean addItem(Item item) {
        if (item.getItemCode() == null || item.getItemName() == null) {
            throw new RuntimeException("物品编码和名称不能为空");
        }
        item.setEditDate(new Date());
        item.setLastEditDate(new Date());
        try {
            int effectNum = itemDao.insertItem(item);
            return effectNum > 0;
        } catch (Exception e) {
            throw new RuntimeException("添加物品失败：" + e.getMessage());
        }
    }


    @Override
    public boolean deleteItem(int itemId) {
        if(itemId>0){
            try {
                int effectNum = itemDao.deleteItem(itemId);
                if(effectNum>0)
                {
                    return  true;
                }else {
                    throw new RuntimeException("删除失败");
                }
            }
            catch (Exception e){
                throw new RuntimeException("");
            }
        }
        else {
            throw new RuntimeException("");
        }
    }

    @Transactional
    @Override
    public boolean modifyItem(Item item){
        if(item.getItemId()!=null&&item.getItemId()>0){
            item.setLastEditDate(new Date());
            try {
                int effectNum = itemDao.updateItem(item);
                if(effectNum>0)
                {
                    return  true;
                }else {
                    throw new RuntimeException("");
                }
            }
            catch (Exception e){
                throw new RuntimeException("");
            }
        }
        else {
            throw new RuntimeException("");
        }
    }
}
