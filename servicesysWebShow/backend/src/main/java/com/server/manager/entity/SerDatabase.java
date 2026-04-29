package com.server.manager.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("ser_database")
public class SerDatabase implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String dbName;

    private String dbType;

    private String host;

    private Integer port;

    private String username;

    private String password;

    private String databaseName;

    private String connectionUrl;

    private Integer dbStatus;

    private Long totalSize;

    private Long usedSize;

    private Integer tableCount;

    private LocalDateTime lastCheckTime;

    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    private Integer deleted;
}
