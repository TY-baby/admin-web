<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="家族id" prop="familyId">
        <el-input
          v-model="queryParams.familyId"
          placeholder="请输入家族id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="家族金豆" prop="familyBean">
        <el-input
          v-model="queryParams.familyBean"
          placeholder="请输入家族金豆数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="抽成比例" prop="percentageCut">
        <el-input
          v-model="queryParams.percentageCut"
          placeholder="请输入抽成比例"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="累计金豆" prop="cumulativeBeanNum">
        <el-input
          v-model="queryParams.cumulativeBeanNum"
          placeholder="请输入累计金豆数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="累计金额" prop="cumulativeMoney">
        <el-input
          v-model="queryParams.cumulativeMoney"
          placeholder="请输入累计金额"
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
      <el-form-item label="操作人id" prop="operId">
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
          v-hasPermi="['money:MoneyFamilyBean:add']"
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
          v-hasPermi="['money:MoneyFamilyBean:edit']"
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
          v-hasPermi="['money:MoneyFamilyBean:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['money:MoneyFamilyBean:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="MoneyFamilyBeanList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="id" align="center" prop="id" /> -->
      <el-table-column label="家族id" align="center" prop="familyId" />
      <el-table-column label="家族金豆" align="center" prop="familyBean" />
      <!-- <el-table-column label="抽成比例" align="center" prop="percentageCut" /> -->
      <el-table-column label="累计金豆" align="center" prop="cumulativeBeanNum" />
      <el-table-column label="累计金额" align="center" prop="cumulativeMoney" />
      <!-- <el-table-column label="增加时间" align="center" prop="addTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.addTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="删除时间" align="center" prop="deleteTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deleteTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column> -->
      <el-table-column label="操作人id" align="center" prop="operId" />
      <el-table-column label="操作人" align="center" prop="operPerson" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['money:MoneyFamilyBean:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['money:MoneyFamilyBean:remove']"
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

    <!-- 添加或修改家族账号金豆对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="家族id" prop="familyId">
          <el-input v-model="form.familyId" placeholder="请输入家族id" />
        </el-form-item>
        <el-form-item label="家族金豆数" prop="familyBean">
          <el-input v-model="form.familyBean" placeholder="请输入家族金豆数" />
        </el-form-item>
        <el-form-item label="抽成比例" prop="percentageCut">
          <el-input v-model="form.percentageCut" placeholder="请输入抽成比例" />
        </el-form-item>
        <el-form-item label="累计金豆数" prop="cumulativeBeanNum">
          <el-input v-model="form.cumulativeBeanNum" placeholder="请输入累计金豆数" />
        </el-form-item>
        <el-form-item label="累计金额" prop="cumulativeMoney">
          <el-input v-model="form.cumulativeMoney" placeholder="请输入累计金额" />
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
        <el-form-item label="操作人id" prop="operId">
          <el-input v-model="form.operId" placeholder="请输入操作人id" />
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
import { listMoneyFamilyBean, getMoneyFamilyBean, delMoneyFamilyBean, addMoneyFamilyBean, updateMoneyFamilyBean } from "@/api/money/MoneyFamilyBean";

export default {
  name: "MoneyFamilyBean",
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
      // 家族账号金豆表格数据
      MoneyFamilyBeanList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        familyId: null,
        familyBean: null,
        percentageCut: null,
        cumulativeBeanNum: null,
        cumulativeMoney: null,
        addTime: null,
        deleteTime: null,
        operId: null,
        operPerson: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        familyId: [
          { required: true, message: "家族id不能为空", trigger: "blur" }
        ],
        familyBean: [
          { required: true, message: "家族金豆数不能为空", trigger: "blur" }
        ],
        percentageCut: [
          { required: true, message: "抽成比例不能为空", trigger: "blur" }
        ],
        cumulativeBeanNum: [
          { required: true, message: "累计金豆数不能为空", trigger: "blur" }
        ],
        cumulativeMoney: [
          { required: true, message: "累计金额不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询家族账号金豆列表 */
    getList() {
      this.loading = true;
      listMoneyFamilyBean(this.queryParams).then(response => {
        this.MoneyFamilyBeanList = response.rows;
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
        familyId: null,
        familyBean: null,
        percentageCut: null,
        cumulativeBeanNum: null,
        cumulativeMoney: null,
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
      this.title = "添加家族账号金豆";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getMoneyFamilyBean(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改家族账号金豆";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMoneyFamilyBean(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMoneyFamilyBean(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除家族账号金豆编号为"' + ids + '"的数据项？').then(function() {
        return delMoneyFamilyBean(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('money/MoneyFamilyBean/export', {
        ...this.queryParams
      }, `MoneyFamilyBean_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
