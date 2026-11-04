<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="用户id" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入用户id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单时间" prop="rechargeTime">
        <el-date-picker clearable
                        v-model="queryParams.rechargeTime"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择订单时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="完成时间" prop="endTime">
        <el-date-picker clearable
                        v-model="queryParams.endTime"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择完成时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="充值金额" prop="topUpAmount">
        <el-input
          v-model="queryParams.topUpAmount"
          placeholder="请输入充值金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="充值兔币" prop="rechargeDiamond">
        <el-input
          v-model="queryParams.rechargeDiamond"
          placeholder="请输入充值兔币数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="充值单号" prop="tradeNo">
        <el-input
          v-model="queryParams.tradeNo"
          placeholder="请输入充值平台订单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="充值状态" prop="state">
        <el-input
          v-model="queryParams.state"
          placeholder="0进行中 1成功 2失败"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="删除时间" prop="deleteTime">
        <el-date-picker clearable
          v-model="queryParams.deleteTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择删除时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="操作人ID" prop="operId">
        <el-input
          v-model="queryParams.operId"
          placeholder="请输入操作人ID"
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
          v-hasPermi="['money:MoneyRechargeRecord:add']"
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
          v-hasPermi="['money:MoneyRechargeRecord:edit']"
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
          v-hasPermi="['money:MoneyRechargeRecord:remove']"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['money:MoneyRechargeRecord:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="MoneyRechargeRecordList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <!-- <el-table-column label="id" align="center" prop="id" /> -->
      <el-table-column label="用户id" align="center" prop="userId"/>
      <el-table-column label="昵称" align="center" prop="nickName"/>
      <el-table-column label="订单时间" align="center" prop="rechargeTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.rechargeTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="完成时间" align="center" prop="endTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.endTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="充值金额" align="center" prop="topUpAmount"/>
      <el-table-column label="充值兔币" align="center" prop="rechargeDiamond"/>
      <el-table-column label="订单号" align="center" prop="outTradeNo"/>
      <el-table-column label="平台单号" align="center" prop="tradeNo"/>
      <el-table-column label="充值类型" align="center" prop="type">
        <template slot-scope="scope">
          {{ formatType(scope.row.type) }}
        </template>
      </el-table-column>
      <el-table-column label="充值状态" align="center" prop="state">
        <template slot-scope="scope">
          {{ formatState(scope.row.state) }}
        </template>
      </el-table-column>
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
      <!-- <el-table-column label="删除时间" align="center" prop="deleteTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deleteTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column> -->
      <!-- <el-table-column label="操作人ID" align="center" prop="operId" />
      <el-table-column label="操作人" align="center" prop="operPerson" /> -->
      <!-- <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['money:MoneyRechargeRecord:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['money:MoneyRechargeRecord:remove']"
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

    <!-- 添加或修改用户充值记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="用户id" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入用户id"/>
        </el-form-item>
        <el-form-item label="订单时间" prop="rechargeTime">
          <el-date-picker clearable
                          v-model="form.rechargeTime"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择订单时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="完成时间" prop="endTime">
          <el-date-picker clearable
                          v-model="form.endTime"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择完成时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="充值金额" prop="topUpAmount">
          <el-input v-model="form.topUpAmount" placeholder="请输入充值金额"/>
        </el-form-item>
        <el-form-item label="充值兔币数量" prop="rechargeDiamond">
          <el-input v-model="form.rechargeDiamond" placeholder="请输入充值兔币数量"/>
        </el-form-item>
        <el-form-item label="充值平台订单号" prop="tradeNo">
          <el-input v-model="form.tradeNo" placeholder="请输入充值平台订单号"/>
        </el-form-item>
        <!-- <el-form-item label="删除标识，0正常，1已删除" prop="delFlag">
          <el-input v-model="form.delFlag" placeholder="请输入删除标识，0正常，1已删除" />
        </el-form-item> -->
        <el-form-item label="充值状态 0进行中 1成功 2失败" prop="state">
          <el-input v-model="form.state" placeholder="请输入充值状态 0进行中 1成功 2失败"/>
        </el-form-item>
        <el-form-item label="删除时间" prop="deleteTime">
          <el-date-picker clearable
                          v-model="form.deleteTime"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择删除时间">
          </el-date-picker>
        </el-form-item>
        <!-- <el-form-item label="操作人ID" prop="operId">
          <el-input v-model="form.operId" placeholder="请输入操作人ID" />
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
import {
  listMoneyRechargeRecord,
  getMoneyRechargeRecord,
  delMoneyRechargeRecord,
  addMoneyRechargeRecord,
  updateMoneyRechargeRecord
} from "@/api/money/MoneyRechargeRecord";

export default {
  name: "MoneyRechargeRecord",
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
      // 用户充值记录表格数据
      MoneyRechargeRecordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        nickName: null,
        rechargeTime: null,
        endTime: null,
        topUpAmount: null,
        rechargeDiamond: null,
        tradeNo: null,
        type: null,
        state: null,
        notify: null,
        deleteTime: null,
        operId: null,
        operPerson: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        userId: [
          {required: true, message: "用户id不能为空", trigger: "blur"}
        ],
        rechargeTime: [
          {required: true, message: "订单时间不能为空", trigger: "blur"}
        ],
        topUpAmount: [
          {required: true, message: "充值金额不能为空", trigger: "blur"}
        ],
        rechargeDiamond: [
          {required: true, message: "充值兔币数量不能为空", trigger: "blur"}
        ],
        type: [
          {required: true, message: "1支付宝H5 2支付宝APP 3微信公众号不能为空", trigger: "change"}
        ],
        delFlag: [
          {required: true, message: "删除标识，0正常，1已删除不能为空", trigger: "blur"}
        ],
        state: [
          {required: true, message: "充值状态 0进行中 1成功 2失败不能为空", trigger: "blur"}
        ],
      }
    };
  },
  activated(){
    //创建页面
    if (this.$route.query.userId) {
      this.queryParams.userId = this.$route.query.userId
      listMoneyRechargeRecord(this.queryParams).then(response => {
        this.MoneyRechargeRecordList = response.rows;
        this.total = response.total;
        this.loading = false;
        this.$route.query.userId = undefined;
      });
    }else {
      this.queryParams.userId = undefined;
    }
   this.getList()
  },
  created() {
    if (this.$route.query.userId) {
      this.queryParams.userId = this.$route.query.userId
      listMoneyRechargeRecord(this.queryParams).then(response => {
        this.MoneyRechargeRecordList = response.rows;
        this.total = response.total;
        this.loading = false;
        this.$route.query.userId = undefined;
      });
    }
    this.getList();
  },
  methods: {
    /** 查询用户充值记录列表 */
    getList() {
      this.loading = true;
      listMoneyRechargeRecord(this.queryParams).then(response => {
        this.MoneyRechargeRecordList = response.rows;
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
        rechargeTime: null,
        endTime: null,
        topUpAmount: null,
        rechargeDiamond: null,
        outTradeNo: null,
        tradeNo: null,
        type: null,
        delFlag: null,
        state: null,
        notify: null,
        addTime: null,
        updateTime: null,
        deleteTime: null,
        operId: null,
        operPerson: null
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
      this.title = "添加用户充值记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getMoneyRechargeRecord(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改用户充值记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMoneyRechargeRecord(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMoneyRechargeRecord(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除用户充值记录编号为"' + ids + '"的数据项？').then(function () {
        return delMoneyRechargeRecord(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('money/MoneyRechargeRecord/export', {
        ...this.queryParams
      }, `MoneyRechargeRecord_${new Date().getTime()}.xlsx`)
    }, showFullNotify(notify) {
      this.$alert(notify, 'notify', {
        confirmButtonText: '确定',
        dangerouslyUseHTMLString: true,
        type: 'info'
      });
    }, getNotifyDisplayText(notify) {
      if (!notify) return ' ';
      return notify.slice(0, 20) + (notify.length > 20 ? '...' : '');
    }, formatState(state) {
      if (state === 0) return "进行中";
      if (state === 1) return "充值成功";
      if (state === 2) return "充值失败";
      return "";
    },
    formatType(type) {
      if (type === "1") return "支付宝H5";
      if (type === "2") return "支付宝App";
      if (type === "3") return "微信公众号";

      return "";
    }
  }
};
</script>
