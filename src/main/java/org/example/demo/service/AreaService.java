package org.example.demo.service;

import org.example.demo.entity.Area;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface AreaService {
    List<Area> getAreaList();
    Area getAreaById(int areaId);
    boolean modifyArea(Area area);
    List<Area> getAreaListByName(String areaName);

    @Transactional
        //加上事务控制  当抛出RuntimeException异常  事务就会回滚
    boolean addArea(Area area);

    boolean deleteArea(int areaId);

}
