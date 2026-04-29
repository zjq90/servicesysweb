<template>
  <div class="dashboard-container">
    <el-row :gutter="20" class="stat-row">
      <el-col :xs="12" :sm="12" :lg="6">
        <div class="panel">
          <div class="icon" style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);">
            <i class="el-icon-s-platform"></i>
          </div>
          <div class="info">
            <div class="value">{{ stats.server?.total || 0 }}</div>
            <div class="title">服务器总数</div>
            <div class="detail">
              <span class="online">在线: {{ stats.server?.online || 0 }}</span>
              <span class="offline">离线: {{ stats.server?.offline || 0 }}</span>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="12" :lg="6">
        <div class="panel">
          <div class="icon" style="background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);">
            <i class="el-icon-menu"></i>
          </div>
          <div class="info">
            <div class="value">{{ stats.application?.total || 0 }}</div>
            <div class="title">应用总数</div>
            <div class="detail">
              <span class="running">运行: {{ stats.application?.running || 0 }}</span>
              <span class="stopped">停止: {{ stats.application?.stopped || 0 }}</span>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="12" :lg="6">
        <div class="panel">
          <div class="icon" style="background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);">
            <i class="el-icon-coin"></i>
          </div>
          <div class="info">
            <div class="value">{{ stats.database?.total || 0 }}</div>
            <div class="title">数据库总数</div>
            <div class="detail">
              <span class="online">在线: {{ stats.database?.online || 0 }}</span>
              <span class="offline">离线: {{ stats.database?.offline || 0 }}</span>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="12" :lg="6">
        <div class="panel">
          <div class="icon" style="background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);">
            <i class="el-icon-user-solid"></i>
          </div>
          <div class="info">
            <div class="value">{{ stats.user?.total || 0 }}</div>
            <div class="title">用户总数</div>
            <div class="detail">
              <span class="online">活跃: {{ stats.user?.active || 0 }}</span>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>

    <el-row :gutter="20">
      <el-col :span="16">
        <el-card class="box-card">
          <div slot="header" class="clearfix">
            <span>服务器资源使用趋势</span>
            <el-tag size="mini" style="float: right" @click="refreshChart">刷新数据</el-tag>
          </div>
          <div ref="trendChart" style="height: 350px"></div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="box-card">
          <div slot="header" class="clearfix">
            <span>实时监控</span>
          </div>
          <div class="realtime-data">
            <div class="realtime-item">
              <span class="label">CPU使用率</span>
              <el-progress :percentage="realtimeData.cpu" :color="getProgressColor(realtimeData.cpu)" :stroke-width="18"></el-progress>
            </div>
            <div class="realtime-item">
              <span class="label">内存使用率</span>
              <el-progress :percentage="realtimeData.memory" :color="getProgressColor(realtimeData.memory)" :stroke-width="18"></el-progress>
            </div>
            <div class="realtime-item">
              <span class="label">网络流入 (KB/s)</span>
              <div class="value">{{ realtimeData.networkIn }}</div>
            </div>
            <div class="realtime-item">
              <span class="label">网络流出 (KB/s)</span>
              <div class="value">{{ realtimeData.networkOut }}</div>
            </div>
            <div class="realtime-item">
              <span class="label">磁盘IO (MB/s)</span>
              <div class="value">{{ realtimeData.diskIO }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="12">
        <el-card class="box-card">
          <div slot="header" class="clearfix">
            <span>服务器资源使用排行</span>
          </div>
          <el-table :data="serverUsage" style="width: 100%" height="300">
            <el-table-column prop="name" label="服务器名称" min-width="120">
              <template slot-scope="scope">
                <span>{{ scope.row.name }}</span>
                <el-tag :type="scope.row.status === 1 ? 'success' : 'info'" size="mini" style="margin-left: 10px">
                  {{ scope.row.status === 1 ? '在线' : '离线' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="cpuUsage" label="CPU">
              <template slot-scope="scope">
                <el-progress :percentage="parseInt(scope.row.cpuUsage) || 0" :color="getProgressColor(parseInt(scope.row.cpuUsage) || 0)" :stroke-width="10"></el-progress>
              </template>
            </el-table-column>
            <el-table-column prop="memoryUsage" label="内存">
              <template slot-scope="scope">
                <el-progress :percentage="parseInt(scope.row.memoryUsage) || 0" :color="getProgressColor(parseInt(scope.row.memoryUsage) || 0)" :stroke-width="10"></el-progress>
              </template>
            </el-table-column>
            <el-table-column prop="diskUsage" label="磁盘">
              <template slot-scope="scope">
                <el-progress :percentage="parseInt(scope.row.diskUsage) || 0" :color="getProgressColor(parseInt(scope.row.diskUsage) || 0)" :stroke-width="10"></el-progress>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card class="box-card">
          <div slot="header" class="clearfix">
            <span>最近操作日志</span>
          </div>
          <el-table :data="recentOperations" style="width: 100%" height="300">
            <el-table-column prop="title" label="操作" min-width="100"></el-table-column>
            <el-table-column prop="operName" label="操作人" width="80"></el-table-column>
            <el-table-column prop="status" label="状态" width="70">
              <template slot-scope="scope">
                <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'" size="mini">
                  {{ scope.row.status === 1 ? '成功' : '失败' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="operTime" label="时间" width="160"></el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import axios from 'axios'
import * as echarts from 'echarts'

export default {
  name: 'Dashboard',
  data() {
    return {
      stats: {},
      serverUsage: [],
      recentOperations: [],
      trendChart: null,
      realtimeData: {
        cpu: 0,
        memory: 0,
        networkIn: 0,
        networkOut: 0,
        diskIO: 0
      },
      timer: null
    }
  },
  created() {
    this.fetchData()
  },
  mounted() {
    this.initChart()
    this.startRealtimeMonitor()
  },
  beforeDestroy() {
    if (this.timer) {
      clearInterval(this.timer)
    }
    if (this.trendChart) {
      this.trendChart.dispose()
    }
  },
  methods: {
    async fetchData() {
      try {
        const [statsRes, usageRes, opsRes] = await Promise.all([
          axios.get('/api/dashboard/stats'),
          axios.get('/api/dashboard/server/usage'),
          axios.get('/api/dashboard/recent/operations')
        ])
        if (statsRes.data.code === 200) {
          this.stats = statsRes.data.data
        }
        if (usageRes.data.code === 200) {
          this.serverUsage = usageRes.data.data
        }
        if (opsRes.data.code === 200) {
          this.recentOperations = opsRes.data.data
        }
      } catch (error) {
        this.generateMockData()
      }
    },
    generateMockData() {
      this.stats = {
        server: { total: 5, online: 4, offline: 1, maintenance: 0, avgCpuUsage: 42.5, avgMemoryUsage: 63.8, avgDiskUsage: 55.0 },
        application: { total: 4, running: 3, stopped: 1 },
        database: { total: 2, online: 2, offline: 0 },
        user: { total: 15, active: 12 }
      }
      this.serverUsage = [
        { id: 1, name: 'Web服务器01', ip: '192.168.1.101', status: 1, cpuUsage: 45.5, memoryUsage: 60.2, diskUsage: 45.0 },
        { id: 2, name: 'Web服务器02', ip: '192.168.1.102', status: 1, cpuUsage: 38.2, memoryUsage: 55.0, diskUsage: 38.5 },
        { id: 3, name: '数据库服务器01', ip: '192.168.1.201', status: 1, cpuUsage: 52.3, memoryUsage: 75.8, diskUsage: 82.5 },
        { id: 4, name: '应用服务器01', ip: '192.168.1.301', status: 1, cpuUsage: 41.8, memoryUsage: 68.3, diskUsage: 52.0 },
        { id: 5, name: '文件服务器01', ip: '192.168.1.401', status: 0, cpuUsage: 0, memoryUsage: 0, diskUsage: 65.0 }
      ]
      this.recentOperations = [
        { title: '用户登录', operName: 'admin', status: 1, operTime: '2026-04-29 10:30:00' },
        { title: '修改服务器配置', operName: 'admin', status: 1, operTime: '2026-04-29 10:25:00' },
        { title: '部署应用', operName: 'admin', status: 1, operTime: '2026-04-29 10:15:00' },
        { title: '备份数据库', operName: 'admin', status: 1, operTime: '2026-04-29 09:30:00' },
        { title: '检查服务器状态', operName: 'admin', status: 0, operTime: '2026-04-29 09:00:00' }
      ]
    },
    initChart() {
      const chartDom = this.$refs.trendChart
      this.trendChart = echarts.init(chartDom)
      const option = {
        tooltip: {
          trigger: 'axis'
        },
        legend: {
          data: ['CPU', '内存', '磁盘']
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          boundaryGap: false,
          data: this.generateTimeLabels()
        },
        yAxis: {
          type: 'value',
          max: 100,
          axisLabel: {
            formatter: '{value}%'
          }
        },
        series: [
          {
            name: 'CPU',
            type: 'line',
            smooth: true,
            areaStyle: {
              color: 'rgba(102, 126, 234, 0.3)'
            },
            lineStyle: {
              color: '#667eea',
              width: 2
            },
            itemStyle: {
              color: '#667eea'
            },
            data: this.generateRandomData(24, 20, 60)
          },
          {
            name: '内存',
            type: 'line',
            smooth: true,
            areaStyle: {
              color: 'rgba(240, 147, 251, 0.3)'
            },
            lineStyle: {
              color: '#f093fb',
              width: 2
            },
            itemStyle: {
              color: '#f093fb'
            },
            data: this.generateRandomData(24, 40, 80)
          },
          {
            name: '磁盘',
            type: 'line',
            smooth: true,
            areaStyle: {
              color: 'rgba(79, 172, 254, 0.3)'
            },
            lineStyle: {
              color: '#4facfe',
              width: 2
            },
            itemStyle: {
              color: '#4facfe'
            },
            data: this.generateRandomData(24, 30, 70)
          }
        ]
      }
      this.trendChart.setOption(option)
      window.addEventListener('resize', () => {
        this.trendChart.resize()
      })
    },
    generateTimeLabels() {
      const labels = []
      for (let i = 0; i < 24; i++) {
        labels.push(`${i}:00`)
      }
      return labels
    },
    generateRandomData(count, min, max) {
      const data = []
      for (let i = 0; i < count; i++) {
        data.push(Math.floor(Math.random() * (max - min + 1) + min))
      }
      return data
    },
    refreshChart() {
      this.trendChart.setOption({
        series: [
          { data: this.generateRandomData(24, 20, 60) },
          { data: this.generateRandomData(24, 40, 80) },
          { data: this.generateRandomData(24, 30, 70) }
        ]
      })
    },
    startRealtimeMonitor() {
      this.updateRealtimeData()
      this.timer = setInterval(() => {
        this.updateRealtimeData()
      }, 3000)
    },
    async updateRealtimeData() {
      try {
        const res = await axios.get('/api/dashboard/realtime')
        if (res.data.code === 200) {
          this.realtimeData = res.data.data
        }
      } catch (error) {
        this.realtimeData = {
          cpu: Math.floor(Math.random() * 40) + 30,
          memory: Math.floor(Math.random() * 30) + 50,
          networkIn: Math.floor(Math.random() * 500) + 100,
          networkOut: Math.floor(Math.random() * 300) + 50,
          diskIO: Math.floor(Math.random() * 100) + 20
        }
      }
    },
    getProgressColor(percentage) {
      if (percentage >= 80) {
        return '#f56c6c'
      } else if (percentage >= 60) {
        return '#e6a23c'
      } else {
        return '#67c23a'
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.dashboard-container {
  padding: 20px;
}

.stat-row {
  margin-bottom: 20px;
}

.panel {
  position: relative;
  display: flex;
  align-items: center;
  background: #fff;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  margin-bottom: 20px;
}

.icon {
  width: 70px;
  height: 70px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;

  i {
    font-size: 36px;
    color: #fff;
  }
}

.info {
  flex: 1;

  .value {
    font-size: 32px;
    font-weight: bold;
    color: #333;
    margin-bottom: 5px;
  }

  .title {
    font-size: 14px;
    color: #999;
    margin-bottom: 8px;
  }

  .detail {
    font-size: 12px;

    .online {
      color: #67c23a;
      margin-right: 10px;
    }

    .offline {
      color: #909399;
    }

    .running {
      color: #67c23a;
      margin-right: 10px;
    }

    .stopped {
      color: #909399;
    }
  }
}

.box-card {
  margin-bottom: 20px;
}

.realtime-data {
  padding: 10px 0;

  .realtime-item {
    margin-bottom: 20px;

    .label {
      display: block;
      font-size: 14px;
      color: #606266;
      margin-bottom: 8px;
    }

    .value {
      font-size: 24px;
      font-weight: bold;
      color: #409eff;
    }
  }
}
</style>
