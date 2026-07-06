package org.example.demo.web;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import org.example.demo.entity.Shop;
import org.example.demo.service.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/superadmin")
public class ShopController {
    @Autowired
    private ShopService shopService;

    @RequestMapping(value = "/listshop", method = RequestMethod.GET)
    private Map<String, Object> listShop(Integer areaId) {
        Map<String, Object> modelMap = new HashMap<>();
        List<Shop> list;
        if (areaId != null && areaId > 0) {
            list = shopService.getShopListByAreaId(areaId);
        } else {
            list = shopService.getShopList();
        }
        modelMap.put("shopList", list);
        return modelMap;
    }

    @RequestMapping(value = "/getshopbyid", method = RequestMethod.GET)
    private Map<String, Object> getShopById(Integer shopId) {
        Map<String, Object> modelMap = new HashMap<>();
        Shop shop = shopService.getShopById(shopId);
        modelMap.put("shop", shop);
        return modelMap;
    }

    @RequestMapping(value = "/getshopbyname", method = RequestMethod.GET)
    private Map<String, Object> getShopByName(String shopName) {
        Map<String, Object> modelMap = new HashMap<>();
        Shop shop = shopService.getShopByName(shopName);
        modelMap.put("shop", shop);
        return modelMap;
    }

    @RequestMapping(value = "/addshop", method = RequestMethod.POST)
    private Map<String, Object> addShop(@RequestBody Shop shop)
            throws JsonParseException, JsonMappingException, IOException {
        Map<String, Object> modelMap = new HashMap<>();
        modelMap.put("success", shopService.addShop(shop));
        return modelMap;
    }

    @RequestMapping(value = "/modifyshop", method = RequestMethod.POST)
    private Map<String, Object> modifyShop(@RequestBody Shop shop)
            throws JsonParseException, JsonMappingException, IOException {
        Map<String, Object> modelMap = new HashMap<>();
        modelMap.put("success", shopService.modifyShop(shop));
        return modelMap;
    }

    @RequestMapping(value = "/removeshop", method = RequestMethod.GET)
    private Map<String, Object> removeShop(Integer shopId) {
        Map<String, Object> modelMap = new HashMap<>();
        modelMap.put("success", shopService.deleteShop(shopId));
        return modelMap;
    }
}
