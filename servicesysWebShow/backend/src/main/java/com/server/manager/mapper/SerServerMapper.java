package com.server.manager.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.server.manager.entity.SerServer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SerServerMapper extends BaseMapper<SerServer> {

    List<SerServer> selectServerList(SerServer server);

    int updateServerStatus(@Param("id") Long id, @Param("status") Integer status);

    int updateServerUsage(@Param("id") Long id, 
                           @Param("cpuUsage") java.math.BigDecimal cpuUsage,
                           @Param("memoryUsage") java.math.BigDecimal memoryUsage,
                           @Param("diskUsage") java.math.BigDecimal diskUsage);

    List<SerServer> selectOnlineServers();
}
