package com.example.entity;

import lombok.Data;

import java.io.Serializable;
@Data
public class DiskFiles implements Serializable {
    private static final long serialVersionUID=1L;
    private Integer id;
    private String name;
    private String folder;
    private String file;
    private Integer userId;
    private Integer tagId;
    private String type;

    private String userName;
    private String tagName;

    private String category;
    private Integer days;
    private Double size;
    private String createTime;
    private String updateTime;
    private Integer folderId;
    private Integer rootFolderId;
    private Boolean delete;
}
