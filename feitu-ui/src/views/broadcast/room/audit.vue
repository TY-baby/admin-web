<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="房间名称" prop="roomTitle">
        <el-input
          v-model="queryParams.roomTitle"
          placeholder="房间名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="房间号" prop="roomId">
        <el-input
          v-model="queryParams.roomId"
          placeholder="请输入房间号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item  label="标签"  prop="labelId">
        <el-select v-model="queryParams.labelId" clearable placeholder="请选择">
          <el-option
            v-for="item in labelList"
            :key="item.labelId"
            :label="item.labelName"
            :value="item.labelId">
          </el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="创建日期" label-width="160">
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
          v-if="false"
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['broadcast:room:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-if="false"
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['broadcast:room:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-if="false"
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['broadcast:room:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          v-if="false"
          @click="handleExport"
          v-hasPermi="['broadcast:room:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="roomList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="公会/用户ID" align="center" prop="userId" fit="true" width="100">
        <template slot-scope="scope">
          <span v-if="scope.row.roomType === '0' "> {{ scope.row.guildId }}</span>
          <span v-if="scope.row.roomType === '1' ">{{ scope.row.userId }}</span>
        </template>
      </el-table-column>

      <el-table-column label="公会/用户昵称" align="center" prop="userName" width="110">
        <template slot-scope="scope">
          <span v-if="scope.row.roomType === '1' "> {{ scope.row.guildName }}</span>
          <span v-if="scope.row.roomType === '0' ">{{ scope.row.userName }}</span>
        </template>
      </el-table-column>

      <el-table-column label="房间ID" align="center" prop="roomId"/>
      <el-table-column label="房间名称" align="center" prop="roomTitle"/>

      <el-table-column label="房间靓号" align="center" prop="specialValue">
        <template slot-scope="scope">
          <span> {{ scope.row.specialValue || '暂无' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="房间标签" align="center" prop="labelName"/>
      <el-table-column label="房间类型" align="center" prop="roomType">
        <template slot-scope="scope">
          <span v-if="scope.row.roomType === '0' ">  <el-tag type="warning" effect="dark">个人厅</el-tag></span>
          <span v-if="scope.row.roomType === '1' "><el-tag type="danger" effect="dark">直播厅</el-tag></span>
        </template>
      </el-table-column>
      <el-table-column label="房间封面" align="center" prop="roomCover">
        <template slot-scope="scope">
          <image-preview :src="scope.row.roomCover" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="房间背景" align="center" prop="roomBackground">
        <template slot-scope="scope">
          <image-preview :src="scope.row.roomBackground" :width="50" :height="50"/>
        </template>
      </el-table-column>

      <el-table-column label="公告" prop="roomNotice" :show-overflow-tooltip='true'/>
      <el-table-column label="审核状态" align="center" prop="roomInspect">
        <template slot-scope="scope">
          <el-button v-if="scope.row.roomInspect==0"
                     type="warning" plain size="mini"
                     @click="examine(scope.row)"
                     :disabled="!checkPermi(['broadcast:room:roomExamine'])">审核
          </el-button>
          <el-button v-else-if="scope.row.roomInspect==1" type="primary" plain disabled size="mini">通过</el-button>
          <el-button v-else-if="scope.row.roomInspect==2" type="danger" plain disabled size="mini">驳回</el-button>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="roomNotes" :show-overflow-tooltip='true'/>
      <el-table-column label="房间密码" align="center" prop="roomPassword" v-if="false"/>
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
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
            @click="examine(scope.row)"
            v-hasPermi="['broadcast:room:roomExamine']"
          >审核
          </el-button>
          <el-button
            v-if="false"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['broadcast:room:edit']"
          >修改
          </el-button>
          <el-button
            v-if="false"
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['broadcast:room:remove']"
          >删除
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

    <!-- 添加或修改房间（直播间）对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <div v-if="displaystatus==1">
          <el-form-item label="房间标题" prop="roomTitle">
            <el-input v-model="form.roomTitle" placeholder="请输入房间标题"/>
          </el-form-item>
          <el-form-item label="房间密码" prop="roomPassword">
            <el-input v-model="form.roomPassword" placeholder="请输入房间密码"/>
          </el-form-item>
          <el-form-item label="房间封面" prop="roomCover">
            <image-upload v-model="form.roomCover"/>
          </el-form-item>
          <el-form-item label="房间背景" prop="roomBackground">
            <image-upload v-model="form.roomBackground"/>
          </el-form-item>
          <el-form-item label="公告" prop="roomNotice">
            <el-input v-model="form.roomNotice" type="textarea" placeholder="请输入内容"/>
          </el-form-item>
          <el-form-item label="靓号id" prop="roomModelsId">
            <el-input v-model="form.roomModelsId" placeholder="请输入靓号id"/>
          </el-form-item>
          <el-form-item label="公会id" prop="guildId">
            <el-input v-model="form.guildId" placeholder="请输入公会id"/>
          </el-form-item>
        </div>
        <div v-if="displaystatus==2">
          <el-form-item prop="guildId"></el-form-item>
          <el-form-item label="备注：" prop="roomNotes">
            <el-input v-model="form.roomNotes" placeholder="请输入备注内容"/>
          </el-form-item>
          <el-form-item label="" prop="roomInspect">
            <el-radio v-model="form.roomInspect" :label="1">通过</el-radio>
            <el-radio v-model="form.roomInspect" :label="2">驳回</el-radio>
          </el-form-item>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listRoomAudit, getRoom, delRoom, addRoom, updateRoom,roomExamine} from "@/api/broadcast/room";
import {listLabel} from '@/api/broadcast/label';
import { checkPermi, checkRole } from "@/utils/permission"; // 权限判断函数
export default {
  name: "Room",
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
      // 房间（直播间）表格数据
      roomList: [],
      labelList:[],
      displaystatus: 0,
      // 弹出层标题
      title: "",
      dateRange: [],
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roomTitle: null,
        roomPassword: null,
        roomCover: null,
        roomBackground: null,
        roomNotice: null,
        roomModelsId: null,
        guildId: null,
        roomType: null,
        labelId: null,
        roomId: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
    this.LabelAllList();
  },
  methods: {
    checkPermi,
    //获取标签列表
    LabelAllList() {
      listLabel().then(response => {
        this.labelList = response.rows;
      });
    },
    /** 查询房间（直播间）列表 */
    getList() {
      this.loading = true;
      listRoomAudit(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.roomList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /**审核**/
    examine(row) {
      this.reset();
      this.form.roomId = row.roomId || this.ids
      this.form.roomInspect = 1
      this.open = true;
      this.displaystatus = 2
      this.form.roomType = row.roomType;
      this.title = "审核";
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        roomId: null,
        roomTitle: null,
        userId: null,
        userName: null,
        specialValue: null,
        labelName: null,
        roomSort: null,
        roomActive: null,
        roomInspect: null,
        roomPassword: null,
        roomCover: null,
        roomBackground: null,
        roomNotice: null,
        roomModelsId: null,
        guildId: null,
        roomType: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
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
      this.dateRange=[];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.roomId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.displaystatus = 1
      this.open = true;
      this.title = "添加房间（直播间）";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      this.displaystatus = 1
      const roomId = row.roomId || this.ids
      getRoom(roomId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改房间（直播间）";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.roomId != null && this.displaystatus == 1) {
            updateRoom(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else if(this.displaystatus == 2){
            roomExamine(this.form).then(response => {
              this.$modal.msgSuccess("成功");
              this.open = false;
              this.getList();
            });
          }else {
            addRoom(this.form).then(response => {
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
      const roomIds = row.roomId || this.ids;
      this.$modal.confirm('是否确认删除房间（直播间）编号为"' + roomIds + '"的数据项？').then(function () {
        return delRoom(roomIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('broadcast/room/export', {
        ...this.queryParams
      }, `room_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
