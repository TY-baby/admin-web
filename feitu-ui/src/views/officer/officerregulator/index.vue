<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="客服id" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入客服id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客服工号" prop="jobNumber">
        <el-input
          v-model="queryParams.jobNumber"
          placeholder="请输入客服工号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客服昵称" prop="officerNickname">
        <el-input
          v-model="queryParams.officerNickname"
          placeholder="请输入客服昵称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="回复效率" prop="recoveryEfficiency">
        <el-input
          v-model="queryParams.recoveryEfficiency"
          placeholder="请输入回复效率"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客服状态" prop="conditionState">
        <el-input
          v-model="queryParams.conditionState"
          placeholder="请输入客服状态"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="创建时间" prop="foundTime">
        <el-date-picker clearable
                        v-model="queryParams.foundTime"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择创建时间">
        </el-date-picker>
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
          v-hasPermi="['officer:officerregulator:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['officer:officerregulator:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['officer:officerregulator:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['officer:officerregulator:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="officerregulatorList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="客服ID" align="center" prop="userId"/>
      <el-table-column label="客服工号" align="center" prop="jobNumber" width="180"/>
      <el-table-column label="客服头像" align="center" prop="avatar" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.avatar" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="客服昵称" align="center" prop="officerNickname" width="150"/>
      <el-table-column label="星级" align="center" prop="starLevle" width="150px">
        <template slot-scope="scope">
          <el-rate
            v-model="scope.row.starLevle"
            disabled
            :show-score="false"
            :tooltips="['1星', '2星', '3星', '4星', '5星']"
            :max="5"
          ></el-rate>
        </template>
      </el-table-column>
      <el-table-column label="回复占比" align="center" prop="recoveryEfficiency" class="custom-progress" width="150px">
        <template slot-scope="scope">
          <el-progress
            type="circle"
            :percentage="(scope.row.recoveryEfficiency * 10).toFixed(2)"
          ></el-progress>
        </template>
      </el-table-column>
      <el-table-column label="客服状态" align="center" prop="conditionState">
        <template slot-scope="scope">
          <span v-if="scope.row.conditionState==0" style="color: #13ce66">已激活</span>
          <span v-else-if="scope.row.conditionState==1" style="color: #8c939d">未激活</span>
          <span v-else-if="scope.row.conditionState==2" style="color: #ff4949">封禁</span>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="foundTime" width="155">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.foundTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="300">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-sunset"
            @click="registerOfficer(scope.row)"
            v-if="scope.row.conditionState === 1"
            v-hasPermi="['officer:officerregulator:regist']"
          >激活
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['officer:officerregulator:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['officer:officerregulator:remove']"
          >删除
          </el-button>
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

    <!-- 添加或修改客服管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="客服列表" prop="userId">
        <el-select v-model="form.userId" placeholder="请选择">
          <el-option
            v-for="item in officers"
            :key="item.value"
            :label="item.userId"
            :value="item.userId">
            <span style="float: left">{{ item.userId }}</span>
            <span style="float: right; color: #8492a6; font-size: 13px">{{ item.nickName }}</span>
          </el-option>
        </el-select>
        </el-form-item>
        <el-form-item label="客服头像" prop="avatar">
          <image-upload v-model="form.avatar"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listOfficerregulator,
  getOfficerregulator,
  delOfficerregulator,
  addOfficerregulator,
  updateOfficerregulator,
  registOfficer,
  getOfficersOfNotOnline
} from "@/api/officer/officerregulator";
export default {
  name: "Officerregulator",
  data() {
    return {
      officers:[],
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
      // 客服管理表格数据
      officerregulatorList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        starLevle: null,
        recoveryEfficiency: null,
        condition: null,
        foundTime: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    // 获取未激活客服列表
    getOfficers(){
      getOfficersOfNotOnline().then(res =>{
        this.officers = res.rows
      })
    },
    /** 查询客服管理列表 */
    getList() {
      this.loading = true;
      listOfficerregulator(this.queryParams).then(response => {
        this.officerregulatorList = response.rows;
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
        id: null,
        userId: null,
        jobNumber: null,
        officerNickname: null,
        starLevle: null,
        recoveryEfficiency: null,
        conditionState: null,
        foundTime: null,
        avatar:null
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
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.getOfficers();
      this.title = "添加客服管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      this.getOfficers();
      const id = row.id || this.ids
      getOfficerregulator(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改客服管理";
      });
    },
    registerOfficer(row) {
      // const ids = row.userId || this.ids;
      //     console.log(row.userId)
          registOfficer(row.userId).then(res => {
            this.$modal.msgSuccess("注册成功");
            this.getList();
          });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateOfficerregulator(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addOfficerregulator(this.form).then(response => {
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
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除客服管理编号为"' + ids + '"的数据项？').then(function () {
        return delOfficerregulator(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('officer/officerregulator/export', {
        ...this.queryParams
      }, `officerregulator_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
<style scoped>
.custom-progress {
  width: 20%;
  height: 20%;
}
</style>
