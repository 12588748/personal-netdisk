package com.example.mapper;

import com.example.entity.FileTag;

import java.util.List;

/**
 * 操作fileTag相关数据接口
 */
public interface FileTagMapper {

    /**
     * 新增
     */
    int insert(FileTag fileTag);

    /**
     * 删除
     */
    int deleteById(Integer id);

    /**
     * 修改
     */
    int updateById(FileTag fileTag);

    /**
     * 根据ID查询
     */
    FileTag selectById(Integer id);

    /**
     * 查询所有
     */
    List<FileTag> selectAll(FileTag fileTag);

    
}