package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.Account;
import com.example.entity.Permission;
import com.example.mapper.PermissionMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 公告信息表业务处理
 **/
@Service
public class PermissionService {

    @Resource
    private PermissionMapper permissionMapper;

    /**
     * 新增
     */
    public void add(Permission permission) {
        
    }

    /**
     * 删除
     */
    public void deleteById(Integer id) {
        permissionMapper.deleteById(id);
    }

    /**
     * 批量删除
     */
    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            permissionMapper.deleteById(id);
        }
    }

    /**
     * 修改
     */
    public void updateById(Permission permission) {
        permissionMapper.updateById(permission);
    }

    /**
     * 根据ID查询
     */
    public Permission selectById(Integer id) {
        return permissionMapper.selectById(id);
    }

    /**
     * 查询所有
     */
    public List<Permission> selectAll(Permission permission) {
        return permissionMapper.selectAll(permission);
    }

    /**
     * 分页查询
     */
    public PageInfo<Permission> selectPage(Permission permission, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Permission> list = permissionMapper.selectAll(permission);
        return PageInfo.of(list);
    }

}