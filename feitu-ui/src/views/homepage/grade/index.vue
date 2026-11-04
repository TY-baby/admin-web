<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="等级类型" prop="type">
        <el-select v-model="queryParams.type" placeholder="请选择等级类型" clearable>
          <el-option
            v-for="dict in dict.type.sys_user_grade_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="等级名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入等级名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="等级数" prop="num">
        <el-input
          v-model="queryParams.num"
          placeholder="请输入等级数"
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
          v-hasPermi="['homepage:grade:add']"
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
          v-hasPermi="['homepage:grade:edit']"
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
          v-hasPermi="['homepage:grade:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['homepage:grade:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="gradeList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="id" align="center" prop="id" />
      <el-table-column label="等级类型" align="center" prop="type">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_user_grade_type" :value="scope.row.type"/>
        </template>
      </el-table-column>
      <el-table-column label="等级名称" align="center" prop="name" />
      <el-table-column label="等级数" align="center" prop="num" />
      <el-table-column label="开始经验" align="center" prop="startExperienceValue" />
      <el-table-column label="结束经验" align="center" prop="endExperienceValue" />
      <el-table-column label="等级图标" align="center" prop="images" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.images" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="特权内容" align="center" prop="content" />
      <el-table-column label="特权的描述" align="center" prop="description" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['homepage:grade:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['homepage:grade:remove']"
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

    <!-- 添加或修改用户等级对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="85px">
        <el-form-item label="等级类型" prop="type">
          <el-select v-model="form.type" placeholder="请选择等级类型">
            <el-option
              v-for="dict in dict.type.sys_user_grade_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="等级名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入等级名称" />
        </el-form-item>
        <el-form-item label="等级数" prop="num">
          <el-input type="Number" @input="Gnumber(Number($event))" v-model="form.num" placeholder="请输入等级数" />
        </el-form-item>
        <el-form-item label="开始经验:" prop="startExperienceValue">
<!--          <el-input v-model="form.startExperienceValue" placeholder="请输入开始经验" />-->
          {{this.form.startExperienceValue}}
        </el-form-item>
        <el-form-item label="结束经验:" prop="endExperienceValue">
<!--          <el-input v-model="form.endExperienceValue" placeholder="请输入结束经验" />-->
          {{this.form.endExperienceValue}}
        </el-form-item>
        <el-form-item label="等级图标" prop="images">
          <image-upload v-model="form.images" limit="1"/>
        </el-form-item>
        <el-form-item label="特权内容" prop="content">
          <el-input v-model="form.content" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="特权的描述" prop="description">
          <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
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
import { listGrade, getGrade, delGrade, addGrade, updateGrade } from "@/api/homepage/grade";

export default {
  name: "Grade",
  dicts: ['sys_user_grade_type'],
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
      // 用户等级表格数据
      gradeList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        type: null,
        name: null,
        num: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        type: [
          { required: true, message: "等级类型不能为空", trigger: "change" }
        ],
        name: [
          { required: true, message: "等级名称不能为空", trigger: "blur" }
        ],
        num: [
          { required: true, message: "等级数不能为空", trigger: "blur" }
        ],
        // startExperienceValue: [
        //   { required: true, message: "开始经验不能为空", trigger: "blur" }
        // ],
        // endExperienceValue: [
        //   { required: true, message: "结束经验不能为空", trigger: "blur" }
        // ],
        images: [
          { required: true, message: "等级图标不能为空", trigger: "blur" }
        ],
        content: [
          { required: true, message: "特权内容不能为空", trigger: "blur" }
        ],
        description: [
          { required: true, message: "特权的描述不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询用户等级列表 */
    getList() {
      this.loading = true;
      listGrade(this.queryParams).then(response => {
        this.gradeList = response.rows;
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
        type: null,
        name: null,
        num: null,
        startExperienceValue: null,
        endExperienceValue: null,
        images: null,
        content: null,
        description: null,
        delFlag: null
      };
      this.resetForm("form");
    },
    /**经验计算*/
    Gnumber(num){

      if(num >= 1){
        this.form.startExperienceValue = (num + 1) * (num + 1) * 2000 + 1
        num = num+1
        this.form.endExperienceValue = (num + 1) * (num + 1) * 2000
      }else if(num === 0){
        this.form.startExperienceValue = (num + 1) * (num + 1) * 2000
        num = num+1
        this.form.endExperienceValue = (num + 1) * (num + 1) * 2000
      }else {
        this.form.startExperienceValue = 0
        this.form.endExperienceValue = 0
      }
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
      this.title = "添加用户等级";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getGrade(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改用户等级";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateGrade(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addGrade(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除用户等级编号为"' + ids + '"的数据项？').then(function() {
        return delGrade(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('homepage/grade/export', {
        ...this.queryParams
      }, `grade_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
