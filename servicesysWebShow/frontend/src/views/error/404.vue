<template>
  <div class="error-page">
    <div class="error-content">
      <div class="error-code">
        <span class="code">404</span>
      </div>
      <div class="error-message">
        <h2>抱歉，您访问的页面不存在</h2>
        <p>请检查您输入的网址是否正确，或点击下方按钮返回首页</p>
      </div>
      <div class="error-actions">
        <el-button type="primary" @click="goHome">
          <i class="el-icon-s-home" style="margin-right: 5px"></i>
          返回首页
        </el-button>
        <el-button @click="goBack">
          <i class="el-icon-back" style="margin-right: 5px"></i>
          返回上一页
        </el-button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Page404',
  methods: {
    goHome() {
      this.$router.push('/')
    },
    goBack() {
      this.$router.go(-1)
    }
  }
}
</script>

<style lang="scss" scoped>
.error-page {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.error-content {
  text-align: center;
  padding: 60px;
  background: rgba(255, 255, 255, 0.95);
  border-radius: 20px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
}

.error-code {
  margin-bottom: 30px;

  .code {
    font-size: 120px;
    font-weight: bold;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
    background-clip: text;
    line-height: 1;
  }
}

.error-message {
  margin-bottom: 40px;

  h2 {
    font-size: 24px;
    color: #333;
    margin-bottom: 15px;
    font-weight: 500;
  }

  p {
    font-size: 14px;
    color: #999;
    line-height: 1.8;
  }
}

.error-actions {
  .el-button {
    margin: 0 10px;
    padding: 12px 30px;
    font-size: 14px;
  }
}

@media (max-width: 768px) {
  .error-content {
    padding: 40px 20px;
    margin: 0 20px;
  }

  .error-code .code {
    font-size: 80px;
  }

  .error-message h2 {
    font-size: 20px;
  }

  .error-actions .el-button {
    margin: 10px 5px;
    display: block;
    width: 100%;
  }
}
</style>
