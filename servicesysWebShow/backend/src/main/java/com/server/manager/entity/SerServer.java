package com.server.manager.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("ser_server")
public class SerServer implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String serverName;

    private String serverIp;

    private Integer serverPort;

    private String username;

    private String password;

    private String privateKey;

    private String osType;

    private Integer cpuCount;

    private Long totalMemory;

    private Long totalDisk;

    private Integer serverStatus;

    private BigDecimal cpuUsage;

    private BigDecimal memoryUsage;

    private BigDecimal diskUsage;

    private LocalDateTime lastCheckTime;

    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    private Integer deleted;
}
