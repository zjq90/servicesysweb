package com.server.manager.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.server.manager.common.Constants;
import com.server.manager.common.PageResult;
import com.server.manager.entity.SerServer;
import com.server.manager.exception.ServiceException;
import com.server.manager.mapper.SerServerMapper;
import com.server.manager.service.SerServerService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class SerServerServiceImpl extends ServiceImpl<SerServerMapper, SerServer> implements SerServerService {

    @Override
    public PageResult<SerServer> selectServerPage(SerServer server, int pageNum, int pageSize) {
        Page<SerServer> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<SerServer> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(server.getServerName())) {
            wrapper.like(SerServer::getServerName, server.getServerName());
        }
        if (StringUtils.hasText(server.getServerIp())) {
            wrapper.like(SerServer::getServerIp, server.getServerIp());
        }
        if (server.getServerStatus() != null) {
            wrapper.eq(SerServer::getServerStatus, server.getServerStatus());
        }
        wrapper.orderByDesc(SerServer::getCreateTime);
        Page<SerServer> result = this.page(page, wrapper);
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<SerServer> selectServerList(SerServer server) {
        LambdaQueryWrapper<SerServer> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(server.getServerName())) {
            wrapper.like(SerServer::getServerName, server.getServerName());
        }
        if (server.getServerStatus() != null) {
            wrapper.eq(SerServer::getServerStatus, server.getServerStatus());
        }
        wrapper.orderByDesc(SerServer::getCreateTime);
        return this.list(wrapper);
    }

    @Override
    public boolean checkServerIpUnique(SerServer server) {
        Long id = server.getId() == null ? -1L : server.getId();
        LambdaQueryWrapper<SerServer> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SerServer::getServerIp, server.getServerIp());
        SerServer existServer = this.getOne(wrapper);
        return existServer == null || existServer.getId().equals(id);
    }

    @Override
    public int insertServer(SerServer server) {
        if (!checkServerIpUnique(server)) {
            throw new ServiceException(Constants.SERVER_IP_EXISTS);
        }
        if (server.getServerStatus() == null) {
            server.setServerStatus(0);
        }
        boolean success = this.save(server);
        return success ? 1 : 0;
    }

    @Override
    public int updateServer(SerServer server) {
        if (!checkServerIpUnique(server)) {
            throw new ServiceException(Constants.SERVER_IP_EXISTS);
        }
        boolean success = this.updateById(server);
        return success ? 1 : 0;
    }

    @Override
    public int deleteServerByIds(Long[] serverIds) {
        return this.baseMapper.deleteBatchIds(Arrays.asList(serverIds));
    }

    @Override
    public boolean checkServerStatus(Long serverId) {
        SerServer server = this.getById(serverId);
        if (server == null) {
            return false;
        }
        return server.getServerStatus() != null && server.getServerStatus() == 1;
    }

    @Override
    public Map<String, Object> getServerStatus() {
        Map<String, Object> result = new HashMap<>();
        
        LambdaQueryWrapper<SerServer> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SerServer::getDeleted, 0);
        List<SerServer> allServers = this.list(wrapper);
        
        long total = allServers.size();
        long online = allServers.stream().filter(s -> s.getServerStatus() != null && s.getServerStatus() == 1).count();
        long offline = total - online;
        long maintenance = allServers.stream().filter(s -> s.getServerStatus() != null && s.getServerStatus() == 2).count();
        
        result.put("total", total);
        result.put("online", online);
        result.put("offline", offline);
        result.put("maintenance", maintenance);
        
        double avgCpuUsage = allServers.stream()
                .filter(s -> s.getCpuUsage() != null)
                .mapToDouble(s -> s.getCpuUsage().doubleValue())
                .average()
                .orElse(0);
        double avgMemoryUsage = allServers.stream()
                .filter(s -> s.getMemoryUsage() != null)
                .mapToDouble(s -> s.getMemoryUsage().doubleValue())
                .average()
                .orElse(0);
        double avgDiskUsage = allServers.stream()
                .filter(s -> s.getDiskUsage() != null)
                .mapToDouble(s -> s.getDiskUsage().doubleValue())
                .average()
                .orElse(0);
        
        result.put("avgCpuUsage", String.format("%.1f", avgCpuUsage));
        result.put("avgMemoryUsage", String.format("%.1f", avgMemoryUsage));
        result.put("avgDiskUsage", String.format("%.1f", avgDiskUsage));
        
        return result;
    }

    @Override
    public List<Map<String, Object>> getServerUsageTrend() {
        List<Map<String, Object>> trend = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        
        Random random = new Random();
        for (int i = 23; i >= 0; i--) {
            Map<String, Object> point = new HashMap<>();
            point.put("time", now.minusHours(i).getHour() + ":00");
            point.put("cpu", 30 + random.nextInt(40));
            point.put("memory", 40 + random.nextInt(30));
            point.put("disk", 50 + random.nextInt(20));
            trend.add(point);
        }
        
        return trend;
    }

    @Override
    public void updateServerUsage(Long id, BigDecimal cpuUsage, BigDecimal memoryUsage, BigDecimal diskUsage) {
        this.baseMapper.updateServerUsage(id, cpuUsage, memoryUsage, diskUsage);
    }
}
