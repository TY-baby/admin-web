<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="提现用户" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入提现用户"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="提现单号" prop="outBizNo">
        <el-input
          v-model="queryParams.outBizNo"
          placeholder="请输入提现单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="提现金额" prop="amount">
        <el-input
          v-model="queryParams.amount"
          placeholder="请输入提现金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="到账金额" prop="transAmount">
        <el-input
          v-model="queryParams.transAmount"
          placeholder="请输入扣除手续费后实际金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="手续费" prop="six">
        <el-input
          v-model="queryParams.six"
          placeholder="请输入手续费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收款方" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入收款方"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用户手机" prop="mobile">
        <el-input
          v-model="queryParams.mobile"
          placeholder="请输入用户手机号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="身份证号" prop="identity">
        <el-input
          v-model="queryParams.identity"
          placeholder="请输入身份证号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="提现账号" prop="bankAccount">
        <el-input
          v-model="queryParams.bankAccount"
          placeholder="请输入提现账号(可以是银行账号或支付宝账号)"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发起时间" prop="commitTime">
        <el-date-picker clearable
          v-model="queryParams.commitTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择发起时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="结束时间" prop="endTime">
        <el-date-picker clearable
          v-model="queryParams.endTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择结束时间">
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
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['money:trans:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="transList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="自增主键" align="center" prop="id" /> -->
      <el-table-column label="提现用户" align="center" prop="userId" />
      <el-table-column label="提现单号" align="center" prop="outBizNo" />
      <el-table-column label="提现状态" align="center" prop="status" >
              <template slot-scope="scope">
    {{ formatStatus(scope.row.status) }}
  </template>
      </el-table-column>      <el-table-column label="提现金额" align="center" prop="amount" />
      <el-table-column label="到账金额" align="center" prop="transAmount" />
      <!-- <el-table-column label="手续费" align="center" prop="six" /> -->
      <el-table-column label="收款方" align="center" prop="name" />
      <el-table-column label="用户手机号" align="center" prop="mobile" />
      <el-table-column label="身份证号" align="center" prop="identity" />
      <el-table-column label="提现账号" align="center" prop="bankAccount" />
      <el-table-column label="账户类型" align="center" prop="salaryType" />
      <el-table-column label="回调" align="center" prop="notify">
  <template slot-scope="scope">
    <el-tooltip
      :content="scope.row.notify"
      placement="top-start"
      effect="light"
      :visible-arrow="true"
      :open-delay="500">
      <span @click="showFullNotify(scope.row.notify)">
        {{ scope.row.notify ? (scope.row.notify.slice(0, 20) + (scope.row.notify.length > 20 ? '...' : '')) : '' }}
      </span>
    </el-tooltip>
  </template>
</el-table-column>
      <el-table-column label="发起时间" align="center" prop="commitTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.commitTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="结束时间" align="center" prop="endTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.endTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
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

    <!-- 添加或修改工猫提现对话框 -->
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
import { listTrans, getTrans, delTrans, addTrans, updateTrans } from "@/api/money/trans";

export default {
  name: "Trans",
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
      // 工猫提现表格数据
      transList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        outBizNo: null,
        status: null,
        amount: null,
        transAmount: null,
        six: null,
        name: null,
        mobile: null,
        identity: null,
        bankAccount: null,
        salaryType: null,
        notify: null,
        commitTime: null,
        endTime: null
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
    /** 查询工猫提现列表 */
    getList() {
      this.loading = true;
      listTrans(this.queryParams).then(response => {
        console.log(response.rows);
        this.transList = response.rows;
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
        outBizNo: null,
        status: null,
        amount: null,
        transAmount: null,
        six: null,
        name: null,
        mobile: null,
        identity: null,
        bankAccount: null,
        salaryType: null,
        notify: null,
        commitTime: null,
        endTime: null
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
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加工猫提现";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTrans(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改工猫提现";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateTrans(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTrans(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除工猫提现编号为"' + ids + '"的数据项？').then(function() {
        return delTrans(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('money/trans/export', {
        ...this.queryParams
      }, `trans_${new Date().getTime()}.xlsx`)
    },showFullNotify(notify) {
    this.$alert(notify, 'notify', {
      confirmButtonText: '确定',
      dangerouslyUseHTMLString: true,
      type: 'info'
    });
  },
formatStatus(status) {
  if (status === 'SUCCESS') return "提现成功";
  if (status === 'SUBMITTED') return "待审核";
  if (status === 'REJECTED') return "已拒绝";
  if (status === 'FAILED') return "提现失败";
  if (status === 'UNDERWAY') return "进行中";
  return "";
}
  }
};
</script>
