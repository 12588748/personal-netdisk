package com.example.controller;

import com.example.common.Result;
import com.example.entity.FileTag;
import com.example.service.FileTagService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 公告信息表前端操作接口
 **/
@RestController
@RequestMapping("/fileTag")
public class FileTagController {

    @Resource
    private FileTagService fileTagService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody FileTag fileTag) {
        fileTagService.add(fileTag);
        return Result.success();
    }

    /**
     * 删除
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteById(@PathVariable Integer id) {
        fileTagService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        fileTagService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result updateById(@RequestBody FileTag fileTag) {
        fileTagService.updateById(fileTag);
        return Result.success();
    }

    /**
     * 根据ID查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        FileTag fileTag = fileTagService.selectById(id);
        return Result.success(fileTag);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(FileTag fileTag ) {
        List<FileTag> list = fileTagService.selectAll(fileTag);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(FileTag fileTag,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<FileTag> page = fileTagService.selectPage(fileTag, pageNum, pageSize);
        return Result.success(page);
    }

}