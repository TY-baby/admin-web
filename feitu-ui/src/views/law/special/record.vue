<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="靓号" prop="specialValue">
        <el-input
          v-model="queryParams.specialValue"
          placeholder="请输入靓号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="房间ID" prop="roomId">
        <el-input
          v-model="queryParams.roomId"
          placeholder="请输入房间ID"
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

    <el-table v-loading="loading" :data="specialList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="靓号" align="center" prop="specialValue"/>
      <el-table-column label="房间ID" align="center" prop="roomId">
        <template slot-scope="scope"> 　　
          {{ scope.row.roomId || 0 }}
        </template>
      </el-table-column>
      <el-table-column label="房间标题" align="center" prop="roomTitle"/>
      <el-table-column label="房间类型" align="center" prop="specialType">
        <template slot-scope="scope"> 　　
          <el-tag v-if="scope.row.specialType==1" type="success" >厅播</el-tag>
          <el-tag v-if="scope.row.specialType==0" type="warning">个播</el-tag>
        </template>
      </el-table-column>

      <el-table-column label="使用状态" align="center" prop="useStatus">
        <template slot-scope="scope"> 　　
          <el-tag v-if="scope.row.useStatus==1" type="success" >已使用</el-tag>
          <el-tag v-if="scope.row.useStatus==0" type="info">未使用</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="过期状态" align="center" prop="expireStatus">
        <template slot-scope="scope"> 　　
          <el-tag v-if="scope.row.expireStatus==1" type="danger" >已过期</el-tag>
          <el-tag v-if="scope.row.expireStatus==0" type="success">未过期</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="购买时间" align="center" prop="buyTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.buyTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="到期时间" align="center" prop="expireTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.expireTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="获取类型" align="center" prop="obtainType">
        <template slot-scope="scope"> 　
          <el-tag v-if="scope.row.obtainType==1" type="success" >购买</el-tag>
          <el-tag v-if="scope.row.obtainType==0" >赠送</el-tag>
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

  </div>
</template>

<script>
import {
  listSpecial,
  getSpecial,
  delSpecial,
  addSpecial,
  updateSpecial,
  giveSpecial,
  purchaseRecord
} from "@/api/law/special";

export default {
  name: "Special",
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
      specialOff: false,
      // 总条数
      total: 0,
      displaystatus: 0,
      // 靓号管理表格数据
      specialList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        specialValue: null,
        specialType: 0,
        createTime: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        roomId: [{required: true, message: "赠送房间ID不能为空", trigger: "blur"}],
        specialValue: [{required: true, message: "靓号ID不能为空", trigger: "blur"}],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询靓号管理列表 */
    getList() {
      this.loading = true;
      purchaseRecord(this.queryParams).then(response => {
        this.specialList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      setTimeout(() => {
        this.reset();
      }, 1000)

    },
    // 表单重置
    reset() {
      this.form = {
        specialId: null,
        specialValue: null,
        specialPrice: null,
        specialType: 1,
        createTime: null,
        createBy: null,
        delFlag: null,
        roomId: null,
        specialSustain: null,
        specialNotes: null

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
      this.ids = selection.map(item => item.specialId)
      this.single = selection.length !== 1

      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.specialOff = false;
      this.displaystatus = 1;
      this.open = true;
      this.title = "添加";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      console.log(row)
      this.reset();
      this.displaystatus = 1;
      this.specialOff = true;
      const specialId = row.specialId || this.ids
      getSpecial(specialId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改";
      });
    },
    /** 赠送按钮操作 */
    handleGive(row) {
      console.log(row)
      this.reset();
      this.displaystatus = 2
      this.specialOff = true;
      this.form.roomId = row.roomId
      this.form.specialValue = row.specialValue
      this.form.specialId = row.specialId
      this.form.specialPrice = row.specialPrice
      this.form.specialSustain = row.specialSustain
      console.log(this.form.specialSustain)
      this.open = true;
      this.title = "赠送";
    },

    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        console.log(this.displaystatus)
        console.log(this.form.specialId)
        if (valid) {
          if (this.form.specialId != null && this.displaystatus == 1) {
            console.log("修改成功")
            updateSpecial(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.specialOff = false;
              this.getList();
            });
          } else if (this.form.specialId != null && this.displaystatus == 2) {
            console.log(this.form.specialSustain)
            console.log("赠送成功")
            giveSpecial(this.form).then(response => {
              this.$modal.msgSuccess("赠送成功");
              this.open = false;
              this.specialOff = false;
              this.getList();
            });
          } else {
            addSpecial(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.specialOff = false;
              this.getList();
            });
          }
        }

      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const specialIds = row.specialId || this.ids;
      this.$modal.confirm('是否确认删除靓号管理编号为"' + specialIds + '"的数据项？').then(function () {
        return delSpecial(specialIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('law/special/export', {
        ...this.queryParams
      }, `special_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
