<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="用户ID" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入用户ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用户昵称" prop="nickName">
        <el-input
          v-model="queryParams.nickName"
          placeholder="请输入用户昵称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="无痕模式" prop="vipOff">
        <el-select v-model="queryParams.vipOff" clearable placeholder="请选择">
          <el-option
            v-for="item in options"
            :key="item.vipOff"
            :label="item.label"
            :value="item.vipOff">
          </el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="购买时间" label-width="160">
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
      <el-form-item label="订单号" prop="orderNo">
        <el-input
          v-model="queryParams.orderNo"
          placeholder="请输入订单号"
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

    <el-table v-loading="loading" :data="uservipList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="用户信息" align="center" prop="nickName" width="240px" :show-overflow-tooltip='true'>
        <template slot-scope="scope">
          <div class="demo-type">
            <!--            左边头像-->
            <div class="left-img">
              <el-avatar :size="70"
                         :src="scope.row.avatar"></el-avatar>
            </div>
            <!--            右边描述-->
            <div class="right-desc">
              <div class="li-txt">飞兔ID：{{ scope.row.userId }}</div>
              <div class="li-txt">昵称：{{ scope.row.nickName }}</div>
              <div class="li-txt">性别：{{scope.row.sex=='0'?'男':'女'}}</div>
            </div>
          </div>

        </template>
      </el-table-column>
      <el-table-column label="无痕模式" align="center" prop="vipOff">
        <template slot-scope="scope">
          <span v-if="scope.row.vipOff == '0' "> <el-tag type="success" effect="dark">开启</el-tag></span>
          <span v-if="scope.row.vipOff == '1' "><el-tag type="danger" effect="dark">关闭</el-tag></span>
        </template>
      </el-table-column>
      <el-table-column label="vip类型" align="center" prop="vipType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.individuation_special_type" :value="scope.row.vipType"/>
        </template>
      </el-table-column>
      <el-table-column label="购买时间" align="center" prop="startTime" width="180">
        <template slot-scope="scope">
          <span>{{parseTime(scope.row.startTime, '{y}-{m}-{d} {h}:{i}:{s}')}}</span>
        </template>
      </el-table-column>
      <el-table-column label="结束时间" align="center" prop="endTime" width="180">
        <template slot-scope="scope">
          <span>{{parseTime(scope.row.endTime, '{y}-{m}-{d} {h}:{i}:{s}')}}</span>
        </template>
      </el-table-column>
      <el-table-column label="订单号" align="center" prop="orderNo"  :show-overflow-tooltip='true'/>

    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改vip购买记录对话框 -->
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
import {listUservip, getUservip, delUservip, addUservip, updateUservip} from "@/api/individuation/uservip";

export default {
  name: "Uservip",
  dicts: ['individuation_special_type'],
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
      // 处理时间,不允许超过当前时间段
      pickerOptions: {
        disabledDate(time) {
          return time.getTime() > Date.now();
        }
      },
      dateRange: [],
      options: [{
        vipOff: 0,
        label: '开启'
      }, {
        vipOff: 1,
        label: '关闭'
      }],
      // 总条数
      total: 0,
      // vip购买记录表格数据
      uservipList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        vipId: null,
        startTime: null,
        orderNo: null,
        vipOff: null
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
    /** 查询vip购买记录列表 */
    getList() {
      this.loading = true;
      listUservip(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.uservipList = response.rows;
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
        userVipId: null,
        userId: null,
        vipId: null,
        startTime: null,
        endTime: null,
        delFlag: null,
        orderNo: null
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
      this.ids = selection.map(item => item.userVipId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加vip购买记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const userVipId = row.userVipId || this.ids
      getUservip(userVipId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改vip购买记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.userVipId != null) {
            updateUservip(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addUservip(this.form).then(response => {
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
      const userVipIds = row.userVipId || this.ids;
      this.$modal.confirm('是否确认删除vip购买记录编号为"' + userVipIds + '"的数据项？').then(function () {
        return delUservip(userVipIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('individuation/uservip/export', {
        ...this.queryParams
      }, `uservip_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
