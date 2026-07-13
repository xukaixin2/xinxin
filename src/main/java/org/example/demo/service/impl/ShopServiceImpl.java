package org.example.demo.service.impl;

import org.example.demo.dao.ItemDao;
import org.example.demo.dao.ShopDao;
import org.example.demo.entity.Shop;
import org.example.demo.service.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
@Service
public class ShopServiceImpl implements ShopService {
    @Autowired
    private ShopDao shopDao;
    @Autowired
    private ItemDao itemDao;
    @Override
    public List<Shop> getShopList() {
        return shopDao.queryShop();
    }

    @Override
    public List<Shop> getShopListByAreaId(int areaId) {
        return shopDao.queryShopByAreaId(areaId);
    }

    @Override
    public Shop getShopById(int shopId) {
        return shopDao.queryShopById(shopId);
    }
    @Transactional
    @Override
    public boolean modifyShop(Shop shop) {
        if(shop.getShopId() !=null&&shop.getShopId() >0) {
            shop.setLastEditTime(new Date());

            try {
                int effectNum = shopDao.updateShop(shop);
                if (effectNum > 0) {
                    return true;
                } else {
                    throw new RuntimeException("更新商店信息失败");

                }
            } catch (Exception e) {
                throw new RuntimeException("商店信息更新失败" + e.toString());
            }
        }
        else
        {
            throw new RuntimeException("更新商店信息失败");

        }
    }
    @Override
    public List<Shop> getShopListByName(String shopName) {
        return shopDao.queryShopByName(shopName);
    }
    @Transactional
    @Override
    public boolean addShop(Shop shop) {
        if(shop.getShopName() == null || shop.getShopName().trim().isEmpty()) {
            throw new RuntimeException("商店名称不能为空！");
        }
        if(!getShopListByName(shop.getShopName()).isEmpty()) {
            throw new RuntimeException("商店名称【" + shop.getShopName() + "】已存在！");
        }
        shop.setCreateTime(new Date());
        shop.setLastEditTime(new Date()) ;
        try{
            int effectNum = shopDao.insertShop(shop);
            if(effectNum>0){
                return true;
            }else {
                throw new RuntimeException("插入商店信息失败：影响行数为0");
            }
        }
        catch (Exception e){
            throw new RuntimeException("商店信息添加失败：" + e.getMessage(), e);
        }
    }
    @Override
    public boolean deleteShop(int shopId)
    {
        if(shopId>0){
            try{
                itemDao.deleteItemByItemId(shopId);
                int effectNum = shopDao.deleteShop(shopId);
                if(effectNum>0)
                {
                    return  true;
                }else
                {
                    throw new RuntimeException("删除商店信息失败");
                }

            } catch (Exception e)
            {
                throw new RuntimeException("删除商店信息失败"+e.toString());
            }

        }
        else
        {
            throw new RuntimeException("商店ID信息不能为空");
        }
    }
}
