<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="举报人ID" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入举报人ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="被举报人ID" prop="reportedUserId" label-width="82px">
        <el-input
          v-model="queryParams.reportedUserId"
          placeholder="请输入被举报人ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="该条内容" prop="reportedContext">
        <el-input
          v-model="queryParams.reportedContext"
          placeholder="请输入该条内容"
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
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['trends:report:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="reportList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
<!--      <el-table-column label="举报id" align="center" prop="reportId" />-->
      <el-table-column label="举报人" align="center" prop="userNickName" />
      <el-table-column label="被举报人" align="center" prop="reportedUserNickName" />
<!--      <el-table-column label="举报的动态id" align="center" prop="trendsId" />-->
<!--      <el-table-column label="举报的评论id" align="center" prop="commentId" />-->
<!--      <el-table-column label="举报的回复id" align="center" prop="replyId" />-->
      <el-table-column label="举报的内容" align="center" prop="context" />
      <el-table-column label="举报的图片" align="center" prop="reportImg" >
        <template slot-scope="scope">
          <image-preview :src="scope.row.reportImg"  :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="该条内容" align="center" prop="reportedContext" />
      <el-table-column label="创建时间" align="center" prop="createdTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createdTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作人" align="center" prop="reviewer" />
      <el-table-column label="操作时间" align="center" prop="reviewerTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.reviewerTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" >
        <template slot-scope="scope">
          <dict-tag :options="dict.type.trends_report_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="violationStatus(scope.row,2)"
            v-hasPermi="['trends:report:process']" v-if="scope.row.status == 0 || scope.row.status ==1"
          >违规</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="violationStatus(scope.row,1)"
            v-hasPermi="['trends:report:process']" v-if="scope.row.status == 0 || scope.row.status ==2"
          >未违规</el-button>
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

    <!-- 添加或修改举报动态对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="举报人" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入举报人" />
        </el-form-item>
        <el-form-item label="被举报人" prop="reportedUserId">
          <el-input v-model="form.reportedUserId" placeholder="请输入被举报人" />
        </el-form-item>
        <el-form-item label="举报的动态id" prop="trendsId">
          <el-input v-model="form.trendsId" placeholder="请输入举报的动态id" />
        </el-form-item>
        <el-form-item label="举报的评论id" prop="commentId">
          <el-input v-model="form.commentId" placeholder="请输入举报的评论id" />
        </el-form-item>
        <el-form-item label="举报的回复id" prop="replyId">
          <el-input v-model="form.replyId" placeholder="请输入举报的回复id" />
        </el-form-item>
        <el-form-item label="举报的内容" prop="context">
          <el-input v-model="form.context" placeholder="请输入举报的内容" />
        </el-form-item>
        <el-form-item label="举报的图片" prop="reportImg">
<!--          <el-input v-model="form.reportImg" placeholder="请输入举报的图片" />-->
          <template slot-scope="scope">
            <image-preview :src="scope.row.reportImg"  :width="50" :height="50"/>
          </template>
        </el-form-item>
        <el-form-item label="该条内容" prop="reportedContext">
          <el-input v-model="form.reportedContext" placeholder="请输入该条内容" />
        </el-form-item>
        <el-form-item label="创建时间" prop="createdTime">
          <el-date-picker clearable
            v-model="form.createdTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择创建时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="更新时间" prop="updatedTime">
          <el-date-picker clearable
            v-model="form.updatedTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择更新时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="操作人" prop="reviewer">
          <el-input v-model="form.reviewer" placeholder="请输入操作人" />
        </el-form-item>
        <el-form-item label="操作时间" prop="reviewerTime">
          <el-date-picker clearable
            v-model="form.reviewerTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择操作时间">
          </el-date-picker>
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
import { listReport, getReport, delReport, addReport, updateReport, process } from '@/api/trends/report'

export default {
  name: "Report",
  dicts: ['trends_report_status'],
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
      // 举报动态表格数据
      reportList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        reportedUserId: null,
        trendsId: null,
        commentId: null,
        replyId: null,
        context: null,
        reportImg: null,
        reportedContext: null,
        createdTime: null,
        updatedTime: null,
        reviewer: null,
        reviewerTime: null,
        orderByColumn:"createdTime",
        isAsc:"desc",
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        createdTime: [
          { required: true, message: "创建时间不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询举报动态列表 */
    getList() {
      this.loading = true;
      listReport(this.queryParams).then(response => {
        this.reportList = response.rows;
        this.reportList.forEach((element,index)=>{
          if(element.trendsContent){
            element.context = element.trendsContent
          }
          if(element.commentContent){
            element.context = element.commentContent
          }
          if(element.replyText){
            element.context = element.replyText
          }
        })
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
        reportedUserId: null,
        trendsId: null,
        commentId: null,
        replyId: null,
        context: null,
        reportImg: null,
        reportedContext: null,
        createdTime: null,
        updatedTime: null,
        reviewer: null,
        reviewerTime: null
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
      this.ids = selection.map(item => item.reportId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加举报动态";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      console.log(row)
      // process({ id:row.reportId,status:row.status }).then(response => {
      //   this.form = response.data;
      //   this.open = true;
      //   this.title = "修改举报动态";
      // });
    },
    violationStatus(row,status){
      console.log(row,status)
      row.status = status
      process(row).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改举报动态";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.reportId != null) {
            updateReport(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addReport(this.form).then(response => {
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
      const reportIds = row.reportId || this.ids;
      this.$modal.confirm('是否确认删除举报动态编号为"' + reportIds + '"的数据项？').then(function() {
        return delReport(reportIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('trends/report/export', {
        ...this.queryParams
      }, `report_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
