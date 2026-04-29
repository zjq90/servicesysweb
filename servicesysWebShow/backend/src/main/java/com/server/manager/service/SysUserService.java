package com.server.manager.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.server.manager.common.PageResult;
import com.server.manager.dto.UserInfoDTO;
import com.server.manager.entity.SysUser;

import java.util.List;

public interface SysUserService extends IService<SysUser> {

    PageResult<SysUser> selectUserPage(SysUser user, int pageNum, int pageSize);

    List<SysUser> selectUserList(SysUser user);

    SysUser selectUserByUsername(String username);

    boolean checkUsernameUnique(SysUser user);

    boolean checkPhoneUnique(SysUser user);

    boolean checkEmailUnique(SysUser user);

    int insertUser(SysUser user);

    int updateUser(SysUser user);

    int deleteUserByIds(Long[] userIds);

    int resetPwd(Long userId, String password);

    int updateUserStatus(Long userId, Integer status);

    String login(String username, String password);

    UserInfoDTO getUserInfo(Long userId);

    boolean changePwd(Long userId, String oldPassword, String newPassword);
}
