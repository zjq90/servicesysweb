-- 系统管理模块表

-- 用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    nickname VARCHAR(50),
    email VARCHAR(100),
    phone VARCHAR(20),
    avatar VARCHAR(255),
    dept_id BIGINT,
    status TINYINT DEFAULT 1 COMMENT '1:正常 0:禁用',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 角色表
CREATE TABLE IF NOT EXISTS sys_role (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    role_name VARCHAR(50) NOT NULL,
    role_key VARCHAR(50) NOT NULL UNIQUE,
    sort INT DEFAULT 0,
    status TINYINT DEFAULT 1 COMMENT '1:正常 0:禁用',
    remark VARCHAR(500),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 用户角色关联表
CREATE TABLE IF NOT EXISTS sys_user_role (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    UNIQUE KEY uk_user_role (user_id, role_id)
);

-- 菜单表
CREATE TABLE IF NOT EXISTS sys_menu (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    menu_name VARCHAR(50) NOT NULL,
    parent_id BIGINT DEFAULT 0,
    sort INT DEFAULT 0,
    path VARCHAR(200),
    component VARCHAR(255),
    query_param VARCHAR(255),
    route_name VARCHAR(50),
    is_frame TINYINT DEFAULT 1 COMMENT '1:是外链 0:否外链',
    is_cache TINYINT DEFAULT 0 COMMENT '1:缓存 0:不缓存',
    menu_type VARCHAR(10) COMMENT 'M:目录 C:菜单 F:按钮',
    visible TINYINT DEFAULT 1 COMMENT '1:显示 0:隐藏',
    status TINYINT DEFAULT 1 COMMENT '1:正常 0:禁用',
    perms VARCHAR(100),
    icon VARCHAR(100),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 角色菜单关联表
CREATE TABLE IF NOT EXISTS sys_role_menu (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    role_id BIGINT NOT NULL,
    menu_id BIGINT NOT NULL,
    UNIQUE KEY uk_role_menu (role_id, menu_id)
);

-- 部门表
CREATE TABLE IF NOT EXISTS sys_dept (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    parent_id BIGINT DEFAULT 0,
    ancestors VARCHAR(500),
    dept_name VARCHAR(50) NOT NULL,
    sort INT DEFAULT 0,
    leader VARCHAR(50),
    phone VARCHAR(20),
    email VARCHAR(100),
    status TINYINT DEFAULT 1 COMMENT '1:正常 0:禁用',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 岗位表
CREATE TABLE IF NOT EXISTS sys_post (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    post_code VARCHAR(64) NOT NULL,
    post_name VARCHAR(50) NOT NULL,
    sort INT DEFAULT 0,
    status TINYINT DEFAULT 1 COMMENT '1:正常 0:禁用',
    remark VARCHAR(500),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 用户岗位关联表
CREATE TABLE IF NOT EXISTS sys_user_post (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    post_id BIGINT NOT NULL,
    UNIQUE KEY uk_user_post (user_id, post_id)
);

-- 字典类型表
CREATE TABLE IF NOT EXISTS sys_dict_type (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    dict_name VARCHAR(100) NOT NULL,
    dict_type VARCHAR(100) NOT NULL UNIQUE,
    status TINYINT DEFAULT 1 COMMENT '1:正常 0:禁用',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 字典数据表
CREATE TABLE IF NOT EXISTS sys_dict_data (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    dict_type VARCHAR(100) NOT NULL,
    dict_label VARCHAR(100) NOT NULL,
    dict_value VARCHAR(100) NOT NULL,
    css_class VARCHAR(100),
    list_class VARCHAR(100),
    sort INT DEFAULT 0,
    status TINYINT DEFAULT 1 COMMENT '1:正常 0:禁用',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 定时任务表
CREATE TABLE IF NOT EXISTS sys_job (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    job_name VARCHAR(100) NOT NULL,
    job_group VARCHAR(100) DEFAULT 'DEFAULT',
    invoke_target VARCHAR(500) NOT NULL,
    cron_expression VARCHAR(100) NOT NULL,
    misfire_policy VARCHAR(20) DEFAULT '3',
    concurrent TINYINT DEFAULT 1 COMMENT '1:允许 0:禁止',
    status TINYINT DEFAULT 1 COMMENT '1:正常 0:暂停',
    remark VARCHAR(500),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 定时任务日志表
CREATE TABLE IF NOT EXISTS sys_job_log (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    job_id BIGINT NOT NULL,
    job_name VARCHAR(100) NOT NULL,
    job_group VARCHAR(100) NOT NULL,
    invoke_target VARCHAR(500) NOT NULL,
    job_message VARCHAR(2000),
    status TINYINT DEFAULT 1 COMMENT '1:成功 0:失败',
    exception_info VARCHAR(2000),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 系统监控模块表

-- 在线用户表
CREATE TABLE IF NOT EXISTS sys_user_online (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    session_id VARCHAR(100) NOT NULL UNIQUE,
    user_id BIGINT,
    username VARCHAR(50),
    ip_address VARCHAR(50),
    login_location VARCHAR(100),
    browser VARCHAR(100),
    os VARCHAR(100),
    login_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_access_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status TINYINT DEFAULT 1 COMMENT '1:在线 0:离线'
);

-- 操作日志表
CREATE TABLE IF NOT EXISTS sys_oper_log (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(50),
    business_type INT DEFAULT 0,
    method VARCHAR(200),
    request_method VARCHAR(10),
    operator_type INT DEFAULT 0,
    oper_name VARCHAR(50),
    dept_name VARCHAR(50),
    oper_url VARCHAR(255),
    oper_ip VARCHAR(50),
    oper_location VARCHAR(100),
    oper_param VARCHAR(2000),
    json_result VARCHAR(2000),
    status TINYINT DEFAULT 1 COMMENT '1:成功 0:失败',
    error_msg VARCHAR(2000),
    oper_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    cost_time BIGINT
);

-- 运维管理模块表

-- 服务器表
CREATE TABLE IF NOT EXISTS ser_server (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    server_name VARCHAR(100) NOT NULL,
    server_ip VARCHAR(50) NOT NULL,
    server_port INT DEFAULT 22,
    username VARCHAR(50),
    password VARCHAR(100),
    private_key VARCHAR(2000),
    os_type VARCHAR(50) COMMENT 'Linux/Windows',
    cpu_count INT,
    total_memory BIGINT COMMENT '单位:MB',
    total_disk BIGINT COMMENT '单位:GB',
    server_status TINYINT DEFAULT 0 COMMENT '0:离线 1:在线 2:维护中',
    cpu_usage DECIMAL(5,2),
    memory_usage DECIMAL(5,2),
    disk_usage DECIMAL(5,2),
    last_check_time TIMESTAMP,
    remark VARCHAR(500),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 应用管理表
CREATE TABLE IF NOT EXISTS ser_application (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    app_name VARCHAR(100) NOT NULL,
    app_type VARCHAR(50) COMMENT 'Java/Python/Node.js/其他',
    server_id BIGINT,
    deploy_path VARCHAR(255),
    log_path VARCHAR(255),
    start_script VARCHAR(500),
    stop_script VARCHAR(500),
    restart_script VARCHAR(500),
    port INT,
    health_check_url VARCHAR(255),
    app_status TINYINT DEFAULT 0 COMMENT '0:停止 1:运行中 2:异常',
    last_start_time TIMESTAMP,
    last_stop_time TIMESTAMP,
    remark VARCHAR(500),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 部署管理表
CREATE TABLE IF NOT EXISTS ser_deploy (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    deploy_name VARCHAR(100) NOT NULL,
    application_id BIGINT,
    version VARCHAR(50),
    package_path VARCHAR(255),
    deploy_type VARCHAR(50) COMMENT '全量/增量/回滚',
    deploy_status TINYINT DEFAULT 0 COMMENT '0:待部署 1:部署中 2:部署成功 3:部署失败',
    deploy_time TIMESTAMP,
    deploy_log TEXT,
    remark VARCHAR(500),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 部署备份表
CREATE TABLE IF NOT EXISTS ser_deploy_backup (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    backup_name VARCHAR(100) NOT NULL,
    application_id BIGINT,
    backup_path VARCHAR(255),
    backup_type VARCHAR(50) COMMENT '手动/定时',
    backup_status TINYINT DEFAULT 0 COMMENT '0:待备份 1:备份中 2:备份成功 3:备份失败',
    backup_time TIMESTAMP,
    backup_size BIGINT COMMENT '单位:KB',
    cron_expression VARCHAR(100),
    is_scheduled TINYINT DEFAULT 0 COMMENT '0:否 1:是',
    remark VARCHAR(500),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 数据库管理表
CREATE TABLE IF NOT EXISTS ser_database (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    db_name VARCHAR(100) NOT NULL,
    db_type VARCHAR(50) COMMENT 'MySQL/PostgreSQL/Oracle/SQL Server/H2',
    host VARCHAR(100),
    port INT,
    username VARCHAR(50),
    password VARCHAR(100),
    database_name VARCHAR(100),
    connection_url VARCHAR(500),
    db_status TINYINT DEFAULT 0 COMMENT '0:离线 1:在线',
    total_size BIGINT COMMENT '单位:MB',
    used_size BIGINT COMMENT '单位:MB',
    table_count INT,
    last_check_time TIMESTAMP,
    remark VARCHAR(500),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 数据库备份表
CREATE TABLE IF NOT EXISTS ser_db_backup (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    backup_name VARCHAR(100) NOT NULL,
    database_id BIGINT,
    backup_path VARCHAR(255),
    backup_type VARCHAR(50) COMMENT '手动/定时',
    backup_status TINYINT DEFAULT 0 COMMENT '0:待备份 1:备份中 2:备份成功 3:备份失败',
    backup_time TIMESTAMP,
    backup_size BIGINT COMMENT '单位:KB',
    cron_expression VARCHAR(100),
    is_scheduled TINYINT DEFAULT 0 COMMENT '0:否 1:是',
    remark VARCHAR(500),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 系统工具模块表

-- 代码生成配置表
CREATE TABLE IF NOT EXISTS gen_table (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    table_name VARCHAR(100) NOT NULL,
    table_comment VARCHAR(500),
    class_name VARCHAR(100) NOT NULL,
    tpl_category VARCHAR(50) DEFAULT 'crud',
    package_name VARCHAR(200),
    module_name VARCHAR(50),
    business_name VARCHAR(50),
    function_name VARCHAR(100),
    function_author VARCHAR(50),
    gen_type VARCHAR(20) DEFAULT '0' COMMENT '0:单表 1:主表 2:子表',
    gen_path VARCHAR(255) DEFAULT '/',
    options VARCHAR(1000),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 代码生成字段配置表
CREATE TABLE IF NOT EXISTS gen_table_column (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    table_id BIGINT NOT NULL,
    column_name VARCHAR(100) NOT NULL,
    column_comment VARCHAR(500),
    column_type VARCHAR(100),
    java_type VARCHAR(50),
    java_field VARCHAR(100) NOT NULL,
    is_pk TINYINT DEFAULT 0,
    is_required TINYINT DEFAULT 0,
    is_insert TINYINT DEFAULT 1,
    is_edit TINYINT DEFAULT 1,
    is_list TINYINT DEFAULT 1,
    is_query TINYINT DEFAULT 0,
    query_type VARCHAR(20) DEFAULT 'EQ',
    html_type VARCHAR(20) DEFAULT 'input',
    dict_type VARCHAR(100) DEFAULT '',
    sort INT DEFAULT 0,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 存储管理表
CREATE TABLE IF NOT EXISTS ser_storage (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    storage_name VARCHAR(100) NOT NULL,
    storage_type VARCHAR(50) COMMENT '本地/NAS/云存储',
    server_id BIGINT,
    total_capacity BIGINT COMMENT '单位:GB',
    used_capacity BIGINT COMMENT '单位:GB',
    mount_path VARCHAR(255),
    storage_path VARCHAR(255),
    status TINYINT DEFAULT 1 COMMENT '1:正常 0:异常',
    remark VARCHAR(500),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 邮件配置表
CREATE TABLE IF NOT EXISTS sys_mail_config (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    config_name VARCHAR(100) NOT NULL,
    host VARCHAR(100) NOT NULL,
    port INT NOT NULL,
    username VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL,
    from_address VARCHAR(100),
    ssl_enabled TINYINT DEFAULT 0,
    starttls_enabled TINYINT DEFAULT 1,
    status TINYINT DEFAULT 1 COMMENT '1:启用 0:禁用',
    remark VARCHAR(500),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 邮件发送记录表
CREATE TABLE IF NOT EXISTS sys_mail_log (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    config_id BIGINT,
    from_address VARCHAR(100),
    to_address VARCHAR(1000),
    cc_address VARCHAR(1000),
    subject VARCHAR(500),
    content TEXT,
    is_html TINYINT DEFAULT 0,
    status TINYINT DEFAULT 0 COMMENT '0:待发送 1:发送成功 2:发送失败',
    send_time TIMESTAMP,
    error_msg VARCHAR(1000),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 限流配置表
CREATE TABLE IF NOT EXISTS sys_rate_limit (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    limit_name VARCHAR(100) NOT NULL,
    limit_key VARCHAR(100) NOT NULL UNIQUE,
    limit_type VARCHAR(50) COMMENT 'IP/用户/接口',
    rate INT NOT NULL COMMENT '每秒允许的请求数',
    burst INT COMMENT '突发请求数',
    status TINYINT DEFAULT 1 COMMENT '1:启用 0:禁用',
    remark VARCHAR(500),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 创建索引
CREATE INDEX idx_sys_user_username ON sys_user(username);
CREATE INDEX idx_sys_user_dept ON sys_user(dept_id);
CREATE INDEX idx_sys_role_key ON sys_role(role_key);
CREATE INDEX idx_sys_menu_parent ON sys_menu(parent_id);
CREATE INDEX idx_sys_dept_parent ON sys_dept(parent_id);
CREATE INDEX idx_sys_dict_type ON sys_dict_data(dict_type);
CREATE INDEX idx_oper_log_time ON sys_oper_log(oper_time);
CREATE INDEX idx_server_ip ON ser_server(server_ip);
CREATE INDEX idx_app_server ON ser_application(server_id);
CREATE INDEX idx_deploy_app ON ser_deploy(application_id);