<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="发送人id" prop="sendUserId">
        <el-input
          v-model="queryParams.sendUserId"
          placeholder="请输入发送人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发送人账号" prop="sendUserName">
        <el-input
          v-model="queryParams.sendUserName"
          placeholder="请输入发送人账号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发送人昵称" prop="sendUserNickName">
        <el-input
          v-model="queryParams.sendUserNickName"
          placeholder="请输入发送人昵称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="接收人id" prop="receiveUserId">
        <el-input
          v-model="queryParams.receiveUserId"
          placeholder="请输入接收人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="接收人账号" prop="receiveUserName">
        <el-input
          v-model="queryParams.receiveUserName"
          placeholder="请输入接收人账号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="接收人昵称" prop="receiveUserNickName">
        <el-input
          v-model="queryParams.receiveUserNickName"
          placeholder="请输入接收人昵称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发送消息时间" prop="messageTime">
        <el-input
          v-model="queryParams.messageTime"
          placeholder="请输入发送消息时间"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发送消息内容" prop="messageData">
        <el-input
          v-model="queryParams.messageData"
          placeholder="请输入发送消息内容"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="消息发送状态：0:成功，1:失败" prop="messageState">
        <el-input
          v-model="queryParams.messageState"
          placeholder="请输入消息发送状态：0:成功，1:失败"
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
          v-hasPermi="['message:usermessage:add']"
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
          v-hasPermi="['message:usermessage:edit']"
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
          v-hasPermi="['message:usermessage:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['message:usermessage:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="usermessageList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="消息id" align="center" prop="id" />
      <el-table-column label="发送人id" align="center" prop="sendUserId" />
      <el-table-column label="发送人账号" align="center" prop="sendUserName" />
      <el-table-column label="发送人昵称" align="center" prop="sendUserNickName" />
      <el-table-column label="接收人id" align="center" prop="receiveUserId" />
      <el-table-column label="接收人账号" align="center" prop="receiveUserName" />
      <el-table-column label="接收人昵称" align="center" prop="receiveUserNickName" />
      <el-table-column label="发送消息时间" align="center" prop="messageTime" />
      <el-table-column label="发送消息内容" align="center" prop="messageData" />
      <el-table-column label="消息发送状态：0:成功，1:失败" align="center" prop="messageState" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['message:usermessage:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['message:usermessage:remove']"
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

    <!-- 添加或修改用户消息记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="发送人id" prop="sendUserId">
          <el-input v-model="form.sendUserId" placeholder="请输入发送人id" />
        </el-form-item>
        <el-form-item label="发送人账号" prop="sendUserName">
          <el-input v-model="form.sendUserName" placeholder="请输入发送人账号" />
        </el-form-item>
        <el-form-item label="发送人昵称" prop="sendUserNickName">
          <el-input v-model="form.sendUserNickName" placeholder="请输入发送人昵称" />
        </el-form-item>
        <el-form-item label="接收人id" prop="receiveUserId">
          <el-input v-model="form.receiveUserId" placeholder="请输入接收人id" />
        </el-form-item>
        <el-form-item label="接收人账号" prop="receiveUserName">
          <el-input v-model="form.receiveUserName" placeholder="请输入接收人账号" />
        </el-form-item>
        <el-form-item label="接收人昵称" prop="receiveUserNickName">
          <el-input v-model="form.receiveUserNickName" placeholder="请输入接收人昵称" />
        </el-form-item>
        <el-form-item label="发送消息时间" prop="messageTime">
          <el-input v-model="form.messageTime" placeholder="请输入发送消息时间" />
        </el-form-item>
        <el-form-item label="发送消息内容" prop="messageData">
          <el-input v-model="form.messageData" placeholder="请输入发送消息内容" />
        </el-form-item>
        <el-form-item label="消息发送状态：0:成功，1:失败" prop="messageState">
          <el-input v-model="form.messageState" placeholder="请输入消息发送状态：0:成功，1:失败" />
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
import { listUsermessage, getUsermessage, delUsermessage, addUsermessage, updateUsermessage } from "@/api/message/usermessage";

export default {
  name: "Usermessage",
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
      // 用户消息记录表格数据
      usermessageList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        sendUserId: null,
        sendUserName: null,
        sendUserNickName: null,
        receiveUserId: null,
        receiveUserName: null,
        receiveUserNickName: null,
        messageTime: null,
        messageData: null,
        messageState: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        sendUserId: [
          { required: true, message: "发送人id不能为空", trigger: "blur" }
        ],
        sendUserName: [
          { required: true, message: "发送人账号不能为空", trigger: "blur" }
        ],
        sendUserNickName: [
          { required: true, message: "发送人昵称不能为空", trigger: "blur" }
        ],
        receiveUserId: [
          { required: true, message: "接收人id不能为空", trigger: "blur" }
        ],
        receiveUserName: [
          { required: true, message: "接收人账号不能为空", trigger: "blur" }
        ],
        receiveUserNickName: [
          { required: true, message: "接收人昵称不能为空", trigger: "blur" }
        ],
        messageTime: [
          { required: true, message: "发送消息时间不能为空", trigger: "blur" }
        ],
        messageData: [
          { required: true, message: "发送消息内容不能为空", trigger: "blur" }
        ],
        messageState: [
          { required: true, message: "消息发送状态：0:成功，1:失败不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询用户消息记录列表 */
    getList() {
      this.loading = true;
      listUsermessage(this.queryParams).then(response => {
        this.usermessageList = response.rows;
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
        sendUserId: null,
        sendUserName: null,
        sendUserNickName: null,
        receiveUserId: null,
        receiveUserName: null,
        receiveUserNickName: null,
        messageTime: null,
        messageData: null,
        messageState: null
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
      this.title = "添加用户消息记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getUsermessage(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改用户消息记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateUsermessage(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addUsermessage(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除用户消息记录编号为"' + ids + '"的数据项？').then(function() {
        return delUsermessage(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('message/usermessage/export', {
        ...this.queryParams
      }, `usermessage_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
