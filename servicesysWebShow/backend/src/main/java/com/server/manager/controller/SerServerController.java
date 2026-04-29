package com.server.manager.controller;

import com.server.manager.common.Constants;
import com.server.manager.common.PageResult;
import com.server.manager.common.Result;
import com.server.manager.entity.SerServer;
import com.server.manager.service.SerServerService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Api(tags = "服务器管理")
@RestController
@RequestMapping("/api/operation/server")
public class SerServerController {

    @Autowired
    private SerServerService serverService;

    @ApiOperation("分页查询服务器列表")
    @GetMapping("/list")
    public Result<PageResult<SerServer>> list(
            SerServer server,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageResult<SerServer> page = serverService.selectServerPage(server, pageNum, pageSize);
        return Result.ok(page);
    }

    @ApiOperation("查询所有服务器")
    @GetMapping("/all")
    public Result<List<SerServer>> all() {
        List<SerServer> list = serverService.list();
        return Result.ok(list);
    }

    @ApiOperation("获取服务器状态统计")
    @GetMapping("/status")
    public Result<Map<String, Object>> getServerStatus() {
        Map<String, Object> status = serverService.getServerStatus();
        return Result.ok(status);
    }

    @ApiOperation("获取服务器资源使用趋势")
    @GetMapping("/trend")
    public Result<List<Map<String, Object>>> getServerUsageTrend() {
        List<Map<String, Object>> trend = serverService.getServerUsageTrend();
        return Result.ok(trend);
    }

    @ApiOperation("根据ID获取服务器详情")
    @GetMapping("/{id}")
    public Result<SerServer> getInfo(@PathVariable Long id) {
        SerServer server = serverService.getById(id);
        if (server != null) {
            server.setPassword(null);
            server.setPrivateKey(null);
        }
        return Result.ok(server);
    }

    @ApiOperation("新增服务器")
    @PostMapping
    public Result<Void> add(@RequestBody SerServer server) {
        if (!serverService.checkServerIpUnique(server)) {
            return Result.fail(Constants.SERVER_IP_EXISTS);
        }
        serverService.insertServer(server);
        return Result.ok();
    }

    @ApiOperation("修改服务器")
    @PutMapping
    public Result<Void> edit(@RequestBody SerServer server) {
        serverService.updateServer(server);
        return Result.ok();
    }

    @ApiOperation("删除服务器")
    @DeleteMapping("/{serverIds}")
    public Result<Void> remove(@PathVariable Long[] serverIds) {
        serverService.removeByIds(Arrays.asList(serverIds));
        return Result.ok();
    }

    @ApiOperation("检查服务器连接状态")
    @PostMapping("/check/{id}")
    public Result<Boolean> checkConnection(@PathVariable Long id) {
        boolean connected = serverService.checkServerStatus(id);
        return Result.ok(connected);
    }
}
