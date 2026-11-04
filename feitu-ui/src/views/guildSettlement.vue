<template>
  <div class="page" style="width: 100%;">
    <div class="page-details" style="background-color: #f4f4f4; overflow: hidden;">
      <div class="inside">
        <div class="title">
          <span class="title-name">飞兔公会管理系统</span>
          <div class="user-info">
            <span class="user-id">{{ $store.getters.name }}</span>
            <div class="interval"></div>
            <span class="logout" v-on:click='outLogin'>退出</span>
          </div>
        </div>
        <div class="steps" style=" margin-top: 50px;">
          <el-steps :active="active" align-center>
            <el-step title="步骤一" description="公会注册资料填写"></el-step>
            <el-step title="步骤二" description="公司经营方向&介绍"></el-step>
            <el-step title="步骤三" description="资质审核"></el-step>
            <el-step title="步骤四" description="入驻成功"></el-step>
          </el-steps>
        </div>

        <div class="content-stespone" v-show="active === 0">
          <el-form :model="ruleForm" ref="ruleForm" :rules="rules" label-width="200px" class="demo-ruleForm"
                   style="margin-top: 50px;">
            <el-form-item label="公会名称:" prop="guildName">
              <el-input v-model="ruleForm.guildName" placeholder="请输入公会名称"></el-input>
              <div class="name-notice"> 注: 公会名称建议简短易记，例如“XX、XX娱乐、XX传媒”</div>
            </el-form-item>
            <hr class="hr-solid">
            <div class="message-title"> 公会入驻人基本信息</div>
            <el-form-item label="企业法人姓名:" prop="legalName">
              <el-input v-model="ruleForm.legalName" placeholder="请输入法人真实姓名"></el-input>
            </el-form-item>
            <el-form-item label="法人邮箱:" prop="legalEmail">
              <el-input v-model="ruleForm.legalEmail"
                        placeholder="请输入邮箱, 便于审核信息及后期规则的及时送达"></el-input>
            </el-form-item>
            <el-form-item label="法人手机号:" prop="legalPhone">
              <el-input v-model="ruleForm.legalPhone" minlength="11" maxlength="11"
                        placeholder="请输入法人手机号"></el-input>
              <div class="name-notice"> 注：此手机号为后续公会确认结算时，接收验证码的初始手机号</div>
            </el-form-item>
            <el-form-item label="法人微信:" prop="legalWechat">
              <el-input v-model="ruleForm.legalWechat" placeholder="请输入法人微信号, 便于联系"></el-input>
            </el-form-item>
            <el-form-item label="法人身份证号:" prop="legalCard">
              <el-input v-model="ruleForm.legalCard" minlength="18" maxlength="18"
                        placeholder="请输入法人身份证号"></el-input>
              <div class="name-notice">注：请确认您的身份证号码填写无误，该身份证号必须与您上传的身份证照片一致</div>
            </el-form-item>
            <el-form-item label="公司名称:" prop="companyName">
              <el-input v-model="ruleForm.companyName" placeholder="请输入公司名称"></el-input>
            </el-form-item>
            <el-form-item label="公司地址:" prop="companyAddress">
              <el-input v-model="ruleForm.companyAddress" placeholder="请输入公司地址"></el-input>
            </el-form-item>
            <el-form-item label="统一社会信用代码:" prop="guildUscc">
              <el-input v-model="ruleForm.guildUscc" placeholder="请输入统一社会信用代码"></el-input>
            </el-form-item>
            <hr class="hr-solid">
            <div class="message-title"> 公会代理人基本信息</div>
            <el-form-item label="代理人姓名:" prop="agentName">
              <el-input v-model="ruleForm.agentName" placeholder="请输入代理人真实姓名"></el-input>
            </el-form-item>
            <el-form-item label="代理人邮箱:" prop="agentEmail">
              <el-input v-model="ruleForm.agentEmail"
                        placeholder="请输入邮箱, 便于审核信息及后期规则的及时送达"></el-input>
            </el-form-item>
            <el-form-item label="代理人手机号:" prop="agentPhone">
              <span v-model="ruleForm.agentPhone"> {{ $store.getters.name }}</span>
              <div class="name-notice"> 注：此手机号为公会首次登陆后台的账号，有最高管理员权限</div>
            </el-form-item>
            <el-form-item label="代理微信:" prop="agentWechat">
              <el-input v-model="ruleForm.agentWechat" placeholder="请输入代理微信号, 便于联系"></el-input>
            </el-form-item>
            <el-form-item label="代理身份证号:" prop="agentCard">
              <el-input v-model="ruleForm.agentCard" minlength="18" maxlength="18"
                        placeholder="请输入代理身份证号"></el-input>
              <div class="name-notice">注：请确认您的身份证号码填写无误，该身份证号必须与您上传的身份证照片一致</div>
            </el-form-item>
            <hr class="hr-solid">
            <div class="message-title"> 公会结算账户信息</div>
            <el-form-item label="公司账户名:" prop="companyAccount">
              <el-input v-model="ruleForm.companyAccount" placeholder="请输入与公司名称一致的开户名称"></el-input>
            </el-form-item>
            <el-form-item label="公司开户银行:" prop="companyBank">
              <el-input v-model="ruleForm.companyBank" placeholder="请输入正确的公司开户银行"></el-input>
            </el-form-item>
            <el-form-item label="提现方式:" prop="guildMode">
              <el-select v-model="ruleForm.guildMode" placeholder="请选择">
                <el-option :key="1" label="自主结算" value="0"/>
                <el-option :key="2" label="统一结算" value="1"/>
              </el-select>
            </el-form-item>
            <el-form-item label="公司开户账号:" prop="companyNumber">
              <el-input v-model="ruleForm.companyNumber" placeholder="请输入公司对公银行账号"></el-input>
              <div class="name-notice">
                注：请仔细核对，确保填写的开户银行和开户许可证上一致，否则可能造成结算打款失败。正确示例：中国银行股份有限公司南京花园路支行
              </div>
            </el-form-item>
            <hr class="hr-solid">
            <div class="message-title"> 资质文件上传
              <span
                class="uoload-notice">(注：所拍证件需四角齐全，字迹清晰，无反光；上传的相片仅支持JPG、PNG格式，图片大小在5M以内)</span>
            </div>

            <el-form-item label="法人身份证正面:" prop="legalCardFront">
              <image-upload v-model="ruleForm.legalCardFront" :limit="1"/>
              <el-dialog :visible.sync="dialogVisible">
                <img width="100%" :src="dialogImageUrl" alt="">
              </el-dialog>
            </el-form-item>

            <el-form-item label="法人身份证反面:" prop="legalCardBack">
              <image-upload v-model="ruleForm.legalCardBack" :limit="1"/>
              <el-dialog :visible.sync="dialogVisible">
                <img width="100%" :src="dialogImageUrl" alt="">
              </el-dialog>
            </el-form-item>

            <el-form-item label="营业执照:" prop="guildLicense">
              <image-upload v-model="ruleForm.guildLicense" :limit="1"/>
              <el-dialog :visible.sync="dialogVisible">
                <img width="100%" :src="dialogImageUrl" alt="">
              </el-dialog>
              <el-button @click="openClickone" class="button_message">查看示例</el-button>
            </el-form-item>

            <el-form-item label="开户许可证:" prop="accountPermit">
              <image-upload v-model="ruleForm.accountPermit" :limit="1"/>
              <el-dialog :visible.sync="dialogVisible">
                <img width="100%" :src="dialogImageUrl" alt="">
              </el-dialog>
              <el-button @click="openClicktwo" class="button_message">查看示例</el-button>

            </el-form-item>

            <el-form-item label="营业性演出许可证:" prop="performancePermit">
              <image-upload v-model="ruleForm.performancePermit" :limit="1"/>
              <el-dialog :visible.sync="dialogVisible">
                <img width="100%" :src="dialogImageUrl" alt="">
              </el-dialog>
              <el-button @click="openClickthree" class="button_message">查看示例</el-button>

              <div class="name-notice">
                根据《网络表演经纪机构管理办法（征求意见稿）》要求，合作公会应在2023年12月31日前上传《营业性演出许可证》，若已有则可以直接上传。若未在规定时间内上传许可证，平台有权禁止公会在平台内开展直播活动。
              </div>
            </el-form-item>

          </el-form>
        </div>

        <div class="content-stepstwo" v-show="active === 1">

          <!--     :model="ruleForm2" :rules="rules2" ref="ruleForm2"  -->
          <el-form :model="ruleForm2" label-width="200px" :rules="rules2" ref="ruleForm2" class="demo-ruleForm" style="margin-top: 50px;">
            <el-form-item label="公会简介:" prop="guildBlurb">
              <el-input style="width: 60%;" type="textarea" v-model="ruleForm2.guildBlurb"
                        placeholder="请输入公会简介"></el-input>
            </el-form-item>
            <el-form-item label="公会公告:" prop="guildNotice">
              <el-input style="width: 60%;" type="textarea" v-model="ruleForm2.guildNotice"
                        placeholder="请输入公会公告"></el-input>
            </el-form-item>
            <el-form-item label="公会头像:" prop="guildHead">
              <image-upload v-model="ruleForm2.guildHead" :limit="1"/>
              <el-dialog :visible.sync="dialogVisible">
                <img width="100%" :src="dialogImageUrl" alt="">
              </el-dialog>
            </el-form-item>

          </el-form>

        </div>
        <div class="content-stepsthree" v-show="active === 2">
          <div style="margin-left: 30%;">
            <img src="../assets/guild/stepsthree.png" style="width: 50%;"/>
          </div>
        </div>
        <div class="content-stepsfour" v-show="active === 3">
          <!--          <div style="margin-left: 30%;">-->
          <!--            <img src="../assets/logo/logo.png" style="width: 50%;"/>-->
          <!--          </div>-->
          <div style="margin: 20% 40%">
            {{ this.guildError }}
          </div>

        </div>
        <el-button
          style="margin-top: 23px; width: 200px; background-color: #3BC8F7; color: white; margin-left: 40%; margin-bottom: 40px;"
          @click="next('ruleForm')"
          v-if="active !== 2"
        >{{ this.text }}
        </el-button>
      </div>

      <!-- 外部广告层 -->
      <div class="outside"></div>
    </div>


  </div>

</template>

<script>
import {register, update, getBroadcastGuild, updateRoles} from "@/api/guildSettlement"

export default {
  name: "guildSettlement",
  data() {
    var checkMobile = (rule, value, callback) => {
      if (value === "") {
        callback(new Error("手机号不可为空"));
      } else {
        if (value !== "") {
          var reg = /^1[3-9]\d{9}$/;
          if (!reg.test(value)) {
            callback(new Error("请输入有效的手机号码"));
          }
        }
        callback();
      }
    };
    var checkEmail = (rule, value, cb) => {
      //验证邮箱的正则表达式
      const regEmail = /^\w+([-+.]\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$/;
      if (regEmail.test(value)) {
        //合法的邮箱
        return cb();
      }
      cb(new Error("请输入合法的邮箱"));
    };
    return {
      active: 0,
      data: '',
      createOrUpdate: false,
      dialogImageUrl: '',
      dialogVisible: false,
      disabled: false,
      guildError: "",
      text: "下一步",
      ruleForm: {
        guildId: '',
        guildName: '',
        legalName: '',
        legalEmail: '',
        legalPhone: '',
        legalWechat: '',
        legalCard: '',
        companyName: '',
        companyAddress: '',
        guildUscc: '',
        agentName: '',
        agentEmail: '',
        agentPhone: '',
        agentWechat: '',
        agentCard: '',
        companyAccount: '',
        companyBank: '',
        guildMode: "",
        companyNumber: '',
        legalCardFront: '',
        legalCardBack: '',
        guildLicense: '',
        accountPermit: '',
        performancePermit: '',

        guildBlurb: '',
        guildNotice: '',
        guildHead: '',

        guildType: "",
      },
      ruleForm2: {
        guildBlurb: '',
        guildNotice: '',
        guildHead: '',
      },
      rules: {
        guildName: [{
          required: true,
          message: '公会名称不能为空',
          trigger: 'blur'
        }],
        legalName: [{
          required: true,
          message: '法人姓名不能为空',
          trigger: 'blur'
        }],
        legalEmail: [{
          required: true,
          message: "法人邮箱不能为空",
          trigger: "blur"
        },
          {
            validator: checkEmail,
            min: 9,
            max: 18,
            message: "法人邮箱格式不正确",
            trigger: "blur",
          },
        ],
        legalPhone: [{
          required: true,
          message: "法人手机号不能为空",
          trigger: "blur"
        },
          {
            validator: checkMobile,
            min: 11,
            max: 11,
            message: "法人手机号格式不正确",
            trigger: "blur",
          },
        ],
        legalWechat: [{
          required: true,
          message: '法人微信号不能为空',
          trigger: 'blur'
        }],
        legalCard: [{
          required: true,
          message: '法人身份证号不能为空',
          trigger: 'blur'
        }, {
          min: 18,
          max: 18,
          message: "法人身份证号格式不正确",
          trigger: "blur",
        }],
        companyName: [{
          required: true,
          message: '公司名称不能为空',
          trigger: 'blur'
        }],
        companyAddress: [{
          required: true,
          message: '公司地址不能为空',
          trigger: 'blur'
        }],
        guildUscc: [{
          required: true,
          message: '社会信用代码不能为空',
          trigger: 'blur'
        }],
        agentName: [{
          required: true,
          message: '代理人姓名不能为空',
          trigger: 'blur'
        }],
        agentEmail: [{
          required: true,
          message: "代理人邮箱不能为空",
          trigger: "blur"
        },
          {
            validator: checkEmail,
            min: 9,
            max: 18,
            message: "代理人邮箱格式不正确",
            trigger: "blur",
          },
        ],
        agentWechat: [{
          required: true,
          message: '代理人微信号不能为空',
          trigger: 'blur'
        }],
        agentCard: [{
          required: true,
          message: '代理人微信号不能为空',
          trigger: 'blur'
        }, {
          min: 18,
          max: 18,
          message: "代理人身份证号格式不正确",
          trigger: "blur",
        }],
        companyAccount: [{
          required: true,
          message: '公司账户名不能为空',
          trigger: 'blur'
        }],
        companyBank: [{
          required: true,
          message: '公司开户银行不能为空',
          trigger: 'blur'
        }],
        guildMode: [{
          required: true,
          message: '提现方式不能为空',
          trigger: 'blur'
        }],
        companyNumber: [{
          required: true,
          message: '公司开户账号不能为空',
          trigger: 'blur'
        }],
        legalCardFront: [{
          required: true,
          message: '请按照要求上传文件',
          trigger: 'blur'
        }],
        legalCardBack: [{
          required: true,
          message: '请按照要求上传文件',
          trigger: 'blur'
        }],
        guildLicense: [{
          required: true,
          message: '请按照要求上传文件',
          trigger: 'blur'
        }],
        accountPermit: [{
          required: true,
          message: '请按照要求上传文件',
          trigger: 'blur'
        }],
        performancePermit: [{
          message: '请按照要求上传文件',
          trigger: 'blur'
        }],

      },
      rules2: {
        guildBlurb: [{
          required: true,
          message: '公会简介不能为空',
          trigger: 'blur'
        }],
        guildNotice: [{
          required: true,
          message: '公会公告不能为空',
          trigger: 'blur'
        }],
        guildHead: [{
          required: true,
          message: '公会头像不能为空',
          trigger: 'blur'
        }],
      }
    };
  },
  created() { //0：审核中 -1：通过-2：未通过-3:注册
    //初始化获取工会信息
    getBroadcastGuild().then(res => {
      if (res.data != null) {
        //判断状态
        let a = res.data.guildType;

        if (a === '0') { //在审核中
          this.active = 2

        } else if (a === "1") { //通过
          //权限请求
          updateRoles().then(() => {
            this.$router.push({path: "/"}).catch(() => {
            });
          })

        } else if (a === "3") { //注册中
          // this.active++;
          this.ruleForm = res.data
          this.ruleForm2.guildBlurb = res.data.guildBlurb
          this.ruleForm2.guildNotice = res.data.guildNotice
          this.ruleForm2.guildHead = res.data.guildHead

          this.data = JSON.parse(JSON.stringify(res.data))

        } else if (a === "2") { //未通过
          this.active = 3
          this.text = "重新填写"
          this.ruleForm = res.data
          this.data = JSON.parse(JSON.stringify(res.data))
          this.guildError = res.data.guildNotes;
        }
      } else {
        this.createOrUpdate = true
      }
    })
  },
  mounted() {

  },
  methods: {
    //重置表单
    reset() {
      this.ruleForm = {
        guildId: undefined,
        guildName: undefined,
        legalName: undefined,
        legalEmail: undefined,
        legalPhone: undefined,
        legalWechat: undefined,
        legalCard: undefined,
        companyName: undefined,
        companyAddress: undefined,
        guildUscc: undefined,
        agentName: undefined,
        agentEmail: undefined,
        agentPhone: undefined,
        agentWechat: undefined,
        agentCard: undefined,
        companyAccount: undefined,
        companyBank: undefined,
        guildMode: undefined,
        companyNumber: undefined,
        legalCardFront: undefined,
        legalCardBack: undefined,
        guildLicense: undefined,
        accountPermit: undefined,
        performancePermit: undefined,

        guildBlurb: undefined,
        guildNotice: undefined,
        guildHead: undefined
      }
    },
    //下一步
    next() {

      if (this.text === "重新填写") {
        this.active = 0;
        this.text = "下一步";
        return;
      }

      if (this.active === 0) {
        this.$refs.ruleForm.validate(valid => {
          if (valid) {
            //添加代理人手机号
            this.ruleForm.agentPhone = this.$store.getters.name

            if (this.createOrUpdate) {
              //新用户注册
              register(this.ruleForm).then(res => {
                this.active++;
                alert("提交成功！")
                this.reset()
                console.log(res)
                //添加工会id
                this.ruleForm.guildId = res.data
              }).catch(() => {
                console.log("错误")
              })

            } else if (JSON.stringify(this.data) === JSON.stringify(this.ruleForm)) { //判断是否有修改
              console.log("未修改")
              this.active++;
            } else {
              //注册到一半重新注册
              update(this.ruleForm).then(() => {
                this.active++;
                let id = this.ruleForm.guildId;
                this.reset();

                this.ruleForm.guildId = id;
                alert("提交成功！")
              }).catch(() => {
                console.log("错误")
              })
            }
          }
        });
      }else if (this.active === 1) {
        this.$refs.ruleForm2.validate(valid => {
          if(valid){
            this.ruleForm.guildBlurb = this.ruleForm2.guildBlurb
            this.ruleForm.guildNotice = this.ruleForm2.guildNotice
            this.ruleForm.guildHead = this.ruleForm2.guildHead

            //修改在审核中
            this.ruleForm.guildType = 0;
            update(this.ruleForm).then(() => {
              console.log(this.ruleForm)
              this.active++;
              alert("提交成功！")
            }).catch(() => {
              console.log("错误")
            })
          }
        });
      }
    },
    //图片上传
    handleRemove(file) {
      console.log(file);
    },
    handlePictureCardPreview(file) {
      this.dialogImageUrl = file.url;
      this.dialogVisible = true;
    },

    handleDownload(file) {
      console.log(file);
    },

    //图片提示
    openClickone() {
      this.$alert(
        '<div class="img-box" style="width: 100%; height: 100%;"><img src="https://img.ikstatic.cn/MTU1NjU0NDQwNDUyOSM3NTAjcG5n.png" alt="" style="width: auto; max-width: 100%; height: auto;padding: 20px;"></div>', {
          dangerouslyUseHTMLString: true
        });
    },
    openClicktwo() {
      this.$alert(
        '<div class="img-box" style="width: 100%; height: 100%;"><img src="http://img.ikstatic.cn/MTU1NjU0NDM2NTM4NiMxODAjcG5n.png" alt="" style="width: auto; max-width: 100%; height: auto;padding: 20px;"></div>', {
          dangerouslyUseHTMLString: true
        });
    },
    openClickthree() {
      this.$alert(
        '<div class="img-box" style="width: 100%; height: 100%;"><img src="https://img.ikstatic.cn/MTY3Njk3MjQyNTA0OSM1NTUjcG5n.png" alt="" style="width: auto; max-width: 100%; height: auto;padding: 20px;"></div>', {
          dangerouslyUseHTMLString: true
        });
    },

    //退出
    outLogin() {
      //调用退出方法
      this.$store.dispatch("LogOut").then(() => {
        this.reset()
        this.$router.replace({name: '/login'});
      })

    }

  },

};
</script>

<style>
.inside {
  width: 1080px;
  margin: 0 auto;
  background-color: white;
  -webkit-box-orient: vertical;
  -webkit-box-direction: normal;
  -webkit-flex-direction: column;
  -ms-flex-direction: column;
  flex-direction: column;
  min-height: 100vh !important;
  height: auto;
  display: flex;
}

.title {
  height: 40px;
  width: 1080px;
  background-image: linear-gradient(135deg, #3BC8F7, #03B3F7);
  -webkit-flex-shrink: 0;
  -ms-flex-negative: 0;
  flex-shrink: 0;
  -webkit-flex-basis: 40px;
  -ms-flex-preferred-size: 40px;
  flex-basis: 40px;
  -webkit-box-align: center;
  -webkit-align-items: center;
  -ms-flex-align: center;
  align-items: center;
  -webkit-box-pack: justify;
  -webkit-justify-content: space-between;
  -ms-flex-pack: justify;
  justify-content: space-between;
}

.title-name {
  font-size: 18px;
  color: #fff;
  letter-spacing: 0;
  line-height: 18px;
  margin-left: 22px;
  margin-bottom: 0;
  float: left;
  margin-top: 10px;
}

.user-info {
  display: -webkit-box;
  display: -webkit-flex;
  display: -ms-flexbox;
  display: flex;
  margin-right: 24px;
  font-size: 12px;
  line-height: 12px;
  letter-spacing: 0;
  -webkit-box-align: center;
  -webkit-align-items: center;
  -ms-flex-align: center;
  align-items: center;
  color: #fff;
  float: right;
  margin-top: 0.625rem;
}

.user-id {
  text-align: right;
}

.interval {
  height: 18px;
  width: 1px;
  background-color: #fff;
  margin: 0 10px;
}

.logout {
  cursor: pointer;
}

.el-step__title.is-finish {
  color: #3BC8F7;
}

.el-step__description.is-finish {
  color: #3BC8F7;
}

.el-step__head.is-finish {
  color: #3BC8F7;
  border-color: #3BC8F7;
}

.el-step__title.is-process {
  color: gray;
}

.el-step__description.is-process {
  color: gray;
}

.el-step__description.is-process {
  color: gray;
}

.el-step__head.is-process {
  color: gray;
}

.name-notice {
  clear: both;
  min-height: 22px;
  margin-top: -2px;
  color: rgba(0, 0, 0, .45);
  font-size: 14px;
  line-height: 1.5;
  margin-top: 10px;
  width: 60%;
}

.hr-solid {
  border: 0;
  border-top: 1px solid #eaeaee;
}

.message-title {
  font-size: 14px;
  color: #333;
  letter-spacing: -.5px;
  line-height: 1.4;
  padding: 5px 0;
  border-top: 1px solid #f4f4f4;
  padding: 20px 50px;
}

.content-stespone > .el-input {
  width: 60%;
}

.uoload-notice {
  font-size: 12px;
  margin-left: 15px;
  color: #999;
}

.button_message {
  background-color: #3BC8F7;
  margin-top: 10px;
  color: white;
}
</style>
