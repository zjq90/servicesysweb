package com.server.manager.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.server.manager.entity.SysUserRole;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {

    int deleteUserRoleByUserId(@Param("userId") Long userId);

    int deleteUserRoleByUserIds(@Param("userIds") Long[] userIds);

    List<SysUserRole> selectUserRoleListByUserId(@Param("userId") Long userId);
}
