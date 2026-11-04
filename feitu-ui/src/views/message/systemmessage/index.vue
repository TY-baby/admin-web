<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="消息主题" prop="messageTheme">
        <el-input
          v-model="queryParams.messageTheme"
          placeholder="请输入消息主题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="消息内容" prop="messageData">
        <el-input
          v-model="queryParams.messageData"
          placeholder="请输入消息内容"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="消息发送时间" prop="messageTime">
        <el-input
          v-model="queryParams.messageTime"
          placeholder="请输入消息发送时间"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="消息的重要级别：0:低级，1:中级，2:重要" prop="importanceLevel">
        <el-input
          v-model="queryParams.importanceLevel"
          placeholder="请输入消息的重要级别：0:低级，1:中级，2:重要"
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
          v-hasPermi="['message:systemmessage:add']"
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
          v-hasPermi="['message:systemmessage:edit']"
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
          v-hasPermi="['message:systemmessage:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['message:systemmessage:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="systemmessageList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="消息id" align="center" prop="id" />
      <el-table-column label="消息主题" align="center" prop="messageTheme" />
      <el-table-column label="消息内容" align="center" prop="messageData" />
      <el-table-column label="消息发送时间" align="center" prop="messageTime" />
      <el-table-column label="消息类型：0:公告，1:警告，2:系统消息" align="center" prop="type" />
      <el-table-column label="消息的重要级别：0:低级，1:中级，2:重要" align="center" prop="importanceLevel" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['message:systemmessage:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['message:systemmessage:remove']"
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

    <!-- 添加或修改系统消息保存对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="消息主题" prop="messageTheme">
          <el-input v-model="form.messageTheme" placeholder="请输入消息主题" />
        </el-form-item>
        <el-form-item label="消息内容" prop="messageData">
          <el-input v-model="form.messageData" placeholder="请输入消息内容" />
        </el-form-item>
        <el-form-item label="消息发送时间" prop="messageTime">
          <el-input v-model="form.messageTime" placeholder="请输入消息发送时间" />
        </el-form-item>
        <el-form-item label="消息的重要级别：0:低级，1:中级，2:重要" prop="importanceLevel">
          <el-input v-model="form.importanceLevel" placeholder="请输入消息的重要级别：0:低级，1:中级，2:重要" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入备注" />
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
import { listSystemmessage, getSystemmessage, delSystemmessage, addSystemmessage, updateSystemmessage } from "@/api/message/systemmessage";

export default {
  name: "Systemmessage",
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
      // 系统消息保存表格数据
      systemmessageList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        messageTheme: null,
        messageData: null,
        messageTime: null,
        type: null,
        importanceLevel: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        messageTheme: [
          { required: true, message: "消息主题不能为空", trigger: "blur" }
        ],
        messageData: [
          { required: true, message: "消息内容不能为空", trigger: "blur" }
        ],
        messageTime: [
          { required: true, message: "消息发送时间不能为空", trigger: "blur" }
        ],
        type: [
          { required: true, message: "消息类型：0:公告，1:警告，2:系统消息不能为空", trigger: "change" }
        ],
        importanceLevel: [
          { required: true, message: "消息的重要级别：0:低级，1:中级，2:重要不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询系统消息保存列表 */
    getList() {
      this.loading = true;
      listSystemmessage(this.queryParams).then(response => {
        this.systemmessageList = response.rows;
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
        messageTheme: null,
        messageData: null,
        messageTime: null,
        type: null,
        importanceLevel: null,
        remark: null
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
      this.title = "添加系统消息保存";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getSystemmessage(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改系统消息保存";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateSystemmessage(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSystemmessage(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除系统消息保存编号为"' + ids + '"的数据项？').then(function() {
        return delSystemmessage(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('message/systemmessage/export', {
        ...this.queryParams
      }, `systemmessage_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
