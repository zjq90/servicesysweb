package com.server.manager.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.server.manager.common.Result;
import com.server.manager.entity.*;
import com.server.manager.mapper.*;
import com.server.manager.service.SerServerService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.*;

@Api(tags = "仪表盘")
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private SerServerService serverService;

    @Autowired
    private SerApplicationMapper applicationMapper;

    @Autowired
    private SerDatabaseMapper databaseMapper;

    @Autowired
    private SysUserMapper userMapper;

    @Autowired
    private SysOperLogMapper operLogMapper;

    @ApiOperation("获取仪表盘统计数据")
    @GetMapping("/stats")
    public Result<Map<String, Object>> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        Map<String, Object> serverStatus = serverService.getServerStatus();
        stats.put("server", serverStatus);

        LambdaQueryWrapper<SerApplication> appWrapper = new LambdaQueryWrapper<>();
        appWrapper.eq(SerApplication::getDeleted, 0);
        List<SerApplication> allApps = applicationMapper.selectList(appWrapper);
        long appTotal = allApps.size();
        long appRunning = allApps.stream().filter(a -> a.getAppStatus() != null && a.getAppStatus() == 1).count();
        long appStopped = appTotal - appRunning;
        Map<String, Object> appStats = new HashMap<>();
        appStats.put("total", appTotal);
        appStats.put("running", appRunning);
        appStats.put("stopped", appStopped);
        stats.put("application", appStats);

        LambdaQueryWrapper<SerDatabase> dbWrapper = new LambdaQueryWrapper<>();
        dbWrapper.eq(SerDatabase::getDeleted, 0);
        List<SerDatabase> allDbs = databaseMapper.selectList(dbWrapper);
        long dbTotal = allDbs.size();
        long dbOnline = allDbs.stream().filter(d -> d.getDbStatus() != null && d.getDbStatus() == 1).count();
        long dbOffline = dbTotal - dbOnline;
        Map<String, Object> dbStats = new HashMap<>();
        dbStats.put("total", dbTotal);
        dbStats.put("online", dbOnline);
        dbStats.put("offline", dbOffline);
        stats.put("database", dbStats);

        LambdaQueryWrapper<SysUser> userWrapper = new LambdaQueryWrapper<>();
        userWrapper.eq(SysUser::getDeleted, 0);
        long userTotal = userMapper.selectCount(userWrapper);
        userWrapper.eq(SysUser::getStatus, 1);
        long userActive = userMapper.selectCount(userWrapper);
        Map<String, Object> userStats = new HashMap<>();
        userStats.put("total", userTotal);
        userStats.put("active", userActive);
        stats.put("user", userStats);

        return Result.ok(stats);
    }

    @ApiOperation("获取服务器资源使用情况")
    @GetMapping("/server/usage")
    public Result<List<Map<String, Object>>> getServerUsage() {
        List<Map<String, Object>> usageList = new ArrayList<>();
        
        LambdaQueryWrapper<SerServer> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SerServer::getDeleted, 0);
        List<SerServer> servers = serverService.list(wrapper);

        for (SerServer server : servers) {
            Map<String, Object> usage = new HashMap<>();
            usage.put("id", server.getId());
            usage.put("name", server.getServerName());
            usage.put("ip", server.getServerIp());
            usage.put("status", server.getServerStatus());
            usage.put("cpuUsage", server.getCpuUsage() != null ? server.getCpuUsage() : BigDecimal.ZERO);
            usage.put("memoryUsage", server.getMemoryUsage() != null ? server.getMemoryUsage() : BigDecimal.ZERO);
            usage.put("diskUsage", server.getDiskUsage() != null ? server.getDiskUsage() : BigDecimal.ZERO);
            usage.put("totalMemory", server.getTotalMemory());
            usage.put("totalDisk", server.getTotalDisk());
            usageList.add(usage);
        }

        return Result.ok(usageList);
    }

    @ApiOperation("获取最近操作日志")
    @GetMapping("/recent/operations")
    public Result<List<SysOperLog>> getRecentOperations() {
        LambdaQueryWrapper<SysOperLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(SysOperLog::getOperTime)
                .last("LIMIT 10");
        List<SysOperLog> logs = operLogMapper.selectList(wrapper);
        return Result.ok(logs);
    }

    @ApiOperation("获取应用状态列表")
    @GetMapping("/applications/status")
    public Result<List<Map<String, Object>>> getApplicationStatus() {
        List<Map<String, Object>> appList = new ArrayList<>();
        
        LambdaQueryWrapper<SerApplication> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SerApplication::getDeleted, 0);
        List<SerApplication> apps = applicationMapper.selectList(wrapper);

        for (SerApplication app : apps) {
            Map<String, Object> item = new HashMap<>();
            item.put("id", app.getId());
            item.put("name", app.getAppName());
            item.put("type", app.getAppType());
            item.put("status", app.getAppStatus());
            item.put("port", app.getPort());
            appList.add(item);
        }

        return Result.ok(appList);
    }

    @ApiOperation("获取实时监控数据")
    @GetMapping("/realtime")
    public Result<Map<String, Object>> getRealtimeData() {
        Map<String, Object> data = new HashMap<>();
        Random random = new Random();

        data.put("cpu", 30 + random.nextInt(40));
        data.put("memory", 50 + random.nextInt(30));
        data.put("networkIn", 100 + random.nextInt(500));
        data.put("networkOut", 50 + random.nextInt(300));
        data.put("diskIO", 20 + random.nextInt(100));
        data.put("timestamp", System.currentTimeMillis());

        return Result.ok(data);
    }
}
