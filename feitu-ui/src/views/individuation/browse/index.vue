<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" >
      <el-form-item label="用户ID" prop="userActive">
        <el-input
          v-model="queryParams.userActive"
          placeholder="请输入用户ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用户昵称" prop="userName">
        <el-input
          v-model="queryParams.userName"
          placeholder="请输入浏览人"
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
    <el-table v-loading="loading" :data="browseList" >
<!--      <el-table-column label="浏览人信息" align="center" prop="userActiveName" width="240px"  :show-overflow-tooltip='true'>-->

<!--      </el-table-column>-->


      <el-table-column label="浏览人信息" align="center" prop="userActiveName" width="240px"  :show-overflow-tooltip='true'>
                <template slot-scope="scope">
                  <div class="demo-type">
                    <!--            左边头像-->
                    <div class="left-img">
                      <el-avatar :size="70"
                                 :src="scope.row.activeAvatar"></el-avatar>
                    </div>
                    <!--            右边描述-->
                    <div class="right-desc">
                      <div class="li-txt" >主播ID：{{scope.row.userActive}}</div>
                      <div class="li-txt">昵称：{{scope.row.userActiveName}}</div>
                      <div class="li-txt">性别：{{scope.row.activeSex==0?'男':'女'}}</div>
                    </div>
                  </div>

                </template>
      </el-table-column>
      <el-table-column label="" align="center" prop="" width="300px"/>
      <el-table-column label="被浏览人信息" align="center" prop="userPassiveName" width="240px"  :show-overflow-tooltip='true'>
     <template slot-scope="scope">
       <div class="demo-type">
         <!--            左边头像-->
         <div class="left-img">
           <el-avatar :size="70"
                      :src="scope.row.passiveAvatar"></el-avatar>
         </div>
         <!--            右边描述-->
         <div class="right-desc">
           <div class="li-txt">主播ID：{{ scope.row.userPassive }}</div>
           <div class="li-txt">昵称：{{ scope.row.userPassiveName }}</div>
           <div class="li-txt">性别：{{ scope.row.passiveSex == 0 ? '男' : '女' }}</div>
         </div>
       </div>

     </template>
      </el-table-column>

      <el-table-column label="浏览时间" align="center" prop="createTime" >
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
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

    <!-- 添加或修改浏览痕迹记录对话框 -->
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
import { listBrowse, getBrowse, delBrowse, addBrowse, updateBrowse } from "@/api/individuation/browse";

export default {
  name: "Browse",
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
      // 浏览痕迹记录表格数据
      browseList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userPassive: null,
        userActive: null,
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
    /** 查询浏览痕迹记录列表 */
    getList() {
      this.loading = true;
      listBrowse(this.queryParams).then(response => {
        console.log(response.rows)
        this.browseList = response.rows;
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
        browseId: null,
        userPassive: null,
        userActive: null,
        createTime: null,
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
      this.ids = selection.map(item => item.browseId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加浏览痕迹记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const browseId = row.browseId || this.ids
      getBrowse(browseId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改浏览痕迹记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.browseId != null) {
            updateBrowse(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addBrowse(this.form).then(response => {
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
      const browseIds = row.browseId || this.ids;
      this.$modal.confirm('是否确认删除浏览痕迹记录编号为"' + browseIds + '"的数据项？').then(function() {
        return delBrowse(browseIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('individuation/browse/export', {
        ...this.queryParams
      }, `browse_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
