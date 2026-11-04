<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="主播ID" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入主播ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="入会状态" prop="inviteStatus">
        <el-select v-model="queryParams.inviteStatus" placeholder="请选择入会状态" clearable>
          <el-option
            v-for="dict in dict.type.broadcast_invite_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="公会名称" prop="guildName">
        <el-input
          v-model="queryParams.guildName"
          placeholder="请输公会名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="操作人" prop="createBy" v-if="false">
        <el-input
          v-model="queryParams.createBy"
          placeholder="请输入操作人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="邀约时间" label-width="160">
        <div class="block">
          <el-date-picker
            v-model="dateRange"
            type="datetimerange"
            :picker-options="pickerOptions"
            value-format="yyyy-MM-dd HH:mm:ss"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            align="right"
          />
        </div>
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
          v-hasPermi="['broadcast:invite:add']"
        >邀约主播
        </el-button>
      </el-col>
      <!--      <el-col :span="1.5">-->
      <!--        <el-button-->
      <!--          type="success"-->
      <!--          plain-->
      <!--          icon="el-icon-edit"-->
      <!--          size="mini"-->
      <!--          :disabled="single"-->
      <!--          @click="handleUpdate"-->
      <!--          v-hasPermi="['broadcast:invite:edit']"-->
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
      <!--          v-hasPermi="['broadcast:invite:remove']"-->
      <!--        >删除</el-button>-->
      <!--      </el-col>-->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['broadcast:invite:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="inviteList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="主播信息" align="center" prop="userName" width="240px"   :show-overflow-tooltip='true'>
        <template slot-scope="scope">
          <div class="demo-type">
            <!--            左边头像-->
            <div class="left-img">
              <el-avatar :size="70"
                         :src="scope.row.avatar"></el-avatar>
            </div>
            <!--            右边描述-->
            <div class="right-desc">
              <div class="li-txt" >主播ID：{{scope.row.userId}}</div>
              <div class="li-txt">昵称：{{scope.row.userName}}</div>
              <div class="li-txt">类型： <dict-tag :options="dict.type.broadcast_anchor_type" :value="scope.row.anchorType"/></div>
            </div>
          </div>

        </template>
      </el-table-column>

      <el-table-column label="公会名称" align="center" prop="guildName"/>
      <el-table-column label="入会状态" align="center" prop="inviteStatus" width="180" min-width="80">
        <template slot-scope="scope">
          <el-button v-if="scope.row.inviteStatus==0" type="warning" plain disabled>确认中</el-button>
          <el-button v-else-if="scope.row.inviteStatus==1" type="primary" plain disabled>已确认</el-button>
          <el-button v-else-if="scope.row.inviteStatus==2" type="danger" plain disabled>邀约失败</el-button>
          <el-button v-else-if="scope.row.inviteStatus==3"
                     type="warning"
                     plain
                     @click="handleApply(scope.row)"
                     :disabled="!checkPermi(['broadcast:invite:inviteExamine'])"
          >审核</el-button>
          <el-button v-else-if="scope.row.inviteStatus==4" type="primary" plain disabled>通过申请</el-button>
          <el-button v-else-if="scope.row.inviteStatus==5" type="danger" plain disabled>拒绝申请</el-button>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="原因" align="center" prop="inviteNotes"/>
      <el-table-column label="私信状态" align="center" prop="chatStatus">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.chatStatus==0" type="primary" plain>正常</el-tag>
          <el-tag v-else-if="scope.row.chatStatus==1" type="danger" plain>异常</el-tag>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <!--      <el-table-column label="合约时间" align="center" prop="inviteNotes" />-->
      <el-table-column label="是否独家" align="center" prop="inviteExclusive" v-if="false"/>
      <el-table-column label="操作人" align="center" prop="createName" v-if="false"/>
      <el-table-column label="邀约时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="确认日期" align="center" prop="ackTime" width="180">
        <template slot-scope="scope">
          <span v-if="scope.row.ackTime==null">-</span>
          <span v-else>{{ parseTime(scope.row.ackTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作时间" align="center" prop="updateTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <!--      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">-->
      <!--        <template slot-scope="scope">-->
      <!--          <el-button-->
      <!--            size="mini"-->
      <!--            type="text"-->
      <!--            icon="el-icon-edit"-->
      <!--            @click="handleUpdate(scope.row)"-->
      <!--            v-hasPermi="['broadcast:invite:edit']"-->
      <!--          >修改</el-button>-->
      <!--          <el-button-->
      <!--            size="mini"-->
      <!--            type="text"-->
      <!--            icon="el-icon-delete"-->
      <!--            @click="handleDelete(scope.row)"-->
      <!--            v-hasPermi="['broadcast:invite:remove']"-->
      <!--          >删除</el-button>-->
      <!--        </template>-->
      <!--      </el-table-column>-->
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改主播邀约记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <div v-if="displaystatus==1">
          <el-form-item label="主播ID" prop="userId">
            <el-input v-model="form.userId" placeholder="请输入主播ID"/>
          </el-form-item>
          <el-form-item label="主播姓名" prop="userName">
            <el-input v-model="form.userName" placeholder="填写主播真实姓名"/>
          </el-form-item>
          <el-form-item label="主播类型" prop="anchorType">
            <el-select v-model="form.anchorType" placeholder="请选择主播类型">
              <el-option
                v-for="dict in dict.type.broadcast_anchor_type"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              ></el-option>
            </el-select>
          </el-form-item>

          <el-form-item label="是否独家" prop="inviteExclusive">
            <el-radio-group v-model="form.inviteExclusive" disabled>
              <el-radio :label="0">非独家</el-radio>
              <el-radio :label="1">独家</el-radio>
            </el-radio-group>
          </el-form-item>
        </div>

        <div v-if="displaystatus==2">
          <el-form-item prop="guildId"></el-form-item>
          <el-form-item label="拒绝原因：" prop="inviteNotes" label-width="100px">
            <el-input v-model="form.inviteNotes" placeholder="请输入备注内容"/>
          </el-form-item>
          <el-form-item label="" prop="inviteStatus" >
            <el-radio v-model="form.inviteStatus" :label="4">通过申请</el-radio>
            <el-radio v-model="form.inviteStatus" :label="5">拒绝申请</el-radio>
          </el-form-item>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary"
                   @click="submitForm">确 定
        </el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listInvite, getInvite, delInvite, addInvite, examine,updateInvite} from "@/api/broadcast/invite";
import { checkPermi, checkRole } from "@/utils/permission"; // 权限判断函数

export default {
  name: "Invite",
  dicts: ['broadcast_anchor_type', 'broadcast_invite_status'],
  data() {
    return {
      // 遮罩层
      loading: true,
      displaystatus: 0,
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
      // 主播邀约记录表格数据
      inviteList: [],
      dateRange: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 处理时间,不允许超过当前时间段
      pickerOptions: {
        disabledDate(time) {
          return time.getTime() > Date.now();
        }
      },
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        userName: null,
        inviteStatus: null,
        createName: null,
        inviteExclusive: null,
        createTime: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        userId: [
          {required: true, message: "请输入主播ID", trigger: "blur"}
        ],
        userName: [
          {required: true, message: "请输入主播真实姓名", trigger: "blur"}
        ],
        anchorType: [
          {required: true, message: "请选择主播类型", trigger: "blur"}
        ],
        inviteExclusive: [
          {required: true, message: "请选择是否独家", trigger: "blur"}
        ],
        inviteStatus:  [
          {required: true, message: "请选择审核结果", trigger: "blur"}
        ]

      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    checkPermi,
    /** 查询主播邀约记录列表 */
    getList() {
      this.loading = true;
      listInvite(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.inviteList = response.rows;
        console.log(this.inviteList )
        this.total = response.total;
        console.log(this.total )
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
        inviteId: null,
        userId: null,
        guildId: null,
        guildName: null,
        inviteStatus: null,
        inviteNotes: null,
        ackTime: null,
        inviteExclusive: null,
        createBy: null,
        createTime: null,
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
      this.dateRange = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.inviteId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();

      this.displaystatus = 1
      this.form.inviteExclusive = 0;
      this.open = true;
      this.title = "邀约主播";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();

      this.displaystatus = 1
      const inviteId = row.inviteId || this.ids
      getInvite(inviteId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改主播邀约记录";
      });
    },
    /** 申请按钮操作 */
    handleApply(row) {
      this.reset();
      this.displaystatus = 2
      this.form.userId=row.userId;
      this.form.guildId=row.guildId;
      this.form.inviteId=row.inviteId;
      this.open = true;
      this.title = "主播申请审核";
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.inviteId != null && this.displaystatus == 1) {
            updateInvite(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else if (this.displaystatus == 2) {
            //审核
            examine(this.form).then(response => {
              this.$modal.msgSuccess("审核成功");
              this.open = false;
              this.getList();
            });

          } else {
            addInvite(this.form).then(response => {
              this.$modal.msgSuccess("操作成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const inviteIds = row.inviteId || this.ids;
      this.$modal.confirm('是否确认删除主播邀约记录编号为"' + inviteIds + '"的数据项？').then(function () {
        return delInvite(inviteIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('broadcast/invite/export', {
        ...this.queryParams
      }, `invite_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>

