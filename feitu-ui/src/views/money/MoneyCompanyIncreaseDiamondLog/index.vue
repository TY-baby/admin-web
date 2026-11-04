<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="主播id" prop="anchorId">
        <el-input
          v-model="queryParams.anchorId"
          placeholder="请输入主播id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="新增钻石" prop="increaseDiamond">
        <el-input
          v-model="queryParams.increaseDiamond"
          placeholder="请输入新增钻石数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="新增时间" prop="increaseTime">
        <el-date-picker clearable
          v-model="queryParams.increaseTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择新增时间">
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
          v-hasPermi="['money:MoneyCompanyIncreaseDiamondLog:add']"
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
          v-hasPermi="['money:MoneyCompanyIncreaseDiamondLog:edit']"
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
          v-hasPermi="['money:MoneyCompanyIncreaseDiamondLog:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['money:MoneyCompanyIncreaseDiamondLog:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="MoneyCompanyIncreaseDiamondLogList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="ID" align="center" prop="id" /> -->
      <el-table-column label="主播id" align="center" prop="anchorId" />
      <el-table-column label="新增钻石" align="center" prop="increaseDiamond" />
      <el-table-column label="新增时间" align="center" prop="increaseTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.increaseTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作人ID" align="center" prop="operId" />
      <el-table-column label="操作人" align="center" prop="operPerson" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['money:MoneyCompanyIncreaseDiamondLog:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['money:MoneyCompanyIncreaseDiamondLog:remove']"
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

    <!-- 添加或修改公司进账(钻石)记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="主播id" prop="anchorId">
          <el-input v-model="form.anchorId" placeholder="请输入主播id" />
        </el-form-item>
        <el-form-item label="新增钻石数" prop="increaseDiamond">
          <el-input v-model="form.increaseDiamond" placeholder="请输入新增钻石数" />
        </el-form-item>
        <el-form-item label="新增时间" prop="increaseTime">
          <el-date-picker clearable
            v-model="form.increaseTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择新增时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入备注" />
        </el-form-item>
        <el-form-item label="操作人ID" prop="operId">
          <el-input v-model="form.operId" placeholder="请输入操作人ID" />
        </el-form-item>
        <el-form-item label="操作人" prop="operPerson">
          <el-input v-model="form.operPerson" placeholder="请输入操作人" />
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
import { listMoneyCompanyIncreaseDiamondLog, getMoneyCompanyIncreaseDiamondLog, delMoneyCompanyIncreaseDiamondLog, addMoneyCompanyIncreaseDiamondLog, updateMoneyCompanyIncreaseDiamondLog } from "@/api/money/MoneyCompanyIncreaseDiamondLog";

export default {
  name: "MoneyCompanyIncreaseDiamondLog",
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
      // 公司进账(钻石)记录表格数据
      MoneyCompanyIncreaseDiamondLogList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        anchorId: null,
        increaseDiamond: null,
        increaseTime: null,
        operId: null,
        operPerson: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        anchorId: [
          { required: true, message: "主播id不能为空", trigger: "blur" }
        ],
        increaseDiamond: [
          { required: true, message: "新增钻石数不能为空", trigger: "blur" }
        ],
        increaseTime: [
          { required: true, message: "新增时间不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询公司进账(钻石)记录列表 */
    getList() {
      this.loading = true;
      listMoneyCompanyIncreaseDiamondLog(this.queryParams).then(response => {
        this.MoneyCompanyIncreaseDiamondLogList = response.rows;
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
        anchorId: null,
        increaseDiamond: null,
        increaseTime: null,
        remark: null,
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
      this.title = "添加公司进账(钻石)记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getMoneyCompanyIncreaseDiamondLog(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改公司进账(钻石)记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMoneyCompanyIncreaseDiamondLog(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMoneyCompanyIncreaseDiamondLog(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除公司进账(钻石)记录编号为"' + ids + '"的数据项？').then(function() {
        return delMoneyCompanyIncreaseDiamondLog(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('money/MoneyCompanyIncreaseDiamondLog/export', {
        ...this.queryParams
      }, `MoneyCompanyIncreaseDiamondLog_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
