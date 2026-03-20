package com.example.mapper;

import com.example.entity.Permission;

import java.util.List;

/**
 * 操作permission相关数据接口
*/
public interface PermissionMapper {

    /**
      * 新增
    */
    int insert(Permission permission);

    /**
      * 删除
    */
    int deleteById(Integer id);

    /**
      * 修改
    */
    int updateById(Permission permission);

    /**
      * 根据ID查询
    */
    Permission selectById(Integer id);

    /**
      * 查询所有
    */
    List<Permission> selectAll(Permission permission);

}