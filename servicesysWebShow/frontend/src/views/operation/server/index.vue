<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="服务器名称" prop="serverName">
        <el-input
          v-model="queryParams.serverName"
          placeholder="请输入服务器名称"
          clearable
          size="small"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="服务器IP" prop="serverIp">
        <el-input
          v-model="queryParams.serverIp"
          placeholder="请输入服务器IP"
          clearable
          size="small"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="serverStatus">
        <el-select v-model="queryParams.serverStatus" placeholder="服务器状态" clearable size="small">
          <el-option label="离线" :value="0" />
          <el-option label="在线" :value="1" />
          <el-option label="维护中" :value="2" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-refresh"
          size="mini"
          @click="refreshStatus"
        >刷新状态</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="serverList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="服务器ID" align="center" prop="id" width="80" />
      <el-table-column label="服务器名称" align="center" prop="serverName" min-width="120" />
      <el-table-column label="服务器IP" align="center" prop="serverIp" width="130" />
      <el-table-column label="操作系统" align="center" prop="osType" width="100" />
      <el-table-column label="CPU核数" align="center" prop="cpuCount" width="80" />
      <el-table-column label="总内存(GB)" align="center" prop="totalMemory" width="100">
        <template slot-scope="scope">
          {{ scope.row.totalMemory ? (scope.row.totalMemory / 1024).toFixed(1) : 0 }}
        </template>
      </el-table-column>
      <el-table-column label="总磁盘(GB)" align="center" prop="totalDisk" width="100" />
      <el-table-column label="状态" align="center" prop="serverStatus" width="90">
        <template slot-scope="scope">
          <el-tag :type="getStatusType(scope.row.serverStatus)">
            {{ getStatusText(scope.row.serverStatus) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="资源使用率" align="center" min-width="200">
        <template slot-scope="scope">
          <div class="usage-container">
            <div class="usage-item">
              <span class="usage-label">CPU</span>
              <el-progress
                :percentage="parseFloat(scope.row.cpuUsage) || 0"
                :color="getProgressColor(parseFloat(scope.row.cpuUsage))"
                :stroke-width="10"
                :width="80"
              ></el-progress>
            </div>
            <div class="usage-item">
              <span class="usage-label">内存</span>
              <el-progress
                :percentage="parseFloat(scope.row.memoryUsage) || 0"
                :color="getProgressColor(parseFloat(scope.row.memoryUsage))"
                :stroke-width="10"
                :width="80"
              ></el-progress>
            </div>
            <div class="usage-item">
              <span class="usage-label">磁盘</span>
              <el-progress
                :percentage="parseFloat(scope.row.diskUsage) || 0"
                :color="getProgressColor(parseFloat(scope.row.diskUsage))"
                :stroke-width="10"
                :width="80"
              ></el-progress>
            </div>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleView(scope.row)"
          >详情</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="服务器名称" prop="serverName">
          <el-input v-model="form.serverName" placeholder="请输入服务器名称" />
        </el-form-item>
        <el-form-item label="服务器IP" prop="serverIp">
          <el-input v-model="form.serverIp" placeholder="请输入服务器IP" />
        </el-form-item>
        <el-form-item label="SSH端口" prop="serverPort">
          <el-input-number v-model="form.serverPort" :min="1" :max="65535" />
        </el-form-item>
        <el-form-item label="用户名" prop="username">
          <el-input v-model="form.username" placeholder="请输入登录用户名" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="form.password" type="password" placeholder="请输入登录密码" show-password />
        </el-form-item>
        <el-form-item label="操作系统" prop="osType">
          <el-select v-model="form.osType" placeholder="请选择操作系统">
            <el-option label="Linux" value="Linux" />
            <el-option label="Windows" value="Windows" />
            <el-option label="CentOS" value="CentOS" />
            <el-option label="Ubuntu" value="Ubuntu" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态" prop="serverStatus">
          <el-radio-group v-model="form.serverStatus">
            <el-radio :label="0">离线</el-radio>
            <el-radio :label="1">在线</el-radio>
            <el-radio :label="2">维护中</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="CPU核数" prop="cpuCount">
          <el-input-number v-model="form.cpuCount" :min="1" :max="256" />
        </el-form-item>
        <el-form-item label="总内存(MB)" prop="totalMemory">
          <el-input-number v-model="form.totalMemory" :min="512" :max="1048576" />
        </el-form-item>
        <el-form-item label="总磁盘(GB)" prop="totalDisk">
          <el-input-number v-model="form.totalDisk" :min="10" :max="100000" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="服务器详情" :visible.sync="detailOpen" width="600px" append-to-body>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="服务器名称">{{ detailForm.serverName }}</el-descriptions-item>
        <el-descriptions-item label="服务器IP">{{ detailForm.serverIp }}</el-descriptions-item>
        <el-descriptions-item label="操作系统">{{ detailForm.osType }}</el-descriptions-item>
        <el-descriptions-item label="SSH端口">{{ detailForm.serverPort }}</el-descriptions-item>
        <el-descriptions-item label="CPU核数">{{ detailForm.cpuCount }} 核</el-descriptions-item>
        <el-descriptions-item label="总内存">{{ detailForm.totalMemory ? (detailForm.totalMemory / 1024).toFixed(1) : 0 }} GB</el-descriptions-item>
        <el-descriptions-item label="总磁盘">{{ detailForm.totalDisk }} GB</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="getStatusType(detailForm.serverStatus)">
            {{ getStatusText(detailForm.serverStatus) }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="CPU使用率" :span="2">
          <el-progress
            :percentage="parseFloat(detailForm.cpuUsage) || 0"
            :color="getProgressColor(parseFloat(detailForm.cpuUsage))"
          ></el-progress>
        </el-descriptions-item>
        <el-descriptions-item label="内存使用率" :span="2">
          <el-progress
            :percentage="parseFloat(detailForm.memoryUsage) || 0"
            :color="getProgressColor(parseFloat(detailForm.memoryUsage))"
          ></el-progress>
        </el-descriptions-item>
        <el-descriptions-item label="磁盘使用率" :span="2">
          <el-progress
            :percentage="parseFloat(detailForm.diskUsage) || 0"
            :color="getProgressColor(parseFloat(detailForm.diskUsage))"
          ></el-progress>
        </el-descriptions-item>
        <el-descriptions-item label="备注" :span="2">{{ detailForm.remark || '暂无' }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'Server',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      serverList: [],
      title: '',
      open: false,
      detailOpen: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        serverName: null,
        serverIp: null,
        serverStatus: null
      },
      form: {},
      detailForm: {},
      rules: {
        serverName: [{ required: true, message: '服务器名称不能为空', trigger: 'blur' }],
        serverIp: [{ required: true, message: '服务器IP不能为空', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getStatusType(status) {
      const typeMap = {
        0: 'info',
        1: 'success',
        2: 'warning'
      }
      return typeMap[status] || 'info'
    },
    getStatusText(status) {
      const textMap = {
        0: '离线',
        1: '在线',
        2: '维护中'
      }
      return textMap[status] || '未知'
    },
    getProgressColor(percentage) {
      if (percentage >= 80) {
        return '#f56c6c'
      } else if (percentage >= 60) {
        return '#e6a23c'
      } else {
        return '#67c23a'
      }
    },
    getList() {
      this.loading = true
      axios.get('/api/operation/server/list', { params: this.queryParams })
        .then(res => {
          if (res.data.code === 200) {
            this.serverList = res.data.data.rows || []
            this.total = res.data.data.total || 0
          } else {
            this.generateMockData()
          }
          this.loading = false
        })
        .catch(() => {
          this.generateMockData()
          this.loading = false
        })
    },
    generateMockData() {
      this.serverList = [
        { id: 1, serverName: 'Web服务器01', serverIp: '192.168.1.101', serverPort: 22, username: 'root', osType: 'Linux', cpuCount: 8, totalMemory: 32768, totalDisk: 500, serverStatus: 1, cpuUsage: 45.5, memoryUsage: 60.2, diskUsage: 45.0, remark: '主Web服务器' },
        { id: 2, serverName: 'Web服务器02', serverIp: '192.168.1.102', serverPort: 22, username: 'root', osType: 'Linux', cpuCount: 8, totalMemory: 32768, totalDisk: 500, serverStatus: 1, cpuUsage: 38.2, memoryUsage: 55.0, diskUsage: 38.5, remark: '备Web服务器' },
        { id: 3, serverName: '数据库服务器01', serverIp: '192.168.1.201', serverPort: 22, username: 'root', osType: 'Linux', cpuCount: 16, totalMemory: 65536, totalDisk: 2000, serverStatus: 1, cpuUsage: 52.3, memoryUsage: 75.8, diskUsage: 82.5, remark: '主数据库服务器' },
        { id: 4, serverName: '应用服务器01', serverIp: '192.168.1.301', serverPort: 22, username: 'root', osType: 'Linux', cpuCount: 16, totalMemory: 65536, totalDisk: 1000, serverStatus: 1, cpuUsage: 41.8, memoryUsage: 68.3, diskUsage: 52.0, remark: '应用服务器' },
        { id: 5, serverName: '文件服务器01', serverIp: '192.168.1.401', serverPort: 22, username: 'root', osType: 'Linux', cpuCount: 8, totalMemory: 32768, totalDisk: 5000, serverStatus: 0, cpuUsage: 0, memoryUsage: 0, diskUsage: 65.0, remark: '文件存储服务器' }
      ]
      this.total = 5
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        id: undefined,
        serverName: undefined,
        serverIp: undefined,
        serverPort: 22,
        username: undefined,
        password: undefined,
        osType: 'Linux',
        serverStatus: 0,
        cpuCount: 8,
        totalMemory: 8192,
        totalDisk: 500,
        remark: undefined
      }
      this.resetForm('form')
    },
    resetForm(formName) {
      this.$refs[formName] && this.$refs[formName].resetFields()
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加服务器'
    },
    handleUpdate(row) {
      this.reset()
      this.form = Object.assign({}, row)
      this.open = true
      this.title = '修改服务器'
    },
    handleView(row) {
      this.detailForm = Object.assign({}, row)
      this.detailOpen = true
    },
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (valid) {
          if (this.form.id != undefined) {
            axios.put('/api/operation/server', this.form).then(res => {
              if (res.data.code === 200) {
                this.$message.success('修改成功')
                this.open = false
                this.getList()
              }
            })
          } else {
            axios.post('/api/operation/server', this.form).then(res => {
              if (res.data.code === 200) {
                this.$message.success('新增成功')
                this.open = false
                this.getList()
              }
            })
          }
        } else {
          return false
        }
      })
    },
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$confirm('是否确认删除服务器编号为"' + ids + '"的数据项？', '警告', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        axios.delete('/api/operation/server/' + ids).then(res => {
          if (res.data.code === 200) {
            this.$message.success('删除成功')
            this.getList()
          }
        })
      }).catch(() => {})
    },
    refreshStatus() {
      this.loading = true
      this.getList()
    }
  }
}
</script>

<style lang="scss" scoped>
.app-container {
  padding: 20px;
}

.mb8 {
  margin-bottom: 8px;
}

.usage-container {
  .usage-item {
    display: flex;
    align-items: center;
    margin-bottom: 5px;

    .usage-label {
      width: 40px;
      font-size: 12px;
      color: #909399;
    }
  }
}
</style>
