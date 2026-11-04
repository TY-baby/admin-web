<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <!--      <el-form-item label="工会id" prop="guildId">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.guildId"-->
      <!--          placeholder="请输入工会id"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <el-form-item label="用户id" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入用户id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!--      <el-form-item label="状态" prop="status">-->
      <!--        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>-->
      <!--          <el-option-->
      <!--            v-for="dict in dict.type.letter_status"-->
      <!--            :key="dict.value"-->
      <!--            :label="dict.label"-->
      <!--            :value="dict.value"-->
      <!--          />-->
      <!--        </el-select>-->
      <!--      </el-form-item>-->
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>

      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <!--      <el-col :span="1.5">-->
      <!--        <el-button-->
      <!--          type="primary"-->
      <!--          plain-->
      <!--          icon="el-icon-plus"-->
      <!--          size="mini"-->
      <!--          @click="handleAdd"-->
      <!--          v-hasPermi="['exit:exit:add']"-->
      <!--        >新增</el-button>-->
      <!--      </el-col>-->
      <!--      <el-col :span="1.5">-->
      <!--        <el-button-->
      <!--          type="success"-->
      <!--          plain-->
      <!--          icon="el-icon-edit"-->
      <!--          size="mini"-->
      <!--          :disabled="single"-->
      <!--          @click="handleUpdate"-->
      <!--          v-hasPermi="['exit:exit:edit']"-->
      <!--        >修改</el-button>-->
      <!--      </el-col>-->
      <!--      <el-col :span="1.5">-->
      <!--        <el-button-->
      <!--          type="danger"-->
      <!--          plain-->
      <!--          icon="el-icon-delete"-->
      <!--          size="mini"-->
      <!--          :disabled="multiple"-->
      <!--          @click="handleDelete"-->
      <!--          v-hasPermi="['exit:exit:remove']"-->
      <!--        >删除</el-button>-->
      <!--      </el-col>-->
      <!--      <el-col :span="1.5">-->
      <!--        <el-button-->
      <!--          type="warning"-->
      <!--          plain-->
      <!--          icon="el-icon-download"-->
      <!--          size="mini"-->
      <!--          @click="handleExport"-->
      <!--          v-hasPermi="['exit:exit:export']"-->
      <!--        >导出</el-button>-->
      <!--      </el-col>-->
      <el-menu :default-active="activeIndex" class="el-menu-demo" mode="horizontal" @select="handleSelect">
        <el-menu-item index="0">审核</el-menu-item>
        <el-menu-item index="1">历史</el-menu-item>
        <el-menu-item index="2">强制退出用户</el-menu-item>
      </el-menu>

    </el-row>

    <el-table v-loading="loading" :data="exitList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column v-if="!this.admin" label="工会id" align="center" prop="guildId"/>
      <el-table-column v-if="!this.admin" label="工会名称" align="center" prop="guildName"/>
      <el-table-column label="用户id" align="center" prop="userId"/>
      <el-table-column label="用户昵称" align="center" prop="nickName"/>

      <el-table-column v-if="indexFlag" label="退出原因" align="center" prop="userReason"/>

<!--      <el-table-column v-if="indexFlag" label="资料" align="center" prop="remarks" width="100">-->
<!--        <template slot-scope="scope">-->
<!--          <image-preview :src="scope.row.remarks" :width="50" :height="50"/>-->
<!--        </template>-->
<!--      </el-table-column>-->

<!--      <el-table-column v-if="indexFlag" label="备注" align="center" prop="remarks"/>-->

      <el-table-column v-if="this.activeIndex === '1'" label="拒绝原因" align="center" prop="reason"/>

      <el-table-column v-if="indexFlag" label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.letter_status" :value="scope.row.status"/>
        </template>
      </el-table-column>

      <el-table-column v-if="indexFlag" label="申请时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>

      <el-table-column v-if="!indexFlag" label="退出时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>

      <el-table-column v-if="this.admin" label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button v-show="caozuom()"
                     size="mini"
                     type="text"
                     icon="el-icon-edit"
                     @click="handleUpdate(scope.row)"
                     v-hasPermi="['exit:exit:edit']"
          >审核</el-button>

<!--          <el-button v-show="caozuod()"-->
<!--                     size="mini"-->
<!--                     type="text"-->
<!--                     icon="el-icon-delete"-->
<!--                     @click="handleDelete(scope.row,activeIndex)"-->
<!--                     v-hasPermi="['exit:exit:remove']"-->
<!--          >删除</el-button>-->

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

    <!-- 添加或修改退出工会审核对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">

        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio
              v-for="dict in dict.type.letter_status"
              :key="dict.value"
              :label="dict.value"
            >{{ dict.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>

        <el-form-item v-if="form.status === '2'" label="拒绝原因" prop="reason">
          <el-input v-model="form.reason" type="textarea" placeholder="请输入内容"/>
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
import Cookies from "js-cookie";
import {listExit, getExit, delExit, addExit, updateExit} from "@/api/exit/exit";

export default {
  name: "Exit",
  dicts: ['letter_status'],
  data() {
    return {
      // 是否是超级管理员
      admin: false,
      //导航栏状态位
      activeIndex: '0',
      //显示
      indexFlag: true,
      //操作标志位
      caozuo: true,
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
      // 退出工会审核表格数据
      exitList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        guildId: null,
        userId: null,
        nickName: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    if (Cookies.get("guildId")) {
      this.admin = true;
    }
    this.getList();
  },
  methods: {
    //操作审核
    caozuom() {
      return this.caozuo;
    },
    //操作删除
    caozuod() {
      return !this.caozuo;
    },
    handleSelect(key, keyPath) {
      this.indexFlag = key !== "2"

      this.activeIndex = key
      // console.log(key);
      if (key === '1' || key === '2') {
        this.caozuo = false;
      } else if (key === '0' ) {
        this.caozuo = true;
      }

      this.queryParams.status = key;
      this.getList();
    },
    /** 查询退出工会审核列表 */
    getList() {
      this.loading = true;
      listExit(this.queryParams).then(response => {
        this.exitList = response.rows;
        console.log(this.exitList)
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
        guildId: null,
        userId: null,
        userReason: null,
        remarks: null,
        status: null,
        nickName: null,
        createTime: null,
        reason: null,
        delFlag: null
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
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加退出工会审核";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getExit(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改退出工会审核";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateExit(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addExit(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row,status) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除退出工会审核编号为"' + ids + '"的数据项？').then(function () {
        return delExit(ids,status);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
  }
};
</script>
