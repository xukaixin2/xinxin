package org.example.demo.dao;

import org.example.demo.entity.Area;

import java.util.List;

public interface AreaDao {
    /**列出区域列表**/
    List<Area> queryArea();
    /**根据ID查询**/
    Area queryAreaById(int areaId);
    /**插入区域信息**/
    int insertArea(Area area);
    /**更新区域信息**/
    int updateArea(Area area);
    /**删除区域信息**/
    int deleteArea(int areaId);
    List<Area> queryAreaByName(String areaName);

}
