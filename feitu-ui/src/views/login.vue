<template xmlns="http://www.w3.org/1999/html">
  <div class="page">
    <div class="login-bg">
      <img class="login-img" style="width: 900px; float: left;" src="../assets/home/denglubeijing.png"/>
      <div class="message-div">
        <div style="width: 100px;float: right; cursor: pointer; margin-right: 5%; margin-top: 5%;"
             @click="changeClick()">
          <img style="width: 100px;" v-if="!type" src="../assets/home/zhanghaodenglu.png"/>
          <img style="width: 100px;" v-if="type" src="../assets/home/gonghuirukou.png"/>
        </div>

        <div class="login-txt"
             style="display:inline-block; font-size: 30px; text-align: center; cursor: default; margin-top: 15%; margin-left: 30%;">
          <span v-if="type">欢迎登录</span>
          <span v-if="!type">欢迎入驻</span>
        </div>

        <div class="input-div" :role="loginRules">

          <el-input v-model="loginForm.username" maxlength="11" minlength="11" placeholder="请输入手机号"></el-input>

          <!--          <el-input v-model="loginForm.password" minlength="6" maxlength="18" type="password"-->
          <!--                    placeholder="密码"></el-input>-->
          <el-input v-if="loginForm.username != 'admin'"
                    minlength="6"
                    maxlength="6"
                    @input="myFunctionNow($event)"
                    v-model="loginForm.code"
                    placeholder="请输入验证码"
          ></el-input>
          <el-input v-else
                    minlength="6"
                    maxlength="18"
                    show-password
                    v-model="loginForm.password"
                    placeholder="请输入密码"></el-input>

          <div v-if="loginForm.username != 'admin'"
               style=" margin: -9.5% 0 0 55%; cursor: pointer; position: absolute;">
            <span style="color: #4CD3FF;" @click="numberClick">{{ count }}</span>
          </div>

        </div>
        <div class="login-radio">
          <input type="checkbox" id="remember-me" v-model="loginForm.rememberMeNew">
          <label for="remember-me" class="remember-me"><span class="labelDescribe">记住密码</span></label>
          <!--          <el-radio v-model="loginForm.rememberMeNew" label="1">保存密码</el-radio>-->
        </div>

        <el-button type="primary"
                   @keydown.enter="keyDown"
                   round class="button-div"
                   @click="handleLogin"> {{ type ? '立即登录' : '立即入驻' }}
        </el-button>

        <div style="width: 440px; text-align: center; margin-top: 5%;">
          <span style="font-size: 12px; cursor: default; color: #b5b5b5; font-weight: 550;">飞兔公会管理系统</span>
        </div>
      </div>
    </div>

  </div>
</template>

<script>
import Cookies from "js-cookie";
import {encrypt, decrypt} from '@/utils/jsencrypt'
import {getCode} from "@/api/login";
import {getBroadcastGuild} from "@/api/guildSettlement";


export default {
  data() {
    return {
      codeShow: true, //验证码
      count: '获取验证码',
      type: true, //登录还是注册
      temp: '',
      loginForm: {
        username: "",
        password: "",
        rememberMeNew: false,
        code: ""
      },
      loginRules: {
        username: [
          {required: true, trigger: "blur", message: "请输入您的账号"}
        ],
        password: [
          {required: true, trigger: "blur", message: "请输入您的密码"}
        ],
        code: [{required: false, trigger: "change", message: "请输入验证码"}]
      },
      redirect: undefined
    }
  },
  watch: {
    $route: {
      handler: function (route) {
        this.redirect = route.query && route.query.redirect;
      },
      immediate: true
    }
  },
  created() {
    this.getCookie();
    this.rememberMeBean();
  },
  mounted() {
    // 绑定监听事件
    window.addEventListener("keydown", this.keyDown);
  },
  destroyed() {
    // 销毁事件
    window.removeEventListener("keydown", this.keyDown, false);
  },
  methods: {
    // 点击回车键登录
    keyDown(e) {
      // 回车则执行登录方法 enter键的ASCII是13
      if (e.keyCode === 13) {
        this.handleLogin(); // 定义的登录方法
      }
    },
    //注册和登录转换
    changeClick() {
      this.type = !this.type
    },
    //验证码获取
    numberClick() {
      if (this.codeShow) {
        var Reg = /^[1][345789][0-9]{9}$/;
        if (!this.loginForm.username) {
          alert("请填写手机号后获取验证码！");
        } else if (Reg.test(this.loginForm.username)) {
          //判断注册还是登录
          console.log(this.type)
          if (this.type) {
            getCode(this.loginForm.username, 11).then(res => {
              if (res.code === 200) {
                alert(res.msg)
                this.codeShow = false;
                let timer = 60;
                this.count = timer + 's';
                this.timeFun = setInterval(() => {
                  --timer;
                  this.count = timer + 's';
                  if (timer === 0) {
                    this.codeShow = true;
                    this.count = "重新发送";
                    clearInterval(this.timeFun);
                  }
                }, 1000);

              }
            }).catch(() => {
              console.log("失败！")
            });
          } else {
            getCode(this.loginForm.username, 10).then(res => {
              if (res.code === 200) {
                alert(res.msg)
                this.codeShow = false;
                let timer = 60;
                this.count = timer + 's';
                this.timeFun = setInterval(() => {
                  --timer;
                  this.count = timer + 's';
                  if (timer === 0) {
                    this.codeShow = true;
                    this.count = "重新发送";
                    clearInterval(this.timeFun);
                  }
                }, 1000);

              }
            }).catch(() => {
              console.log("失败！")
            });
          }


        } else {
          alert('号码格式不正确！');
        }

      }


    },

    getCookie() {
      const username = Cookies.get("username");
      const password = Cookies.get("password");
      const rememberMe = Cookies.get('rememberMe')
      this.loginForm = {
        username: username === undefined ? this.loginForm.username : username,
        password: password === undefined ? this.loginForm.password : decrypt(password),
        rememberMe: rememberMe === undefined ? false : Boolean(rememberMe)
      };
    },

    //登录和注册
    handleLogin() {
      //记住我
      if (this.loginForm.rememberMe) {
        Cookies.set("username", this.loginForm.username, {expires: 30});
        // Cookies.set("password", encrypt(this.loginForm.password), {expires: 30});
        Cookies.set('rememberMe', this.loginForm.rememberMe, {expires: 30});
      } else {
        Cookies.remove("username");
        // Cookies.remove("password");
        Cookies.remove('rememberMe');
      }

      this.putForm = JSON.parse(JSON.stringify(this.loginForm));

      if (this.type) {
        //登录
        this.$store.dispatch("Login", this.putForm).then(() => {
          getBroadcastGuild().then(res => {
            Cookies.remove("guildId");
            if (res.data) {
              //添加cookie工会id
              Cookies.set("guildId", res.data.guildId);
            }
          })

          this.$router.push({path: this.redirect}).then(() => {
          });

        }).catch(res => {
          console.log(res)
          console.log("登录失败！")
        });

      } else {
        this.$store.dispatch("Register", this.putForm).then(() => {
          getBroadcastGuild().then(res => {
            Cookies.remove("guildId");
            //添加cookie工会id
            if (res.data) {
              Cookies.set("guildId", res.data.guildId);
            }
          })

          this.$router.push({path: '/guildSettlement'}).catch(() => {
          });
        }).catch(() => {
          console.log("注册失败！")
        });

      }

    },

    //验证码有效数字
    myFunction(value) {
      if (value.replace(/[^\d]/g, "") !== "") {
        if (Number(value.replace(/[^\d]/g, "")) > 24) {
          this.$message.error(
            this.$i18n.t("label.projectManagement.must.be.less.than.24.hours")
          );
          this.loginForm.code = 0;
        }
      } else if (value.replace(/[^\d]/g, "") == "") {
        this.$message.error("请输入有效数字");
        if (Number(value.replace(/[^\d]/g, "")) === 0) {
          this.loginForm.code = "";
        }
      }
    },

    //验证码有效数字
    myFunctionNow(value) {
      let regax = /^\d+$/.test(value)
      if (regax == true || value == '') {
        this.temp = value
      } else {
        this.loginForm.code = this.temp
      }


    },
    rememberMeBean() {
      //登录
      this.$store.dispatch("RememberMe", this.putForm).then(() => {
        getBroadcastGuild().then(res => {
          Cookies.remove("guildId");
          if (res.data) {
            //添加cookie工会id
            Cookies.set("guildId", res.data.guildId);
          }
        })

        this.$router.push({path: this.redirect}).then(() => {
        });
      });
    }
  }
}
</script>

<style>
.page {
  width: 100%;
  height: 100%;
  background-image: url(../assets/home/beijing.png);
  background-repeat: no-repeat;
}

.login-bg {
  width: 900px;
  height: 500px;
  margin: auto;
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
}

.login-img {
  -webkit-filter: drop-shadow(10px 10px 10px rgba(0, 0, 0, .5));
  /*考虑浏览器兼容性：兼容 Chrome, Safari, Opera */
  filter: drop-shadow(10px 10px 10px rgba(0, 0, 0, .1));
}

.message-div {
  position: absolute;
  width: 440px;
  height: 486px;
  text-align: center;
  margin-left: 51%;
}

.input-div {
  width: 440px;
  padding: 0 10%;
}

.input-div > .el-input--medium .el-input__inner {
  height: 60px;
  line-height: 60px;
  margin-top: 8%;
  border-radius: 80px;
  background-color: #F7F7F7;
  border: none;
  font-size: 19px;
}


.button-div {
  font-size: 18px;
  width: 300px;
  height: 60px;
  margin-top: 5%;
}


.login-radio {
  float: right;
  padding: 10px 14% 0 14%;
  display: flex;
  align-items: center;
}

.remember-me {
  display: flex;
  align-items: self-start;
  padding-bottom: 1px;
}

.labelDescribe {
  font-size: 12px;
  color: #838383;
  font-weight: 400
}

</style>
