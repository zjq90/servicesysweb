package com.server.manager.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.server.manager.entity.SerDatabase;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SerDatabaseMapper extends BaseMapper<SerDatabase> {

    List<SerDatabase> selectDatabaseList(SerDatabase database);

    int updateDbStatus(@Param("id") Long id, @Param("status") Integer status);
}
