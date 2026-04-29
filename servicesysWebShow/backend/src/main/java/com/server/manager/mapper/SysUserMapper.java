package com.server.manager.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.server.manager.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {

    List<SysUser> selectUserList(SysUser user);

    SysUser selectUserByUsername(@Param("username") String username);

    int deleteUserByIds(@Param("userIds") Long[] userIds);

    int resetPwd(@Param("userId") Long userId, @Param("password") String password);

    int updateUserStatus(@Param("userId") Long userId, @Param("status") Integer status);
}
