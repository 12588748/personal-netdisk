package com.example.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 公告信息表
 */
@Data
public class FileTag implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    private Integer id;
    /**
     * 标题
     */
    private String name;

}

