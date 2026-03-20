package com.example.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 公告信息表
*/
@Data
public class Permission implements Serializable {
    private static final long serialVersionUID = 1L;

    /** ID */
    private Integer id;
    private Integer filesId;
    private Integer userId;
    private String level;
    private String userName;
    private String diskName;

}