<template xmlns="http://www.w3.org/1999/html">
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="用户昵称" prop="userName">
        <el-input
          v-model="queryParams.userName"
          placeholder="请输入昵称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用户ID" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入角色ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>


      <el-form-item label="状态" prop="roomStatus">
        <el-select v-model="queryParams.roomStatus" clearable placeholder="请选择">
          <el-option
            v-for="item in roomStatusOptions"
            :key="item.roomStatus"
            :label="item.label"
            :value="item.roomStatus">
          </el-option>
        </el-select>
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
      <el-table-column label="用户ID" align="center" prop="userId"/>
      <el-table-column label="用户昵称" align="center" prop="userName"/>
      <el-table-column label="房间ID" align="center" prop="roomId"/>
      <el-table-column label="房间名称" align="center" prop="roomTitle"/>
      <el-table-column label="房间靓号" align="center" prop="specialValue">
        <template slot-scope="scope">
          <span style="color: #c0c4cc" v-if="scope.row.specialValue==null">无</span>
          <span v-else>{{scope.row.specialValue}}</span>
        </template>
      </el-table-column>
      <el-table-column label="房间标签" align="center" prop="labelName" />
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
      <el-table-column label="公告" prop="roomNotice" :show-overflow-tooltip='true'>
        <template slot-scope="scope">
          <span style="color: #c0c4cc" v-if="scope.row.roomNotice==''">暂无数据</span>
          <span v-else>{{scope.row.roomNotice}}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" prop="roomStatus">
        <template slot-scope="scope">
          <el-button :type="scope.row.roomStatus==0?'warning':'danger'"
                     plain
                     size="mini"
                     @click="handleStatusChange(scope.row)"
                     :disabled="!checkPermi(['broadcast:room:changeStatus'])">
            {{ scope.row.roomStatus==0?'正常':'禁播' }}
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="排序" align="center" prop="roomSort" v-if="false"/>
      <el-table-column label="房间密码" align="center" prop="roomPassword" v-if="false"/>
      <el-table-column label="在线人数" align="center" prop=""  v-if="false"/>
      <el-table-column label="关注人数" align="center" prop="fans"/>
      <el-table-column label="热门" align="center" prop="roomActive">
        <template slot-scope="scope">
          <span v-if="scope.row.roomActive === '0' ">  <el-tag type="" effect="dark">否</el-tag></span>
          <span v-else><el-tag type="danger" effect="dark">是</el-tag></span>
        </template>
      </el-table-column>
      <el-table-column label="总收礼" prop="gifts"  v-if="false"/>
      <el-table-column label="开播" prop="debutStatus">
        <template slot-scope="scope">
          <span v-if="scope.row.debutStatus != '0' "><el-tag type="success" effect="dark">未播</el-tag></span>
          <span v-else><el-tag type="danger" effect="dark">开播</el-tag></span>
        </template>
      </el-table-column>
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
            :style="{color:scope.row.roomStatus==1?'bluk':'red'}"
            icon="el-icon-edit"
            @click="handleStatusChange(scope.row)"
            v-hasPermi="['broadcast:room:changeStatus']"
          > {{ scope.row.roomStatus==1?'正常':'禁播' }}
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
      <div v-if="displaystatus==1">
        <el-form ref="form" :model="form" :rules="rules" label-width="80px">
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
        </el-form>
      </div>
      <div v-if="displaystatus==2">

      </div>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listRoom, getRoom, delRoom, addRoom, updateRoom,changeStatus} from "@/api/broadcast/room";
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
      displaystatus: 0,
      // 总条数
      total: 0,
      // 房间（直播间）表格数据
      roomList: [],
      // 处理时间,不允许超过当前时间段
      pickerOptions: {
        disabledDate(time) {
          return time.getTime() > Date.now();
        }
      },
      // 弹出层标题
      title: "",
      roomStatusOptions: [{
        roomStatus: 0,
        label: '正常'
      }, {
        roomStatus: 1,
        label: '禁播'
      }],
      dateRange: [],

      labelList: [],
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
        userName: null,
        userId: null,
        roomStatus: null,
        labelId: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.queryParams.roomType=0;
    this.getList();
    this.LabelAllList();
  },
  methods: {
    checkPermi,
    //获取标签列表
    LabelAllList() {
      listLabel().then(response => {
        this.labelList = response.rows;
        console.log(response.rows)
      });
    },
    /** 查询房间（直播间）列表 */
    getList() {
      this.loading = true;
      listRoom(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.roomList = response.rows;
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
      this.open = true;
      this.displaystatus = 1
      this.title = "添加房间（直播间）";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const roomId = row.roomId || this.ids
      this.displaystatus = 1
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
          if (this.form.roomId != null) {
            updateRoom(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addRoom(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /**状态**/
    handleStatusChange(row) {
      this.reset();
      let text = row.roomStatus == 0 ? "禁用" : "启用";
      console.log(row.roomStatus)
      console.log(text)
      this.$modal.confirm('是否确认"' + text + '"该直播间？').then(function () {
        return changeStatus(row.roomId,row.roomStatus);
      }).then(() => {
        this.getList();
      }).catch(() => {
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
