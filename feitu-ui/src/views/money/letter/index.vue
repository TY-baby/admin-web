<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="结算函id" prop="id">
        <el-input
          v-model="queryParams.id"
          placeholder="请输入结算函id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="公会id" prop="familyId">
        <el-input
          v-model="queryParams.familyId"
          placeholder="请输入公会id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="公会名" prop="familyName">
        <el-input
          v-model="queryParams.familyName"
          placeholder="请输入公会名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="公会公司" prop="familyCompany">
        <el-input
          v-model="queryParams.familyCompany"
          placeholder="请输入公会公司"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="结算月份" prop="date">
  <el-date-picker clearable
    v-model="queryParams.date"
    type="month"
    value-format="yyyy-MM"
    placeholder="请选择结算月份">
  </el-date-picker>
</el-form-item>
      <el-form-item label="结算收益" prop="totalAmount">
        <el-input
          v-model="queryParams.totalAmount"
          placeholder="请输入结算收益"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.letter_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="操作人id" prop="operId">
        <el-input
          v-model="queryParams.operId"
          placeholder="请输入操作人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="操作人" prop="operName">
        <el-input
          v-model="queryParams.operName"
          placeholder="请输入操作人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="操作时间" prop="creationDate">
        <el-date-picker clearable
          v-model="queryParams.creationDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择操作时间">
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
          icon="el-icon-success"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['money:letter:remove']"
        >一键审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['money:letter:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="letterList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="id" align="center" prop="id" />
      <el-table-column label="公会id" align="center" prop="familyId" />
      <el-table-column label="公会名" align="center" prop="familyName" />
      <el-table-column label="公会公司" align="center" prop="familyCompany" />
      <el-table-column label="起始时间" align="center" prop="periodStartDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.periodStartDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="截至时间" align="center" prop="periodEndDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.periodEndDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="结算收益" align="center" prop="totalAmount" />
      <el-table-column label="审核状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.letter_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="结算函" align="center" prop="settlementLetterPath" >
        <template slot-scope="scope">
          <file-show v-model="scope.row.settlementLetterPath" :limit="1"/>
        </template>
        </el-table-column>      
      
      <el-table-column label="打款状态" align="center" prop="notes" >
        <template slot-scope="scope">
          <dict-tag :options="dict.type.payment_status" :value="scope.row.notes"/>
        </template>
      </el-table-column>
      <el-table-column label="操作人" align="center" prop="operName" />
      <el-table-column label="操作时间" align="center" prop="creationDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.creationDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
          v-if="scope.row.status==1"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['money:letter:edit']"
          >更新打款</el-button>
          <el-button
          v-if="scope.row.status==0"
            size="mini"
            type="text"
            icon="el-icon-success"
            @click="handleDelete(scope.row)"
            v-hasPermi="['money:letter:remove']"
          >审核通过</el-button>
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

    <!-- 添加或修改结算函对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="结算函" prop="settlementLetterPath">
          <file-PDF v-model="form.settlementLetterPath" :limit="1"/>
        </el-form-item>
        <el-form-item label="打款状态" prop="notes">
      <el-radio-group v-model="form.notes">
        <el-radio :label="0">待打款</el-radio>
        <el-radio :label="1">已打款</el-radio>
      </el-radio-group>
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
import { listLetter, getLetter, delLetter, addLetter, updateLetter } from "@/api/money/letter";

export default {
  name: "Letter",
  dicts: ['letter_status','payment_status'],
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
      // 结算函表格数据
      letterList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        id: null,
        familyId: null,
        familyName: null,
        familyCompany: null,
        periodStartDate: null,
        totalAmount: null,
        settlementLetterPath: null,
        status: null,
        operId: null,
        operName: null,
        creationDate: null,
        notes: null,
        date: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        familyId: [
          { required: true, message: "公会id不能为空", trigger: "blur" }
        ],
        familyName: [
          { required: true, message: "公会名不能为空", trigger: "blur" }
        ],
        familyCompany: [
          { required: true, message: "公会公司不能为空", trigger: "blur" }
        ],
        periodStartDate: [
          { required: true, message: "起始时间不能为空", trigger: "blur" }
        ],
        periodEndDate: [
          { required: true, message: "截至时间不能为空", trigger: "blur" }
        ],
        totalAmount: [
          { required: true, message: "结算收益不能为空", trigger: "blur" }
        ],
        status: [
          { required: true, message: "状态不能为空", trigger: "change" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询结算函列表 */
    getList() {
      this.loading = true;
      listLetter(this.queryParams).then(response => {
        this.letterList = response.rows;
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
        familyName: null,
        familyCompany: null,
        periodStartDate: null,
        periodEndDate: null,
        totalAmount: null,
        settlementLetterPath: null,
        status: null,
        operId: null,
        operName: null,
        creationDate: null,
        notes: null,
        date:null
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
      this.title = "添加结算函";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getLetter(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改结算函";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateLetter(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addLetter(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 审核按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认通过编号为"' + ids + '"的结算函？').then(function() {
        return delLetter(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("审核成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('money/letter/export', {
        ...this.queryParams
      }, `letter_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
