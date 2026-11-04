<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="来源" prop="resourceKind">
        <el-input
          v-model="queryParams.resourceKind"
          placeholder="请输入来源"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="到账账户" prop="account">
        <el-input
          v-model="queryParams.account"
          placeholder="请输入到账账户"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="到账金额" prop="amount">
        <el-input
          v-model="queryParams.amount"
          placeholder="请输入到账金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单号" prop="tradeNo">
        <el-input
          v-model="queryParams.tradeNo"
          placeholder="请输入订单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="流水号" prop="notifyId">
        <el-input
          v-model="queryParams.notifyId"
          placeholder="请输入流水号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="操作人id" prop="operId">
        <el-input
          v-model="queryParams.operId"
          placeholder="请输入操作人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="操作人" prop="operPerson">
        <el-input
          v-model="queryParams.operPerson"
          placeholder="请输入操作人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <!-- <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['money:MoneyCompanyIncomeLog:add']"
        >新增</el-button>
      </el-col> -->
      <!-- <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['money:MoneyCompanyIncomeLog:edit']"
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
          v-hasPermi="['money:MoneyCompanyIncomeLog:remove']"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['money:MoneyCompanyIncomeLog:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="MoneyCompanyIncomeLogList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="id" align="center" prop="id" /> -->
      <el-table-column label="账户类型" align="center" prop="accountType" />
      <el-table-column label="来源" align="center" prop="resourceKind" />
      <el-table-column label="到账账户" align="center" prop="account" />
      <el-table-column label="到账金额" align="center" prop="amount" />
      <el-table-column label="订单号" align="center" prop="tradeNo" />
      <el-table-column label="流水号" align="center" prop="notifyId" />
      <!-- <el-table-column label="操作人id" align="center" prop="operId" />
      <el-table-column label="操作人" align="center" prop="operPerson" /> -->
      <el-table-column label="回调数据" align="center" prop="notify">
  <template slot-scope="scope">
    <el-tooltip
      :content="scope.row.notify || ' '"
      placement="top-start"
      effect="light"
      :visible-arrow="true"
      :open-delay="500">
      <span @click="showFullNotify(scope.row.notify)">
        {{ getNotifyDisplayText(scope.row.notify) }}
      </span>
    </el-tooltip>
  </template>
</el-table-column>      
<!-- <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['money:MoneyCompanyIncomeLog:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['money:MoneyCompanyIncomeLog:remove']"
          >删除</el-button>
        </template>
      </el-table-column> -->
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改公司账户记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="来源" prop="resourceKind">
          <el-input v-model="form.resourceKind" placeholder="请输入来源" />
        </el-form-item>
        <el-form-item label="到账账户" prop="account">
          <el-input v-model="form.account" placeholder="请输入到账账户" />
        </el-form-item>
        <el-form-item label="到账金额" prop="amount">
          <el-input v-model="form.amount" placeholder="请输入到账金额" />
        </el-form-item>
        <el-form-item label="流水号" prop="notifyId">
          <el-input v-model="form.notifyId" placeholder="请输入流水号" />
        </el-form-item>
        <!-- <el-form-item label="操作人id" prop="operId">
          <el-input v-model="form.operId" placeholder="请输入操作人id" />
        </el-form-item>
        <el-form-item label="操作人" prop="operPerson">
          <el-input v-model="form.operPerson" placeholder="请输入操作人" />
        </el-form-item> -->
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listMoneyCompanyIncomeLog, getMoneyCompanyIncomeLog, delMoneyCompanyIncomeLog, addMoneyCompanyIncomeLog, updateMoneyCompanyIncomeLog } from "@/api/money/MoneyCompanyIncomeLog";

export default {
  name: "MoneyCompanyIncomeLog",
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
      // 公司账户记录表格数据
      MoneyCompanyIncomeLogList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        accountType: null,
        resourceKind: null,
        account: null,
        amount: null,
        tradeNo: null,
        notifyId: null,
        operId: null,
        operPerson: null,
        notify: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        accountType: [
          { required: true, message: "账户类型不能为空", trigger: "change" }
        ],
        resourceKind: [
          { required: true, message: "来源不能为空", trigger: "blur" }
        ],
        account: [
          { required: true, message: "到账账户不能为空", trigger: "blur" }
        ],
        amount: [
          { required: true, message: "到账金额不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询公司账户记录列表 */
    getList() {
      this.loading = true;
      listMoneyCompanyIncomeLog(this.queryParams).then(response => {
        this.MoneyCompanyIncomeLogList = response.rows;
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
        accountType: null,
        resourceKind: null,
        account: null,
        amount: null,
        tradeNo: null,
        notifyId: null,
        addTime: null,
        updateTime: null,
        deleteTime: null,
        operId: null,
        operPerson: null,
        notify: null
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
      this.title = "添加公司账户记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getMoneyCompanyIncomeLog(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改公司账户记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMoneyCompanyIncomeLog(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMoneyCompanyIncomeLog(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除公司账户记录编号为"' + ids + '"的数据项？').then(function() {
        return delMoneyCompanyIncomeLog(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('money/MoneyCompanyIncomeLog/export', {
        ...this.queryParams
      }, `MoneyCompanyIncomeLog_${new Date().getTime()}.xlsx`)
    },showFullNotify(notify) {
      this.$alert(notify, 'notify', {
        confirmButtonText: '确定',
        dangerouslyUseHTMLString: true,
        type: 'info'
      });
    },getNotifyDisplayText(notify) {
      if (!notify) return ' ';
      return notify.slice(0, 20) + (notify.length > 20 ? '...' : '');
    }
  }
};
</script>
