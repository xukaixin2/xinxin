package org.example.demo.web;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.example.demo.entity.Item;
import org.example.demo.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/superadmin")

public class ItemController
{
    @Autowired
    private ItemService itemService;

    @RequestMapping(value = "/listitem", method = RequestMethod.GET)
    private Map<String, Object> listItem(Integer shopId, Integer pageNum, Integer pageSize) {
        Map<String, Object> modelMap = new HashMap<>();
        if (pageNum != null && pageSize != null) {
            PageHelper.startPage(pageNum, pageSize);
        }
        List<Item> list;
        if (shopId != null && shopId > 0) {
            list = itemService.getItemListByItemId(shopId);
        } else {
            list = itemService.getItemList();
        }
        if (pageNum != null && pageSize != null) {
            PageInfo<Item> pageInfo = new PageInfo<>(list);
            modelMap.put("itemList", list);
            modelMap.put("total", pageInfo.getTotal());
            modelMap.put("pageNum", pageInfo.getPageNum());
            modelMap.put("pageSize", pageInfo.getPageSize());
            modelMap.put("pages", pageInfo.getPages());
        } else {
            modelMap.put("itemList", list);
        }
        return modelMap;
    }

    @RequestMapping(value = "/getitembyid", method = RequestMethod.GET)
    private Map<String, Object> getItemById(Integer itemId) {
        Map<String, Object> modelMap = new HashMap<>();
        Item item = itemService.getItemById(itemId);
        modelMap.put("item", item);
        return modelMap;
    }

    @RequestMapping(value = "/getitembyname", method = RequestMethod.GET)
    private Map<String, Object> getItemByName(String itemName) {
        Map<String, Object> modelMap = new HashMap<>();
        List<Item> list = itemService.getItemListByName(itemName);
        modelMap.put("itemList", list);
        return modelMap;
    }

    @RequestMapping(value = "/getitembycode", method = RequestMethod.GET)
    private Map<String, Object> getItemByCode(String itemCode) {
        Map<String, Object> modelMap = new HashMap<>();
        List<Item> list = itemService.getItemListByCode(itemCode);
        modelMap.put("itemList", list);
        return modelMap;
    }

    @RequestMapping(value = "/additem", method = RequestMethod.POST)
    private Map<String, Object> addItem(@RequestBody Item item) {
        Map<String, Object> modelMap = new HashMap<>();
        modelMap.put("success", itemService.addItem(item));
        return modelMap;
    }

    @RequestMapping(value = "/modifyitem", method = RequestMethod.POST)
    private Map<String, Object> modifyItem(@RequestBody Item item) {
        Map<String, Object> modelMap = new HashMap<>();
        modelMap.put("success", itemService.modifyItem(item));
        return modelMap;
    }

    @RequestMapping(value = "/removeitem", method = RequestMethod.GET)
    private Map<String, Object> removeItem(Integer itemId) {
        Map<String, Object> modelMap = new HashMap<>();
        modelMap.put("success", itemService.deleteItem(itemId));
        return modelMap;
    }
}
