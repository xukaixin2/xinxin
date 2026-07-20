package org.example.demo.controller;

import org.example.demo.dao.SupplierDao;
import org.example.demo.entity.Supplier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/superadmin/supplier")
public class SupplierController {
    @Autowired
    private SupplierDao supplierDao;

    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("supplierList", supplierDao.queryAll());
        return result;
    }

    @GetMapping("/search")
    public Map<String, Object> search(@RequestParam String keyword) {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("supplierList", supplierDao.queryByKeyword(keyword));
        return result;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody Supplier supplier) {
        Map<String, Object> result = new HashMap<>();
        supplierDao.insert(supplier);
        result.put("success", true);
        result.put("supplierId", supplier.getSupplierId());
        return result;
    }

    @PostMapping("/update")
    public Map<String, Object> update(@RequestBody Supplier supplier) {
        Map<String, Object> result = new HashMap<>();
        supplierDao.update(supplier);
        result.put("success", true);
        return result;
    }

    @PostMapping("/disable")
    public Map<String, Object> disable(@RequestParam Integer id) {
        Map<String, Object> result = new HashMap<>();
        supplierDao.updateStatus(id, "禁用");
        result.put("success", true);
        return result;
    }

    @PostMapping("/enable")
    public Map<String, Object> enable(@RequestParam Integer id) {
        Map<String, Object> result = new HashMap<>();
        supplierDao.updateStatus(id, "正常");
        result.put("success", true);
        return result;
    }
}
