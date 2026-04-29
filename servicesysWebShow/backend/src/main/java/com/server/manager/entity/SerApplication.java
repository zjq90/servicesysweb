package com.server.manager.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("ser_application")
public class SerApplication implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String appName;

    private String appType;

    private Long serverId;

    private String deployPath;

    private String logPath;

    private String startScript;

    private String stopScript;

    private String restartScript;

    private Integer port;

    private String healthCheckUrl;

    private Integer appStatus;

    private LocalDateTime lastStartTime;

    private LocalDateTime lastStopTime;

    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    private Integer deleted;

    @TableField(exist = false)
    private String serverName;

    @TableField(exist = false)
    private String serverIp;
}
