<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="用户id" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入用户id"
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
          v-hasPermi="['trends:trends:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="trendsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
<!--      <el-table-column label="动态id" align="center" prop="trendsId" />-->
      <el-table-column label="用户id" align="center" prop="userId" />
      <el-table-column label="动态内容" align="center" prop="content">
        <template slot-scope="scope">
          <el-button type="text" @click="dialogTable(scope.row.content)">${{scope.row.content}}</el-button>
        </template>
      </el-table-column>
      <el-table-column label="媒体文件" align="center" prop="media" :show-overflow-tooltip='true' >
        <template slot-scope="scope">
          <image-preview :src="scope.row.medias"  :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="点赞数" align="center" prop="likeCount" />
      <el-table-column label="评论数" align="center" prop="commentCount" />
      <el-table-column label="状态" align="center" prop="status" >
        <template slot-scope="scope">
<!--          <dict-tag :options="dict."-->
<!--          <dict-tag :options="dicts.type.trends_trends_status_no" value="审核中"></dict-tag>-->
<!--          <el-option v-for="dict in dict.type.trends_trends_status"-->
<!--                     :key="dict.value"-->
<!--                     :label="dict.label"-->
<!--                     :value="dict.value">-->
<!--          </el-option>-->
          <dict-tag :options="dict.type.trends_trends_status" :value="scope.row.status"/>
<!--          <span v-if="scope.row.status ==0" style="color:lightskyblue">审核中</span>-->
<!--          <span v-if="scope.row.status ==1" style="color: lightgreen">审核成功</span>-->
<!--          <span v-if="scope.row.status ==2" style="color: red">审核失败</span>-->
        </template>
      </el-table-column>
      <el-table-column label="动态创建时间" align="center" prop="createdTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createdTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="动态更新时间" align="center" prop="updatedTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.updatedTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-edit"-->
<!--            @click="handleUpdate(scope.row)"-->
<!--            v-hasPermi="['trends:trends:edit']"-->
<!--          >修改</el-button>-->
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-delete"-->
<!--            @click="handleDelete(scope.row)"-->
<!--            v-hasPermi="['trends:trends:remove']"-->
<!--          >删除</el-button>-->
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleUpdate(scope.row,2)"
            v-hasPermi="['trends:trends:remove']"
          >审核拒绝</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleUpdate(scope.row,1)"
            v-hasPermi="['trends:trends:remove']"
          >审核通过</el-button>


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
    <el-dialog title="动态内容" :visible.sync="dialogTableVisible">
      <div>{{row}}</div>
    </el-dialog>
    <!-- 添加或修改动态对话框 -->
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
import { listTrends, getTrends, delTrends, addTrends, updateTrends } from "@/api/trends/trends";

export default {
  name: "Trends",
  dicts:['trends_trends_status'],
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
      // 动态表格数据
      trendsList: [],
      // 弹出层标题
      title: "",

      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        status:2,
        orderByColumn:"createdTime",
        isAsc:"desc",
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      },
      dialogTableVisible:false,

    };
  },
  created() {
    this.getList();
  },
  methods: {
    dialogTable(row){
      this.dialogTableVisible = true;
      this.row = row;
    },
    /** 查询动态列表 */
    getList() {
      this.loading = true;
      this.queryParams.status = 0;
      listTrends(this.queryParams).then(response => {
        this.trendsList = response.rows;
        this.total = response.total;
        let temp = this.trendsList;
        for (let i=0;i<temp.length;i++){
          let a =  temp[i].medias;
          let str = a.map(function(item){
            return item.mediaPath;
          }).join(",");
          if(a.length>0){
            str = str.slice(0,-1);
          }
          console.log(str)
          console.log(str)
          temp[i].medias=str;
          // temp.push(str)
        }
        this.trendsList = temp;
        console.log(this.trendsList)
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    handleUpdate(row,status){
      row.status=status
      row.medias = []
      updateTrends(row).then(res=>{
        this.getList();
      })
    },


    // 表单重置
    reset() {
      this.form = {
        trendsId: null,
        userId: null,
        content: null,
        mediaType: null,
        media: null,
        likeCount: null,
        commentCount: null,
        status: null,
        createdTime: null,
        updatedTime: null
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
      this.ids = selection.map(item => item.trendsId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    // handleAdd() {
    //   this.reset();
    //   this.open = true;
    //   this.title = "添加动态";
    // },
    /** 修改按钮操作 */
    // handleUpdate(row) {
    //   this.reset();
    //   const trendsId = row.trendsId || this.ids
    //   getTrends(trendsId).then(response => {
    //     this.form = response.data;
    //     this.open = true;
    //     this.title = "修改动态";
    //   });
    // },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.trendsId != null) {
            updateTrends(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTrends(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    // handleDelete(row) {
    //   const trendsIds = row.trendsId || this.ids;
    //   this.$modal.confirm('是否确认删除动态编号为"' + trendsIds + '"的数据项？').then(function() {
    //     return delTrends(trendsIds);
    //   }).then(() => {
    //     this.getList();
    //     this.$modal.msgSuccess("删除成功");
    //   }).catch(() => {});
    // },
    /** 导出按钮操作 */
    handleExport() {
      this.download('trends/trends/export', {
        ...this.queryParams
      }, `trends_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
