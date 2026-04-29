package com.server.manager.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("ser_deploy_backup")
public class SerDeployBackup implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String backupName;

    private Long applicationId;

    private String backupPath;

    private String backupType;

    private Integer backupStatus;

    private LocalDateTime backupTime;

    private Long backupSize;

    private String cronExpression;

    private Integer isScheduled;

    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    private Integer deleted;

    @TableField(exist = false)
    private String appName;
}
