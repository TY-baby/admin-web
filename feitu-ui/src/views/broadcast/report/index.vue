<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="举报人id" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入举报人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="房间id" prop="roomId">
        <el-input
          v-model="queryParams.roomId"
          placeholder="请输入房间id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="举报时间">
        <el-date-picker
          v-model="daterangeCreateTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="处理状态" prop="handleStatus">
        <el-select v-model="queryParams.handleStatus" placeholder="请选择处理状态" clearable>
          <el-option
            v-for="dict in dict.type.broadcast_handle_notes"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="reportList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="举报人信息" align="center" prop="userName" width="240px"  :show-overflow-tooltip='true'>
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
              <div class="li-txt">飞兔ID：{{ scope.row.userId }}</div>
              <div class="li-txt" >昵称：{{ scope.row.userName }}</div>
              <div class="li-txt">性别：{{ scope.row.sex = '0' ? '男' : '女' }}</div>
            </div>
          </div>

        </template>
      </el-table-column>
      <el-table-column label="房间id" align="center" prop="roomId"/>
      <el-table-column label="备注信息" align="center" prop="notes">
        <template slot-scope="scope">
          {{scope.row.notes==''?'-':scope.row.notes}}
        </template>
      </el-table-column>
      <el-table-column label="图片" align="center" pop="imges">
        <template slot-scope="scope">
          <el-button :type="scope.row.imges.length==0?'danger':'warning'" plain size="mini" :disabled="scope.row.imges.length==0" @click="openImge(scope.row)">
            {{scope.row.imges.length==0?"暂无图片":"点击查看"}}
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="举报时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="处理状态" align="center" prop="handleStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.broadcast_handle_notes" :value="scope.row.handleStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="处理备注" align="center" prop="handleNotes">
        <template slot-scope="scope">
          {{scope.row.handleNotes==null?'-':scope.row.handleNotes}}
        </template>
      </el-table-column>
      <el-table-column label="关键字" align="center" prop="reportKey"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            :disabled="scope.row.handleStatus==1 || !['broadcast:report:handle']"
          >{{scope.row.handleStatus==1?'已处理':'操作'}}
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

    <!-- 添加或修改房间举报对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="" prop="imges" v-if="this.displaystatus==1" label-width="10px">
          <image-preview :src="form.imges[index].url" v-for="(img, index) in form.imges" :key="index"/>
        </el-form-item>
        <el-form-item label="处理意见" prop="handleNotes" v-if="this.displaystatus==2">
          <el-input
            type="textarea"
            :rows="2"
            placeholder="请输入处理意见"
            v-model="form.handleNotes">
          </el-input>
        </el-form-item>
        <el-form-item  prop="handleStatus"  v-if="this.displaystatus==2">
          <el-radio v-model="form.handleStatus" :label="1">举报成功</el-radio>
          <el-radio v-model="form.handleStatus" :label="2">举报失败</el-radio>
        </el-form-item>

      </el-form>
      <div slot="footer" class="dialog-footer" v-if="this.displaystatus==2">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listReport, getReport, delReport, handleReport, updateReport} from "@/api/broadcast/report";

export default {
  name: "Report",
  dicts: ['broadcast_handle_notes'],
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
      // 房间举报表格数据
      reportList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      displaystatus: 0,
      // 关键字时间范围
      daterangeCreateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        roomId: null,
        createTime: null,
        handleStatus: null,
        reportKey: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        handleStatus: [
          { required: true, message: "请选择处理结果", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询房间举报列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeCreateTime && '' != this.daterangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.daterangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.daterangeCreateTime[1];
      }
      listReport(this.queryParams).then(response => {
        this.reportList = response.rows;
        console.log(this.reportList)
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
        reportId: null,
        userId: null,
        roomId: null,
        notes: null,
        createTime: null,
        handleStatus: null,
        handleNotes: null,
        reportKey: null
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
      this.daterangeCreateTime = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.reportId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加房间举报";
    },
    openImge(row) {
      this.reset();
      this.displaystatus = 1;
      this.open = true;
      this.form.imges = row.imges
      this.title = "查看图片";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {

      this.displaystatus = 2
      this.reset();
      const reportId = row.reportId || this.ids
      this.form.reportId=reportId;
      this.form.roomId=row.roomId;
      this.form.handleStatus = 1;
      this.open = true;
      this.title = "举报处理";

    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.reportId != null) {
            handleReport(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const reportIds = row.reportId || this.ids;
      this.$modal.confirm('是否确认删除房间举报编号为"' + reportIds + '"的数据项？').then(function () {
        return delReport(reportIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('broadcast/report/export', {
        ...this.queryParams
      }, `report_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>

