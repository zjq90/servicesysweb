package com.server.manager.common;

public interface Constants {

    String LOGIN_SUCCESS = "登录成功";
    String LOGIN_FAIL = "用户名或密码错误";
    String LOGOUT_SUCCESS = "退出成功";
    String NOT_PERMISSION = "没有权限，请联系管理员授权";
    String CAPTCHA_EXPIRED = "验证码已失效";
    String CAPTCHA_INVALID = "验证码错误";
    String USER_DISABLED = "账号已被停用，请联系管理员";
    String USER_DELETED = "账号已被删除，请联系管理员";
    String PASSWORD_NOT_MATCH = "原密码错误";
    String USERNAME_EXISTS = "用户名已存在";
    String PHONE_EXISTS = "手机号已存在";
    String EMAIL_EXISTS = "邮箱已存在";
    String ROLE_NAME_EXISTS = "角色名称已存在";
    String ROLE_KEY_EXISTS = "角色权限字符已存在";
    String DEPT_NAME_EXISTS = "部门名称已存在";
    String POST_NAME_EXISTS = "岗位名称已存在";
    String POST_CODE_EXISTS = "岗位编码已存在";
    String DICT_TYPE_EXISTS = "字典类型已存在";
    String SERVER_IP_EXISTS = "服务器IP已存在";
    String APP_NAME_EXISTS = "应用名称已存在";
    String DB_NAME_EXISTS = "数据库名称已存在";
    String STORAGE_NAME_EXISTS = "存储名称已存在";

    String DEFAULT_PASSWORD = "123456";
    String ADMIN_ROLE_KEY = "SUPER_ADMIN";
    String TOKEN_PREFIX = "Bearer ";
    String HEADER_AUTHORIZATION = "Authorization";
}
