<template>
  <el-form ref="form" :model="form" label-width="80px">
    <el-form-item label="更新内容">
      <editor v-model="form.info" :min-height="192"/>
    </el-form-item>
    <el-form-item label="版本号">
      <el-input v-model="form.version" :placeholder="'以前版本:'+version.version"></el-input>
    </el-form-item>
    <el-form-item label="大小版本">
      <el-radio v-model="radio" label="1">热更新</el-radio>
      <el-radio v-model="radio" label="0">版本大更新</el-radio>
    </el-form-item>
    <el-form-item label="文件">
      <file-o-s-s  v-model="form.fileUrl" class="imgUpLoad"/>
    </el-form-item>
    <el-button type="primary" @click="submitForm" v-hasPermi="['system:versioning:add']" style="margin-left: 20px">确 定</el-button>
    <el-button @click="cancel">取 消</el-button>

  </el-form>

</template>

<script>
import { getVersion,  updateVersion } from "@/api/version/version";
import FileOSS from "@/components/FileOSS/index.vue";

export default {
  name: "Purchase",
  components:{
    FileOSS,
  },
  data() {
    return {
      radio: '1',
      // 遮罩层
      loading: true,
      // 是否显示弹出层
      open: false,
      // 表单参数
      form: {fileUrl:''},
      version:{},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getVersion();
  },
  methods: {
    getVersion() {
      this.loading = true;
      getVersion({}).then(response => {
        console.log(response)
        this.version = response.data
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {};
      this.resetForm("form");
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    /** 提交按钮 */
    submitForm() {
      console.log(this.form.fileUrl)
      console.log(this.radio)
      this.$refs["form"].validate(valid => {
        if (valid) {
          updateVersion({info:this.form.info,version:this.form.version,updateV:this.radio,fileUrl:this.form.fileUrl}).then(res=>{
            this.$modal.msgSuccess("修改成功");
            this.form = {}
            console.log(res)
          }).catch(res=>{
            this.$modal.msgWarning("失败失败");
            this.form ={}
            console.log(res)
          })
        }
      });


      this.getVersion();
    },

  }
};
</script>
