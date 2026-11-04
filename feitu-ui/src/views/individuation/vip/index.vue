<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="有效期" prop="vipSustain">
        <el-input
          v-model="queryParams.vipSustain"
          placeholder="请输入有效期"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="vip类型" prop="vipType">
        <el-select v-model="queryParams.vipType" placeholder="请选择vip类型" clearable>
          <el-option
            v-for="dict in dict.type.individuation_special_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="vip价格" prop="vipPrice">
        <el-input
          v-model="queryParams.vipPrice"
          placeholder="请输入vip价格"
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
          v-hasPermi="['individuation:vip:add']"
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
          v-hasPermi="['individuation:vip:edit']"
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
          v-hasPermi="['individuation:vip:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['individuation:vip:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="vipList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="vip类型" align="center" prop="vipType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.individuation_special_type" :value="scope.row.vipType"/>
        </template>
      </el-table-column>
      <el-table-column label="有效期(分)" align="center" prop="vipSustain" />
      <el-table-column label="vip价格(元)" align="center" prop="vipPrice" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}' ) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="修改时间" align="center" prop="updateTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['individuation:vip:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['individuation:vip:remove']"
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

    <!-- 添加或修改vip管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">

        <span style="color: red;font-size: 11px; padding-left: 100px ">同一vip类型只会创建一条数据，若当前存在该类型数据，新增会变成修改</span>
        <el-form-item label="vip类型" prop="vipType">
          <el-select v-model="form.vipType" placeholder="请选择vip类型">
            <el-option
              v-for="dict in dict.type.individuation_special_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="有效期(分)" prop="vipSustain">
          <el-input-number v-model="form.vipSustain" controls-position="right"  :min="1"  placeholder="请输入有效期" />
        </el-form-item>
        <el-form-item label="vip价格(元)" prop="vipPrice">
          <el-input-number v-model="form.vipPrice" controls-position="right"  :min="1"  placeholder="请输入vip价格" />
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
import { listVip, getVip, delVip, addVip, updateVip } from "@/api/individuation/vip";

export default {
  name: "Vip",
  dicts: ['individuation_special_type'],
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
      // vip管理表格数据
      vipList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        vipSustain: null,
        vipType: null,
        vipPrice: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        vipSustain:[ { required: true, message: "请输入有效期", trigger: "blur" }],
        vipPrice:[ { required: true, message: "请输入价格", trigger: "blur" }],
        vipType:[ { required: true, message: "请输入类型", trigger: "blur" }],

      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询vip管理列表 */
    getList() {
      this.loading = true;
      listVip(this.queryParams).then(response => {
        this.vipList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      setTimeout(() => {
        this.reset();
      }, 500);

    },
    // 表单重置
    reset() {
      this.form = {
        vipId: null,
        vipSustain: null,
        vipType: null,
        vipPrice: null,
        createTime: null,
        createBy: null,
        updateTime: null,
        updateBy: null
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
      this.ids = selection.map(item => item.vipId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    defaultParameter(){
      this.form.vipPrice =60;
      this.form.vipSustain =30;
      this.form.vipType ='0';
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.defaultParameter()
      this.open = true;
      this.title = "添加vip管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      this.defaultParameter()
      const vipId = row.vipId || this.ids
      getVip(vipId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改vip管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.vipId != null) {
            updateVip(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addVip(this.form).then(response => {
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
      const vipIds = row.vipId || this.ids;
      this.$modal.confirm('是否确认删除vip管理编号为"' + vipIds + '"的数据项？').then(function() {
        return delVip(vipIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('individuation/vip/export', {
        ...this.queryParams
      }, `vip_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
