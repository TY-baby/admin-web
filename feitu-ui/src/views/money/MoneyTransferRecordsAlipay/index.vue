<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="提现用户" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入发起提现用户"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单号" prop="outBizNo">
        <el-input
          v-model="queryParams.outBizNo"
          placeholder="请输入外部业务号，通常是订单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="流水号" prop="payFundOrderId">
        <el-input
          v-model="queryParams.payFundOrderId"
          placeholder="请输入支付宝支付资金流水号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="单据号" prop="orderId">
        <el-input
          v-model="queryParams.orderId"
          placeholder="请输入支付宝转账单据号(无需展示给用户)"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="转账金额" prop="transAmount">
        <el-input
          v-model="queryParams.transAmount"
          placeholder="请输入转账金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="支付宝ID" prop="account">
        <el-input
          v-model="queryParams.account"
          placeholder="请输入收款方的支付宝ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收款方" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入收款方姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="转账时间" prop="transDate">
        <el-date-picker clearable
          v-model="queryParams.transDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择转账时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="操作人" prop="oper">
        <el-input
          v-model="queryParams.oper"
          placeholder="请输入操作人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="操作人id" prop="operId">
        <el-input
          v-model="queryParams.operId"
          placeholder="请输入操作人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="操作时间" prop="editTime">
        <el-date-picker clearable
          v-model="queryParams.editTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择操作时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="发起时间" prop="commitTime">
        <el-date-picker clearable
          v-model="queryParams.commitTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择发起时间">
        </el-date-picker>
      </el-form-item>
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
          v-hasPermi="['money:MoneyTransferRecordsAlipay:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['money:MoneyTransferRecordsAlipay:edit']"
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
          v-hasPermi="['money:MoneyTransferRecordsAlipay:remove']"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['money:MoneyTransferRecordsAlipay:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="MoneyTransferRecordsAlipayList" @selection-change="handleSelectionChange">
      <!-- <el-table-column type="selection" width="55" align="center" /> -->
      <!-- <el-table-column label="自增主键" align="center" prop="id" /> -->
      <el-table-column label="提现用户" align="center" prop="userId" />
      <el-table-column label="昵称" align="center" prop="nickName" />
      <el-table-column label="外部业务号" align="center" prop="outBizNo" />
      <el-table-column label="资金流水号" align="center" prop="payFundOrderId" />
      <el-table-column label="转账单据号" align="center" prop="orderId" />
      <!-- <el-table-column label="状态" align="center" prop="status" /> -->

      <el-table-column label="状态" align="center" prop="status" >
              <template slot-scope="scope">
    {{ formatStatus(scope.row.status) }}
  </template>
      </el-table-column>
      
      <el-table-column label="提现金额" align="center" prop="transAmount" />
      <el-table-column label="收款方标识类型" align="center" prop="identityType" />
      <el-table-column label="收款方支付宝ID" align="center" prop="account" />
      <el-table-column label="收款方姓名" align="center" prop="name" />
      <el-table-column label="转账时间" align="center" prop="transDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.transDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="提现信息" align="center" prop="responseBody">
  <template slot-scope="scope">
    <el-tooltip
      :content="scope.row.responseBody || ' '"
      placement="top-start"
      effect="light"
      :visible-arrow="true"
      :open-delay="500">
      <span @click="showFullResponseBody(scope.row.responseBody)">
        {{ getResponseBodyDisplayText(scope.row.responseBody) }}
      </span>
    </el-tooltip>
  </template>
</el-table-column>
      <el-table-column label="操作人" align="center" prop="oper" />
      <el-table-column label="操作人id" align="center" prop="operId" />
      <el-table-column label="操作时间" align="center" prop="editTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.editTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="发起时间" align="center" prop="commitTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.commitTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <!-- <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['money:MoneyTransferRecordsAlipay:edit']"
          >修改</el-button> -->
          <el-button
          v-if="scope.row.status !== 'SUCCESS' && scope.row.status !== 'FAILED' && scope.row.status !== 'UNDERWAY' && scope.row.status !== 'REJECTED'"
            size="mini"
            type="text"
            icon="el-icon-success"
            @click="handleDelete(scope.row)"
            v-hasPermi="['money:MoneyTransferRecordsAlipay:update']"
          >提现通过</el-button>
          <el-button
          v-if="scope.row.status !== 'SUCCESS' && scope.row.status !== 'FAILED' && scope.row.status !== 'UNDERWAY' && scope.row.status !== 'REJECTED'"
            size="mini"
            type="text"
            icon="el-icon-error"
            @click="handleReject(scope.row)"
            v-hasPermi="['money:MoneyTransferRecordsAlipay:update']"
          >提现拒绝</el-button>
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

    <!-- 添加或修改转账记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="发起提现用户" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入发起提现用户" />
        </el-form-item>
        <el-form-item label="外部业务号，通常是订单号" prop="outBizNo">
          <el-input v-model="form.outBizNo" placeholder="请输入外部业务号，通常是订单号" />
        </el-form-item>
        <el-form-item label="支付宝支付资金流水号" prop="payFundOrderId">
          <el-input v-model="form.payFundOrderId" placeholder="请输入支付宝支付资金流水号" />
        </el-form-item>
        <el-form-item label="支付宝转账单据号(无需展示给用户)" prop="orderId">
          <el-input v-model="form.orderId" placeholder="请输入支付宝转账单据号(无需展示给用户)" />
        </el-form-item>
        <el-form-item label="转账金额" prop="transAmount">
          <el-input v-model="form.transAmount" placeholder="请输入转账金额" />
        </el-form-item>
        <el-form-item label="收款方的支付宝ID" prop="account">
          <el-input v-model="form.account" placeholder="请输入收款方的支付宝ID" />
        </el-form-item>
        <el-form-item label="收款方姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入收款方姓名" />
        </el-form-item>
        <el-form-item label="转账时间" prop="transDate">
          <el-date-picker clearable
            v-model="form.transDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择转账时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="操作人" prop="oper">
          <el-input v-model="form.oper" placeholder="请输入操作人" />
        </el-form-item>
        <el-form-item label="操作人id" prop="operId">
          <el-input v-model="form.operId" placeholder="请输入操作人id" />
        </el-form-item>
        <el-form-item label="操作时间" prop="editTime">
          <el-date-picker clearable
            v-model="form.editTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择操作时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="发起时间" prop="commitTime">
          <el-date-picker clearable
            v-model="form.commitTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择发起时间">
          </el-date-picker>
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
import { listMoneyTransferRecordsAlipay, getMoneyTransferRecordsAlipay, delMoneyTransferRecordsAlipay, addMoneyTransferRecordsAlipay, updateMoneyTransferRecordsAlipay,reject } from "@/api/money/MoneyTransferRecordsAlipay";

export default {
  name: "MoneyTransferRecordsAlipay",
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
      // 转账记录表格数据
      MoneyTransferRecordsAlipayList: [],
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
        payFundOrderId: null,
        orderId: null,
        status: null,
        transAmount: null,
        identityType: null,
        account: null,
        name: null,
        transDate: null,
        responseBody: null,
        oper: null,
        operId: null,
        editTime: null,
        commitTime: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        userId: [
          { required: true, message: "发起提现用户不能为空", trigger: "blur" }
        ],
        outBizNo: [
          { required: true, message: "外部业务号，通常是订单号不能为空", trigger: "blur" }
        ],
        status: [
          { required: true, message: " 不能为空", trigger: "change" }
        ],
        transAmount: [
          { required: true, message: "转账金额不能为空", trigger: "blur" }
        ],
        identityType: [
          { required: true, message: "收款方的标识类型不能为空", trigger: "change" }
        ],
        account: [
          { required: true, message: "收款方的支付宝ID不能为空", trigger: "blur" }
        ],
        name: [
          { required: true, message: "收款方姓名不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询转账记录列表 */
    getList() {
      this.loading = true;
      listMoneyTransferRecordsAlipay(this.queryParams).then(response => {
        this.MoneyTransferRecordsAlipayList = response.rows;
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
        nickName:null,
        outBizNo: null,
        payFundOrderId: null,
        orderId: null,
        status: null,
        transAmount: null,
        identityType: null,
        account: null,
        name: null,
        transDate: null,
        responseBody: null,
        oper: null,
        operId: null,
        editTime: null,
        commitTime: null,
        addTime: null,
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
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.outBizNo)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加转账记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getMoneyTransferRecordsAlipay(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改转账记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMoneyTransferRecordsAlipay(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMoneyTransferRecordsAlipay(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 通过按钮操作 */
    handleDelete(row) {
      const ids = row.outBizNo || this.ids;
      this.$modal.confirm('是否通过"' + ids + '"提现申请？').then(function() {
        return delMoneyTransferRecordsAlipay(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("操作完毕");
      }).catch(() => {});
    },
        /** 拒绝按钮操作 */
    handleReject(row) {
      const ids = row.outBizNo || this.ids;
      this.$modal.confirm('是否拒绝"' + ids + '"提现申请？').then(function() {
        return reject(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("操作完毕");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('money/MoneyTransferRecordsAlipay/export', {
        ...this.queryParams
      }, `MoneyTransferRecordsAlipay_${new Date().getTime()}.xlsx`)
    },showFullResponseBody(responseBody) {
      this.$alert(responseBody, 'responseBody', {
        confirmButtonText: '确定',
        dangerouslyUseHTMLString: true,
        type: 'info'
      });
    },getResponseBodyDisplayText(responseBody) {
      if (!responseBody) return ' ';
      return responseBody.slice(0, 20) + (responseBody.length > 20 ? '...' : '');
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
