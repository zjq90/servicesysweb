-- 初始化系统管理员用户 (密码: admin123，使用BCrypt加密)
MERGE INTO sys_user KEY(id) VALUES (1, 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5', '系统管理员', 'admin@example.com', '13800138000', '', 1, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 初始化部门
MERGE INTO sys_dept KEY(id) VALUES (1, 0, '0', '总公司', 0, '张总', '13800138001', 'ceo@example.com', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dept KEY(id) VALUES (2, 1, '0,1', '技术部', 1, '李经理', '13800138002', 'tech@example.com', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dept KEY(id) VALUES (3, 1, '0,1', '运维部', 2, '王经理', '13800138003', 'ops@example.com', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dept KEY(id) VALUES (4, 2, '0,1,2', '研发组', 1, '赵组长', '13800138004', 'dev@example.com', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dept KEY(id) VALUES (5, 3, '0,1,3', '服务器组', 1, '钱组长', '13800138005', 'server@example.com', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 初始化角色
MERGE INTO sys_role KEY(id) VALUES (1, '超级管理员', 'SUPER_ADMIN', 1, 1, '超级管理员角色，拥有所有权限', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_role KEY(id) VALUES (2, '系统管理员', 'SYSTEM_ADMIN', 2, 1, '系统管理员角色', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_role KEY(id) VALUES (3, '运维管理员', 'OPS_ADMIN', 3, 1, '运维管理员角色', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_role KEY(id) VALUES (4, '普通用户', 'GENERAL_USER', 4, 1, '普通用户角色', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 初始化用户角色关联
MERGE INTO sys_user_role KEY(id) VALUES (1, 1, 1);

-- 初始化菜单
-- 一级菜单
MERGE INTO sys_menu KEY(id) VALUES (1, '首页', 0, 1, '/', 'dashboard/index', '', 'Dashboard', 1, 0, 'C', 1, 1, 'dashboard:index', 'dashboard', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (2, '系统管理', 0, 2, '/system', '', '', 'System', 1, 0, 'M', 1, 1, '', 'system', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (3, '系统监控', 0, 3, '/monitor', '', '', 'Monitor', 1, 0, 'M', 1, 1, '', 'monitor', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (4, '运维管理', 0, 4, '/operation', '', '', 'Operation', 1, 0, 'M', 1, 1, '', 'operation', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (5, '系统工具', 0, 5, '/tool', '', '', 'Tool', 1, 0, 'M', 1, 1, '', 'tool', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 系统管理二级菜单
MERGE INTO sys_menu KEY(id) VALUES (10, '用户管理', 2, 1, 'user', 'system/user/index', '', 'SystemUser', 1, 0, 'C', 1, 1, 'system:user:list', 'user', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (11, '角色管理', 2, 2, 'role', 'system/role/index', '', 'SystemRole', 1, 0, 'C', 1, 1, 'system:role:list', 'peoples', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (12, '菜单管理', 2, 3, 'menu', 'system/menu/index', '', 'SystemMenu', 1, 0, 'C', 1, 1, 'system:menu:list', 'tree-table', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (13, '部门管理', 2, 4, 'dept', 'system/dept/index', '', 'SystemDept', 1, 0, 'C', 1, 1, 'system:dept:list', 'tree', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (14, '岗位管理', 2, 5, 'post', 'system/post/index', '', 'SystemPost', 1, 0, 'C', 1, 1, 'system:post:list', 'post', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (15, '字典管理', 2, 6, 'dict', 'system/dict/type/index', '', 'SystemDict', 1, 0, 'C', 1, 1, 'system:dict:list', 'dict', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (16, '任务调度', 2, 7, 'job', 'monitor/job/index', '', 'MonitorJob', 1, 0, 'C', 1, 1, 'monitor:job:list', 'job', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 系统监控二级菜单
MERGE INTO sys_menu KEY(id) VALUES (20, '在线用户', 3, 1, 'online', 'monitor/online/index', '', 'MonitorOnline', 1, 0, 'C', 1, 1, 'monitor:online:list', 'online', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (21, '操作日志', 3, 2, 'operlog', 'monitor/operlog/index', '', 'MonitorOperlog', 1, 0, 'C', 1, 1, 'monitor:operlog:list', 'log', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (22, '服务监控', 3, 3, 'server', 'monitor/server/index', '', 'MonitorServer', 1, 0, 'C', 1, 1, 'monitor:server:list', 'server', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (23, 'SQL监控', 3, 4, 'druid', 'monitor/druid/index', '', 'MonitorDruid', 1, 0, 'C', 1, 1, 'monitor:druid:list', 'druid', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 运维管理二级菜单
MERGE INTO sys_menu KEY(id) VALUES (30, '服务器管理', 4, 1, 'server', 'operation/server/index', '', 'OperationServer', 1, 0, 'C', 1, 1, 'operation:server:list', 'server', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (31, '应用管理', 4, 2, 'application', 'operation/application/index', '', 'OperationApplication', 1, 0, 'C', 1, 1, 'operation:application:list', 'app', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (32, '部署管理', 4, 3, 'deploy', 'operation/deploy/index', '', 'OperationDeploy', 1, 0, 'C', 1, 1, 'operation:deploy:list', 'deploy', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (33, '部署备份', 4, 4, 'backup', 'operation/backup/index', '', 'OperationBackup', 1, 0, 'C', 1, 1, 'operation:backup:list', 'backup', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (34, '数据库管理', 4, 5, 'database', 'operation/database/index', '', 'OperationDatabase', 1, 0, 'C', 1, 1, 'operation:database:list', 'database', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 系统工具二级菜单
MERGE INTO sys_menu KEY(id) VALUES (40, '代码生成', 5, 1, 'gen', 'tool/gen/index', '', 'ToolGen', 1, 0, 'C', 1, 1, 'tool:gen:list', 'code', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (41, '存储管理', 5, 2, 'storage', 'tool/storage/index', '', 'ToolStorage', 1, 0, 'C', 1, 1, 'tool:storage:list', 'storage', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (42, '邮件工具', 5, 3, 'mail', 'tool/mail/index', '', 'ToolMail', 1, 0, 'C', 1, 1, 'tool:mail:list', 'message', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_menu KEY(id) VALUES (43, '接口文档', 5, 4, 'swagger', 'tool/swagger/index', '', 'ToolSwagger', 1, 0, 'C', 1, 1, 'tool:swagger:list', 'swagger', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 初始化岗位
MERGE INTO sys_post KEY(id) VALUES (1, 'CEO', '首席执行官', 1, 1, '公司最高负责人', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_post KEY(id) VALUES (2, 'CTO', '技术总监', 2, 1, '技术部门负责人', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_post KEY(id) VALUES (3, 'OPS_MGR', '运维经理', 3, 1, '运维部门负责人', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_post KEY(id) VALUES (4, 'DEV', '开发工程师', 4, 1, '软件开发工程师', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_post KEY(id) VALUES (5, 'OPS', '运维工程师', 5, 1, '运维工程师', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 初始化字典类型
MERGE INTO sys_dict_type KEY(id) VALUES (1, '用户性别', 'sys_user_sex', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_type KEY(id) VALUES (2, '菜单状态', 'sys_show_hide', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_type KEY(id) VALUES (3, '系统开关', 'sys_normal_disable', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_type KEY(id) VALUES (4, '任务状态', 'sys_job_status', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_type KEY(id) VALUES (5, '服务器状态', 'ser_server_status', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_type KEY(id) VALUES (6, '应用状态', 'ser_app_status', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 初始化字典数据
MERGE INTO sys_dict_data KEY(id) VALUES (1, 'sys_user_sex', '男', '0', '', '', 1, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_data KEY(id) VALUES (2, 'sys_user_sex', '女', '1', '', '', 2, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_data KEY(id) VALUES (3, 'sys_user_sex', '未知', '2', '', '', 3, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

MERGE INTO sys_dict_data KEY(id) VALUES (4, 'sys_show_hide', '显示', '0', '', '', 1, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_data KEY(id) VALUES (5, 'sys_show_hide', '隐藏', '1', '', '', 2, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

MERGE INTO sys_dict_data KEY(id) VALUES (6, 'sys_normal_disable', '正常', '0', '', '', 1, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_data KEY(id) VALUES (7, 'sys_normal_disable', '停用', '1', '', '', 2, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

MERGE INTO sys_dict_data KEY(id) VALUES (8, 'sys_job_status', '正常', '0', '', '', 1, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_data KEY(id) VALUES (9, 'sys_job_status', '暂停', '1', '', '', 2, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

MERGE INTO sys_dict_data KEY(id) VALUES (10, 'ser_server_status', '离线', '0', '', 'info', 1, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_data KEY(id) VALUES (11, 'ser_server_status', '在线', '1', '', 'success', 2, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_data KEY(id) VALUES (12, 'ser_server_status', '维护中', '2', '', 'warning', 3, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

MERGE INTO sys_dict_data KEY(id) VALUES (13, 'ser_app_status', '停止', '0', '', 'info', 1, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_data KEY(id) VALUES (14, 'ser_app_status', '运行中', '1', '', 'success', 2, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_dict_data KEY(id) VALUES (15, 'ser_app_status', '异常', '2', '', 'danger', 3, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 初始化示例服务器数据
MERGE INTO ser_server KEY(id) VALUES (1, 'Web服务器01', '192.168.1.101', 22, 'root', '', '', 'Linux', 8, 32768, 500, 1, 45.5, 60.2, 45.0, CURRENT_TIMESTAMP, '主Web服务器', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO ser_server KEY(id) VALUES (2, 'Web服务器02', '192.168.1.102', 22, 'root', '', '', 'Linux', 8, 32768, 500, 1, 38.2, 55.0, 38.5, CURRENT_TIMESTAMP, '备Web服务器', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO ser_server KEY(id) VALUES (3, '数据库服务器01', '192.168.1.201', 22, 'root', '', '', 'Linux', 16, 65536, 2000, 1, 52.3, 75.8, 82.5, CURRENT_TIMESTAMP, '主数据库服务器', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO ser_server KEY(id) VALUES (4, '应用服务器01', '192.168.1.301', 22, 'root', '', '', 'Linux', 16, 65536, 1000, 1, 41.8, 68.3, 52.0, CURRENT_TIMESTAMP, '应用服务器', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO ser_server KEY(id) VALUES (5, '文件服务器01', '192.168.1.401', 22, 'root', '', '', 'Linux', 8, 32768, 5000, 0, 0.0, 0.0, 65.0, NULL, '文件存储服务器', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 初始化示例应用数据
MERGE INTO ser_application KEY(id) VALUES (1, '电商前台系统', 'Java', 1, '/opt/app/shop-front', '/opt/app/shop-front/logs', './start.sh', './stop.sh', './restart.sh', 8080, '/health', 1, CURRENT_TIMESTAMP, NULL, '电商前台应用', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO ser_application KEY(id) VALUES (2, '电商管理后台', 'Java', 2, '/opt/app/shop-admin', '/opt/app/shop-admin/logs', './start.sh', './stop.sh', './restart.sh', 8081, '/health', 1, CURRENT_TIMESTAMP, NULL, '电商管理后台', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO ser_application KEY(id) VALUES (3, 'API网关服务', 'Java', 4, '/opt/app/gateway', '/opt/app/gateway/logs', './start.sh', './stop.sh', './restart.sh', 9000, '/actuator/health', 1, CURRENT_TIMESTAMP, NULL, 'API网关服务', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO ser_application KEY(id) VALUES (4, '用户中心服务', 'Java', 4, '/opt/app/user-service', '/opt/app/user-service/logs', './start.sh', './stop.sh', './restart.sh', 8082, '/actuator/health', 0, NULL, CURRENT_TIMESTAMP, '用户中心微服务', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 初始化示例数据库数据
MERGE INTO ser_database KEY(id) VALUES (1, '电商主库', 'MySQL', '192.168.1.201', 3306, 'root', 'password', 'shop_db', 'jdbc:mysql://192.168.1.201:3306/shop_db', 1, 10240, 8560, 156, CURRENT_TIMESTAMP, '电商业务主数据库', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO ser_database KEY(id) VALUES (2, '用户中心库', 'MySQL', '192.168.1.201', 3306, 'root', 'password', 'user_db', 'jdbc:mysql://192.168.1.201:3306/user_db', 1, 5120, 3200, 45, CURRENT_TIMESTAMP, '用户中心数据库', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 初始化示例存储数据
MERGE INTO ser_storage KEY(id) VALUES (1, '主存储池', 'NAS', 5, 5000, 3250, '/mnt/nas_main', '/data/storage', 1, '主NAS存储池', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO ser_storage KEY(id) VALUES (2, '备份存储池', 'NAS', 5, 10000, 4500, '/mnt/nas_backup', '/data/backup', 1, '备份NAS存储池', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 初始化限流配置
MERGE INTO sys_rate_limit KEY(id) VALUES (1, '全局限流', 'global', 'IP', 100, 200, 1, '全局IP限流，每秒100请求', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_rate_limit KEY(id) VALUES (2, '登录接口限流', 'login', 'IP', 5, 10, 1, '登录接口限流，每秒5请求', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- 初始化示例定时任务
MERGE INTO sys_job KEY(id) VALUES (1, '服务器状态监控', 'SYSTEM', 'serverMonitorTask.checkServerStatus()', '0 */5 * * * ?', '3', 1, 1, '每5分钟检查一次服务器状态', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_job KEY(id) VALUES (2, '数据库备份任务', 'BACKUP', 'dbBackupTask.executeBackup()', '0 0 2 * * ?', '3', 0, 1, '每天凌晨2点执行数据库备份', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
MERGE INTO sys_job KEY(id) VALUES (3, '清理操作日志', 'SYSTEM', 'operLogTask.cleanExpiredLogs()', '0 0 3 * * ?', '3', 1, 1, '每天凌晨3点清理过期日志', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);