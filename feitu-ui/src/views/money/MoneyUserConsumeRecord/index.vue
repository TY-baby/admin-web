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
      <el-form-item label="消费兔币" prop="consumeDiamond">
        <el-input
          v-model="queryParams.consumeDiamond"
          placeholder="请输入消费兔币数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单号" prop="orderId">
        <el-input
          v-model="queryParams.orderId"
          placeholder="请输入订单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="详情" prop="description">
        <el-input
          v-model="queryParams.description"
          placeholder="请输入详情"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="时间" prop="time">
        <el-date-picker clearable
          v-model="queryParams.time"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择时间">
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
          v-hasPermi="['money:MoneyUserConsumeRecord:add']"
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
          v-hasPermi="['money:MoneyUserConsumeRecord:edit']"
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
          v-hasPermi="['money:MoneyUserConsumeRecord:remove']"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['money:MoneyUserConsumeRecord:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="MoneyUserConsumeRecordList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="id" align="center" prop="id" /> -->
      <el-table-column label="用户id" align="center" prop="userId" />
      <el-table-column label="昵称" align="center" prop="nickName" />
      <el-table-column label="消费兔币数" align="center" prop="consumeDiamond" />
      <el-table-column label="消费类型" align="center" prop="type" >
        <template slot-scope="scope">
    {{ formatType(scope.row.type) }}
  </template>
      </el-table-column>
      <el-table-column label="订单号" align="center" prop="orderId" />
      <!-- <el-table-column label="详情" align="center" prop="description" /> -->
      <el-table-column label="时间" align="center" prop="time" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.time, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <!-- <el-table-column label="状态" align="center" prop="status" >
        <template slot-scope="scope">
    {{ formatStatus(scope.row.status) }}
  </template>
      </el-table-column> -->
      <!-- <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['money:MoneyUserConsumeRecord:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['money:MoneyUserConsumeRecord:remove']"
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

    <!-- 添加或修改用户消费记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="用户id" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入用户id" />
        </el-form-item>
        <el-form-item label="消费兔币数" prop="consumeDiamond">
          <el-input v-model="form.consumeDiamond" placeholder="请输入消费兔币数" />
        </el-form-item>
        <el-form-item label="订单号" prop="orderId">
          <el-input v-model="form.orderId" placeholder="请输入订单号" />
        </el-form-item>
        <!-- <el-form-item label="详情" prop="description">
          <el-input v-model="form.description" placeholder="请输入详情" />
        </el-form-item> -->
        <el-form-item label="时间" prop="time">
          <el-date-picker clearable
            v-model="form.time"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择时间">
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
import { listMoneyUserConsumeRecord, getMoneyUserConsumeRecord, delMoneyUserConsumeRecord, addMoneyUserConsumeRecord, updateMoneyUserConsumeRecord } from "@/api/money/MoneyUserConsumeRecord";

export default {
  name: "MoneyUserConsumeRecord",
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
      // 用户消费记录表格数据
      MoneyUserConsumeRecordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        consumeDiamond: null,
        type: null,
        orderId: null,
        description: null,
        time: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  activated(){
    if (this.$route.query.userId) {
      this.queryParams.userId = this.$route.query.userId
      this.queryParams.type = this.$route.query.type
      listMoneyUserConsumeRecord(this.queryParams).then(response => {
        this.MoneyUserConsumeRecordList = response.rows;
        this.total = response.total;
        this.loading = false;
        this.$route.query.userId = undefined;
        this.$route.query.type = undefined;
      });
    }else {
      this.queryParams.userId = undefined;
      this.queryParams.type = undefined;
    }
    this.getList();
  },
  created() {
    if (this.$route.query.userId) {
      this.queryParams.userId = this.$route.query.userId
      this.queryParams.type = this.$route.query.type
      listMoneyUserConsumeRecord(this.queryParams).then(response => {
        this.MoneyUserConsumeRecordList = response.rows;
        this.total = response.total;
        this.loading = false;
        this.$route.query.userId = undefined;
        this.$route.query.type = undefined;
      });
    }
    this.getList();
  },
  methods: {
    /** 查询用户消费记录列表 */
    getList() {
      this.loading = true;
      listMoneyUserConsumeRecord(this.queryParams).then(response => {
        this.MoneyUserConsumeRecordList = response.rows;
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
        consumeDiamond: null,
        type: null,
        orderId: null,
        description: null,
        time: null,
        status: null,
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
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加用户消费记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getMoneyUserConsumeRecord(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改用户消费记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMoneyUserConsumeRecord(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMoneyUserConsumeRecord(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除用户消费记录编号为"' + ids + '"的数据项？').then(function() {
        return delMoneyUserConsumeRecord(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('money/MoneyUserConsumeRecord/export', {
        ...this.queryParams
      }, `MoneyUserConsumeRecord_${new Date().getTime()}.xlsx`)
    },
formatStatus(status) {
  if (status === 0) return "正常";
  if (status === 1) return "用户删除";
  return "";
},
formatType(type) {
  if (type === "gift") return "送礼";
  if (type === "attire_attire_type") return "购买装扮";
  if (type === "exchange") return "兑换酷币";
  if(type === "noble_noble_type") return "购买贵族";
  if(type==="LH-M") return "购买厅播靓号";
  if(type==="LH-S") return"购买个播靓号";
  if(type==="box") return "开宝箱";
  if(type==="VIP_O") return"VIP";
  return "";
}
  }
};
</script>
