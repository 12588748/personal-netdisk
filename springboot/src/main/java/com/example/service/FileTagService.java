package com.example.service;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.example.entity.FileTag;
import com.example.mapper.FileTagMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.List;

/**
 * 网盘文件信息表业务处理
 **/
@Service
public class FileTagService {

    @Resource
    private FileTagMapper fileTagMapper;

    /**
     * 新增
     */
    public void add(FileTag fileTag) {
        fileTagMapper.insert(fileTag);
    }

    /**
     * 删除
     */
    public void deleteById(Integer id) {
        fileTagMapper.deleteById(id);
    }

    /**
     * 批量删除
     */
    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            fileTagMapper.deleteById(id);
        }
    }

    /**
     * 修改
     */
    public void updateById(FileTag fileTag) {
        fileTagMapper.updateById(fileTag);
    }

    /**
     * 根据ID查询
     */
    public FileTag selectById(Integer id) {
        FileTag fileTag=fileTagMapper.selectById(id);
        return fileTag;
    }


    /**
     * 查询所有
     */
    public List<FileTag> selectAll(FileTag fileTag) {
        List<FileTag> fileTagList = fileTagMapper.selectAll(fileTag);
        return fileTagList;
    }
    /**
     * 分页查询
     */
    public PageInfo<FileTag> selectPage(FileTag fileTag, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<FileTag> list = fileTagMapper.selectAll(fileTag);
        return PageInfo.of(list);
    }

}