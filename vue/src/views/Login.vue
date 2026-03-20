<template>
  <div class="container">
    <div style="height: 60px;position:fixed;top: 0;display: flex; align-items: center;padding-left: 20px">
      <img src="@/assets/imgs/logo.png" alt="" style="width: 50px">
      <span style="color: #409eff;font-size: 24px;font-weight: bold;margin-left: 5px;">个人网盘系统</span>
    </div>
    <div style="flex: 1;display: flex;justify-content: center">
      <img src="@/assets/imgs/bg.jpg" alt="" style="width: 80%" >
    </div>
    <div style="flex: 1;display: flex;justify-content: center">
      <div style="width: 350px; padding: 50px; box-shadow:0 0 10px rgba(0,0,0,.2); background-color: white; border-radius: 5px;">
        <div style="text-align: center; font-weight: bold; font-size: 20px; margin-bottom: 30px; color: #333">欢 迎 登 录</div>
        <el-form :model="form" :rules="rules" ref="formRef">
          <el-form-item prop="username">
            <el-input size="medium" prefix-icon="el-icon-user" placeholder="请输入账号" v-model="form.username"></el-input>
          </el-form-item>
          <el-form-item prop="password">
            <el-input size="medium" prefix-icon="el-icon-lock" placeholder="请输入密码" show-password  v-model="form.password"></el-input>
          </el-form-item>
          <el-form-item prop="role" >
            <el-select style="width: 100%" size="medium" v-model="form.role">
              <el-option value="ADMIN" label="管理员">
              </el-option>
              <el-option value="USER"  label="用户">
              </el-option>

            </el-select>
          </el-form-item>


          <el-form-item>
            <el-button style="width: 100%; background-color: #2a60c9; border-color: #2a60c9; color: white" @click="login">登 录</el-button>
          </el-form-item>
                  <div style="display: flex; align-items: center">
                    <div style="flex: 1"></div>
                    <div style="flex: 1; text-align: right; margin-right: 10px" >
                      还没有账号？请 <a href="/register">注册</a>
                    </div>
                  </div>
        </el-form>
      </div>
    </div>

  </div>
</template>

<script>
export default {
  name: "Login",
  data() {
    return {
      form: { role: 'ADMIN' },
      rules: {
        username: [
          { required: true, message: '请输入账号', trigger: 'blur' },
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
        ]
      }
    }
  },
  created() {

  },
  methods: {
    login() {
      this.$refs['formRef'].validate((valid) => {
        if (valid) {
          // 验证通过
          this.$request.post('/login', this.form).then(res => {
            if (res.code === '200') {
              localStorage.setItem("xm-user", JSON.stringify(res.data))  // 存储用户数据
              this.$message.success('登录成功')
              setTimeout(()=>{
                if(res.data.role== 'ADMIN'){
                  location.href='/home'
                }else {
                  location.href='/front/home?category=all'
                }
              },500)

            } else {
              this.$message.error(res.msg)
            }
          })
        }
      })
    }
  }
}
</script>

<style scoped>
.container {
  height: 100vh;
  overflow: hidden;
  //background-image: url("@/assets/imgs/bg.jpg");
  background-size: 100%;
  display: flex;
  align-items: center;
  //justify-content: center;
  //color: #666;
}
a {
  color: #2a60c9;
}
</style>