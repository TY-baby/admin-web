<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="用户id" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入用户id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="被举报用户ID" prop="reportedUserId">
        <el-input
          v-model="queryParams.reportedUserId"
          placeholder="请输入被举报用户ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>

    </el-form>

    <el-row>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="reviewList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="id" align="center" prop="id"/>
      <el-table-column label="用户id" align="center" prop="userId"/>
      <el-table-column label="被举报用户ID" align="center" prop="reportedUserId"/>
      <el-table-column label="违规类型" align="center" prop="violationType"/>
      <el-table-column label="举报图片地址" align="center" prop="reportIamgesUrl" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.reportIamgesUrl" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="举报内容" align="center" prop="reportContent"/>

      <el-table-column label="初次审核结果" align="center" prop="processingResults">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_report_status" :value="scope.row.processingResults"/>
        </template>
      </el-table-column>

      <el-table-column label="处理时间" align="center" prop="updateTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="举报时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="审核状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_examine_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['examine:review:edit']"
          >审核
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

    <!-- 添加或修改举报违规审核对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="审核判断" prop="processingResults">
          <el-radio-group v-model="form.processingResults">
            <el-radio
              v-for="dict in dict.type.sys_report_status"
              :key="dict.value"
              :label="dict.value"
              @change="changePunish($event)"
            >{{ dict.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>

        <el-form-item v-if="this.punish" label="惩罚处理" prop="punishResult">
          <el-radio-group v-model="form.punishResult" >
            <el-radio :key="1" :label="1" style="display: table">警告处罚</el-radio>
            <el-radio :key="2" :label="2" style="display: table">
              账号封禁时间选择: <input style="width: 80px" type="number"  min="3" step=1 @click="change()" >
              <select style=" width: 40px; border: 0; background: transparent; ">
                <option key="1" value="DAY">天</option>
                <option key="2" value="MOUTH">月</option>
                <option key="3" value="YEAR">年</option>
              </select>
            </el-radio>
            <el-radio :key="-1" :label="-1" style="display: table">账号永久封禁</el-radio>
          </el-radio-group>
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
import {listReview, getReview, updateReview} from "@/api/examine/review";

export default {
  name: "Review",
  dicts: ['sys_examine_status', 'sys_report_status'],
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
      // 举报违规审核表格数据
      reviewList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      //判定惩罚显示
      punish: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        reportedUserId: null,
        processingResults: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        punish: [
          {required: true, message: "处罚不能为空", trigger: "change"}
        ],
        processingResults: [
          {required: true, message: "处理结果不能为空", trigger: "change"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    //使用惩罚出发选中
    change(value){
      console.log(value)
    },
    /** 显示惩罚的出触发器*/
    changePunish(a) {
      //判断是否违规显示惩罚
      a === '0' ? this.punish = false : this.punish = true;
    },
    /** 查询举报违规审核列表 */
    getList() {
      this.loading = true;
      listReview(this.queryParams).then(response => {
        this.reviewList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.punish = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        userId: null,
        reportedUserId: null,
        violationType: null,
        reportIamgesUrl: null,
        reportContent: null,
        processingResults: null,
        updateTime: null,
        createTime: null,
        status: null,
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
      this.title = "添加举报违规审核";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getReview(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改举报违规审核";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateReview(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addReview(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除举报违规审核编号为"' + ids + '"的数据项？').then(function () {
        return delReview(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('examine/review/export', {
        ...this.queryParams
      }, `review_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
