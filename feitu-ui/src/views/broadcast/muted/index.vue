<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="用户名称" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入用户名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="房间名称" prop="roomId">
        <el-input
          v-model="queryParams.roomId"
          placeholder="请输入房间名称"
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

      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="mutedList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="用户信息" align="center" prop="userName" width="240px"  :show-overflow-tooltip='true' >
        <template slot-scope="scope">
          <div class="demo-type">
            <!--            左边头像-->
            <div class="left-img">
              <el-avatar :size="70"
                         :src="scope.row.avatar"
              ></el-avatar>
            </div>
            <!--            右边描述-->
            <div class="right-desc">
              <div class="li-txt" >飞兔ID：{{scope.row.userId}}</div>
              <div class="li-txt">昵称：{{scope.row.userName}}</div>
              <div class="li-txt">性别：{{scope.row.sex=='0'?'男':'女'}}</div>
            </div>
          </div>

        </template>
      </el-table-column>
      <el-table-column label="房间名称" align="center" prop="roomId" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="禁言状态" align="center" prop="mutedStatus" >
        <template  slot-scope="scope">
          <span v-if="scope.row.mutedStatus ==  '0' "><el-tag type="success" effect="dark">解禁</el-tag></span>
          <span v-if="scope.row.mutedStatus == '1' "><el-tag type="danger" effect="dark">禁言</el-tag></span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" v-if="false">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['broadcast:muted:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['broadcast:muted:remove']"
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

    <!-- 添加或修改禁言记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listMuted, getMuted, delMuted, addMuted, updateMuted } from "@/api/broadcast/muted";

export default {
  name: "Muted",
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
      // 禁言记录表格数据
      mutedList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        roomId: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询禁言记录列表 */
    getList() {
      this.loading = true;
      listMuted(this.queryParams).then(response => {
        this.mutedList = response.rows;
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
        mutedId: null,
        userId: null,
        roomId: null,
        debutLogId: null,
        createTime: null,
        duration: null,
        mutedStatus: null,
        createBy: null,
        updateBy: null,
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
      this.ids = selection.map(item => item.mutedId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加禁言记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const mutedId = row.mutedId || this.ids
      getMuted(mutedId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改禁言记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.mutedId != null) {
            updateMuted(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMuted(this.form).then(response => {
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
      const mutedIds = row.mutedId || this.ids;
      this.$modal.confirm('是否确认删除禁言记录编号为"' + mutedIds + '"的数据项？').then(function() {
        return delMuted(mutedIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('broadcast/muted/export', {
        ...this.queryParams
      }, `muted_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>

