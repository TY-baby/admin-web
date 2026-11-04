<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="方式：支付宝、微信、银行卡" prop="way">
        <el-input
          v-model="queryParams.way"
          placeholder="请输入方式：支付宝、微信、银行卡"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="来源：装扮、收礼抽成、很多很多。。。。" prop="resourceKind">
        <el-input
          v-model="queryParams.resourceKind"
          placeholder="请输入来源：装扮、收礼抽成、很多很多。。。。"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="来源账户 比如往账户www转账20钻--》这里就应该填www" prop="account">
        <el-input
          v-model="queryParams.account"
          placeholder="请输入来源账户 比如往账户www转账20钻--》这里就应该填www"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="本次交易钻石数量--》转账20钻：-20 用户购买20钻装饰：+20" prop="diamond">
        <el-input
          v-model="queryParams.diamond"
          placeholder="请输入本次交易钻石数量--》转账20钻：-20 用户购买20钻装饰：+20"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="增加时间" prop="addTime">
        <el-date-picker clearable
          v-model="queryParams.addTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择增加时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="删除时间" prop="deleteTime">
        <el-date-picker clearable
          v-model="queryParams.deleteTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择删除时间">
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
          v-hasPermi="['money:companydiamond:add']"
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
          v-hasPermi="['money:companydiamond:edit']"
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
          v-hasPermi="['money:companydiamond:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['money:companydiamond:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="companydiamondList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="id" align="center" prop="id" />
      <el-table-column label="方式：支付宝、微信、银行卡" align="center" prop="way" />
      <el-table-column label="来源：装扮、收礼抽成、很多很多。。。。" align="center" prop="resourceKind" />
      <el-table-column label="来源账户 比如往账户www转账20钻--》这里就应该填www" align="center" prop="account" />
      <el-table-column label="本次交易钻石数量--》转账20钻：-20 用户购买20钻装饰：+20" align="center" prop="diamond" />
      <el-table-column label="增加时间" align="center" prop="addTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.addTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="删除时间" align="center" prop="deleteTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deleteTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['money:companydiamond:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['money:companydiamond:remove']"
          >删除</el-button>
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

    <!-- 添加或修改公司账户对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="方式：支付宝、微信、银行卡" prop="way">
          <el-input v-model="form.way" placeholder="请输入方式：支付宝、微信、银行卡" />
        </el-form-item>
        <el-form-item label="来源：装扮、收礼抽成、很多很多。。。。" prop="resourceKind">
          <el-input v-model="form.resourceKind" placeholder="请输入来源：装扮、收礼抽成、很多很多。。。。" />
        </el-form-item>
        <el-form-item label="来源账户 比如往账户www转账20钻--》这里就应该填www" prop="account">
          <el-input v-model="form.account" placeholder="请输入来源账户 比如往账户www转账20钻--》这里就应该填www" />
        </el-form-item>
        <el-form-item label="本次交易钻石数量--》转账20钻：-20 用户购买20钻装饰：+20" prop="diamond">
          <el-input v-model="form.diamond" placeholder="请输入本次交易钻石数量--》转账20钻：-20 用户购买20钻装饰：+20" />
        </el-form-item>
        <el-form-item label="增加时间" prop="addTime">
          <el-date-picker clearable
            v-model="form.addTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择增加时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="删除时间" prop="deleteTime">
          <el-date-picker clearable
            v-model="form.deleteTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择删除时间">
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
import { listCompanydiamond, getCompanydiamond, delCompanydiamond, addCompanydiamond, updateCompanydiamond } from "@/api/money/companydiamond";

export default {
  name: "Companydiamond",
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
      // 公司账户表格数据
      companydiamondList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        way: null,
        resourceKind: null,
        account: null,
        diamond: null,
        addTime: null,
        deleteTime: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        way: [
          { required: true, message: "方式：支付宝、微信、银行卡不能为空", trigger: "blur" }
        ],
        resourceKind: [
          { required: true, message: "来源：装扮、收礼抽成、很多很多。。。。不能为空", trigger: "blur" }
        ],
        account: [
          { required: true, message: "来源账户 比如往账户www转账20钻--》这里就应该填www不能为空", trigger: "blur" }
        ],
        diamond: [
          { required: true, message: "本次交易钻石数量--》转账20钻：-20 用户购买20钻装饰：+20不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询公司账户列表 */
    getList() {
      this.loading = true;
      listCompanydiamond(this.queryParams).then(response => {
        this.companydiamondList = response.rows;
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
        way: null,
        resourceKind: null,
        account: null,
        diamond: null,
        addTime: null,
        deleteTime: null,
        updateTime: null,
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
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加公司账户";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCompanydiamond(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改公司账户";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCompanydiamond(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCompanydiamond(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除公司账户编号为"' + ids + '"的数据项？').then(function() {
        return delCompanydiamond(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('money/companydiamond/export', {
        ...this.queryParams
      }, `companydiamond_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
