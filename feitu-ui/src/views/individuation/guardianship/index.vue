<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="登录时间">
        <el-date-picker
          v-model="daterangeLoginTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">

      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="guardianshipList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="用户信息" align="center" prop="userName" width="240px"   :show-overflow-tooltip='true'>
        <template slot-scope="scope">
          <div class="demo-type">
            <!--            左边头像-->
            <div class="left-img">
              <el-avatar :size="70"
                         :src="scope.row.avatar"></el-avatar>
            </div>
            <!--            右边描述-->
            <div class="right-desc">
              <div class="li-txt" >飞兔ID：{{scope.row.userId}}</div>
              <div class="li-txt">昵称：{{scope.row.nickName}}</div>
              <div class="li-txt">性别：{{scope.row.sex==0?'男':'女'}}</div>
            </div>
          </div>

        </template>
      </el-table-column>
      <el-table-column label="登录时间" align="center" prop="loginTime" >
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.loginTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="guardianshipStatus" >
        <template slot-scope="scope">
          <el-tag type="success" v-if="scope.row.guardianshipStatus==0">关闭</el-tag>
          <el-tag type="warning" v-if="scope.row.guardianshipStatus==1">开启</el-tag>
          <el-tag type="danger" v-if="scope.row.guardianshipStatus==2">限制</el-tag>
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

    <!-- 添加或修改青少年监护模式对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listGuardianship, getGuardianship, delGuardianship, addGuardianship, updateGuardianship } from "@/api/individuation/guardianship";

export default {
  name: "Guardianship",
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
      // 青少年监护模式表格数据
      guardianshipList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 修改时间时间范围
      daterangeLoginTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        loginTime: null,
        guardianshipStatus: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询青少年监护模式列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeLoginTime && '' != this.daterangeLoginTime) {
        this.queryParams.params["beginLoginTime"] = this.daterangeLoginTime[0];
        this.queryParams.params["endLoginTime"] = this.daterangeLoginTime[1];
      }
      listGuardianship(this.queryParams).then(response => {
        this.guardianshipList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        guardianshipId: null,
        userId: null,
        password: null,
        loginTime: null,
        startTime: null,
        endTime: null,
        guardianshipStatus: null,
        createTime: null,
        updateTime: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.daterangeLoginTime = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.guardianshipId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加青少年监护模式";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const guardianshipId = row.guardianshipId || this.ids
      getGuardianship(guardianshipId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改青少年监护模式";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.guardianshipId != null) {
            updateGuardianship(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addGuardianship(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const guardianshipIds = row.guardianshipId || this.ids;
      this.$modal.confirm('是否确认删除青少年监护模式编号为"' + guardianshipIds + '"的数据项？').then(function() {
        return delGuardianship(guardianshipIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('individuation/guardianship/export', {
        ...this.queryParams
      }, `guardianship_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
