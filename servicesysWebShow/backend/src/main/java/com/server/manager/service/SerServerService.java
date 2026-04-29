package com.server.manager.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.server.manager.common.PageResult;
import com.server.manager.entity.SerServer;

import java.util.List;
import java.util.Map;

public interface SerServerService extends IService<SerServer> {

    PageResult<SerServer> selectServerPage(SerServer server, int pageNum, int pageSize);

    List<SerServer> selectServerList(SerServer server);

    boolean checkServerIpUnique(SerServer server);

    int insertServer(SerServer server);

    int updateServer(SerServer server);

    int deleteServerByIds(Long[] serverIds);

    boolean checkServerStatus(Long serverId);

    Map<String, Object> getServerStatus();

    List<Map<String, Object>> getServerUsageTrend();

    void updateServerUsage(Long id, java.math.BigDecimal cpuUsage, 
                            java.math.BigDecimal memoryUsage, java.math.BigDecimal diskUsage);
}
