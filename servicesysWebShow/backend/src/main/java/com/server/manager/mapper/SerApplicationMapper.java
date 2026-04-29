package com.server.manager.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.server.manager.entity.SerApplication;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SerApplicationMapper extends BaseMapper<SerApplication> {

    List<SerApplication> selectApplicationList(SerApplication application);

    int updateAppStatus(@Param("id") Long id, @Param("status") Integer status);

    List<SerApplication> selectAppsByServerId(@Param("serverId") Long serverId);
}
