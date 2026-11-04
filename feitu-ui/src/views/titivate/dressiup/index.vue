<template>
  <div class="app-container">
    <el-form :model="queryParams" :rules="rules" ref="queryForm" size="small" :inline="true" v-show="showSearch"
             label-width="68px"
    >
      <el-form-item label="用户" prop="sdfa">
        <el-input
          v-model="queryParams.user"
          placeholder="请输入用户账号或用户ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="记录日期" label-width="160">
        <div class="block">
          <el-date-picker
            v-model="createDate"
            type="datetimerange"
            :picker-options="pickerOptions"
            value-format="yyyy-MM-dd HH:mm:ss"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            align="right"
          />
        </div>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['titivate:dressiup:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="dressiupList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="序号" align="center" type="index" :index="indexMethod"></el-table-column>
      <el-table-column label="用户" align="center" prop="userName"/>
      <el-table-column label="装扮类型" align="center" prop="categoryName"/>
      <el-table-column label="装扮" align="center" prop="myattireName"/>
      <el-table-column label="装扮时间" align="center" prop="createdTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createdTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="更新时间" align="center" prop="updatedTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.updatedTime, '{y}-{m}-{d}') }}</span>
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
  </div>
</template>

<script>
import { listDressiup, getDressiup, delDressiup, addDressiup, updateDressiup } from '@/api/titivate/dressiup'

export default {
  name: 'Dressiup',
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 用户装扮记录表格数据
      dressiupList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 处理时间,不允许超过当前时间段
      pickerOptions: {
        disabledDate(time) {
          return time.getTime() > Date.now()
        }
      },
      createDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        user: null,
        userId: null,
        userName: null,
        myattireId: null,
        myattireName: null,
        categoryId: null,
        categoryName: null,
        createdTime: null,
        createDate1: null,
        createDate2: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        userName: [
          { required: true, message: '用户不能为空', trigger: 'blur' }
        ],
        sdfa: [
          { required: true, message: '请输出用户ID或用户的手机号', trigger: 'red' },
          { pattern: /^\d{1,10}$/, message: '请输入小于11位的数字', trigger: 'red' }
        ],
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    //序号递增
    indexMethod(index) {
      let limitpage = this.queryParams.pageSize // 每页条数
      let curpage = this.queryParams.pageNum // 当前页码
      return index + 1 + (curpage - 1) * limitpage
    },
    /** 查询用户装扮记录列表 */
    getList() {
      this.loading = true
      if(this.createDate instanceof Array){
        this.queryParams.createDate1 = this.createDate[0]
        this.queryParams.createDate2 = this.createDate[1]
        let changdu = this.queryParams.user + ''
        if (changdu.length == 11) {
          this.queryParams.userId = null
          this.queryParams.userName = this.queryParams.user
        } else {
          this.queryParams.userName = null
          this.queryParams.userId = this.queryParams.user
        }
      }
      else{
        this.queryParams.createDate1 = null
        this.queryParams.createDate2 = null
      }
      console.log(this.createDate)
      listDressiup(this.queryParams).then(response => {
        this.dressiupList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        userId: null,
        myattireId: null,
        categoryId: null,
        createdTime: null,
        updatedTime: null
      }
      this.resetForm('form')
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.createDate = []
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加用户装扮记录'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getDressiup(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改用户装扮记录'
      })
    },
    /** 提交按钮 */
    // submitForm() {
    //   this.$refs["form"].validate(valid => {
    //     if (valid) {
    //       if (this.form.id != null) {
    //         updateDressiup(this.form).then(response => {
    //           this.$modal.msgSuccess("修改成功");
    //           this.open = false;
    //           this.getList();
    //         });
    //       } else {
    //         addDressiup(this.form).then(response => {
    //           this.$modal.msgSuccess("新增成功");
    //           this.open = false;
    //           this.getList();
    //         });
    //       }
    //     }
    //   });
    // },
    /** 删除按钮操作 */
    // handleDelete(row) {
    //   const ids = row.id || this.ids;
    //   this.$modal.confirm('是否确认删除用户装扮记录编号为"' + ids + '"的数据项？').then(function() {
    //     return delDressiup(ids);
    //   }).then(() => {
    //     this.getList();
    //     this.$modal.msgSuccess("删除成功");
    //   }).catch(() => {});
    // },
    /** 导出按钮操作 */
    handleExport() {
      this.download('titivate/dressiup/export', {
        ...this.queryParams
      }, `dressiup_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
