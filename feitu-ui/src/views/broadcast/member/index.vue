<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="成员" prop="userName">
        <el-input
          v-model="queryParams.userName"
          placeholder="请输入成员名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="公会" prop="guildName">
        <el-input
          v-model="queryParams.guildName"
          placeholder="请输入公会"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="房间标题" prop="roomTitle">
        <el-input
          v-model="queryParams.roomTitle"
          placeholder="请输入房间标题"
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
    <el-table v-loading="loading" :data="memberList">
      <el-table-column label="主播信息" align="center" prop="userName" width="240px" :show-overflow-tooltip='true'>
        <template slot-scope="scope">
          <div class="demo-type">
            <!--            左边头像-->
            <div class="left-img">
              <el-avatar :size="70"
                         :src="scope.row.avatar"></el-avatar>
            </div>
            <!--            右边描述-->
            <div class="right-desc">
              <div class="li-txt">主播ID：{{ scope.row.userId }}</div>
              <div class="li-txt">昵称：{{ scope.row.userName }}</div>
              <div class="li-txt">类型：
                <dict-tag :options="dict.type.broadcast_anchor_type" :value="scope.row.anchorType"/>
              </div>
            </div>
          </div>

        </template>
      </el-table-column>
      <el-table-column label="公会名称" align="center" prop="guildName"/>
      <el-table-column label="房间ID" align="center" prop="roomId">
        <template slot-scope="scope">
          <span v-if="scope.row.roomId==null" style="color: #c0c4cf">尚未创建</span>
          <span v-else>{{scope.row.roomId}}</span>
        </template>
      </el-table-column>
      <el-table-column label="房间标题" align="center" prop="roomTitle">
        <template slot-scope="scope">
          <span v-if="scope.row.roomTitle==null" style="color: #c0c4cf">尚未创建</span>
          <span v-else>{{scope.row.roomTitle}}</span>
        </template>
      </el-table-column>
      <el-table-column label="加入时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdateRole(scope.row)"
            :disabled="scope.row.roomId!=null"
            v-hasPermi="['broadcast:member:edit']"
          >绑定房间
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            :disabled="scope.row.roomId==null"
            v-hasPermi="['broadcast:member:remove']"
          >取消绑定
          </el-button>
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


    <!-- 添加或修改公会成员对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="房间标题" prop="roomId">
          <el-select v-model="form.roomId" placeholder="选择绑定房间">
            <el-option
              v-for="role in roomList"
              :key="role.roomId"
              :label="role.roomTitle"
              :value="role.roomId">
            </el-option>
          </el-select>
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
import {listMember, cancelMember, addMember, updateMember} from "@/api/broadcast/member";
import {listRoom} from "@/api/broadcast/room";

export default {
  name: "Member",
  dicts: ['broadcast_anchor_type', 'broadcast_invite_status'],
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
      // 公会成员表格数据
      memberList: [],
      //角色列表
      roleList: [],
      //获取房间
      roomList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roomId: null,
        guildId: null,
        roomTitle: null,
        userName: null,
        guildName: null,
        roleId: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询公会成员列表 */
    getList() {
      this.loading = true;
      listMember(this.queryParams).then(response => {
        this.memberList = response.rows;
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
        memberId: null,
        userId: null,
        guildId: null,
        roomId: null,
        roleId: null,
        createTime: null,
        roomTitle: null,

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

    /** 绑定房间 */
    handleUpdateRole(row) {
      this.reset()
      const memberId = row.memberId || this.ids[0];
      this.form.guildId = row.guildId
      listRoom(this.form).then(response => {
        console.log("绑定房间")
        this.roomList = response.rows;
      });
      this.open = true;
      this.form.memberId = memberId
      this.form.roomId = row.roomId
      this.form.roleId = row.roleId
      this.title = "绑定房间";
    },

    /** 提交按钮 */
    submitForm() {
      const val = this.roomList.forEach(obj => {
        if (obj.roomId == this.form.roomId) this.form.roomTitle = obj.roomTitle;
      });

      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.memberId != null) {
            updateMember(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMember(this.form).then(response => {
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
      const userName = row.userName;
      const memberId = row.memberId;
      this.$modal.confirm('是否确认取消公会成员"' + userName + '"当前绑定的房间？').then(function () {
        return cancelMember(memberId);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("取消绑定成功");
      }).catch(() => {
      });
    },

  }
};
</script>

