<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="订单id" prop="orderNum">
        <el-input
          v-model="queryParams.orderNum"
          placeholder="请输入订单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="记录日期" label-width="160">
        <div class="block">
          <el-date-picker
            v-model="createDate"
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

      <el-form-item label="用户ID" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入用户ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="主播ID" prop="anchorId">
        <el-input
          v-model="queryParams.anchorId"
          placeholder="请输入主播ID"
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
          v-hasPermi="['gift:log:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="logList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="用户ID" align="center" prop="userId"/>
      <el-table-column label="用户昵称" align="center" prop="userNickName"/>
      <el-table-column label="房间ID" align="center" prop="roomId" />
      <el-table-column label="公会ID" align="center" prop="familyId"/>
      <el-table-column label="主播ID" align="center" prop="anchorId"/>
      <el-table-column label="主播昵称" align="center" prop="anchorNickName"/>
      <el-table-column label="礼物ID" align="center" prop="giftId"/>
      <el-table-column label="礼物数量" align="center" prop="giftNum"/>
      <el-table-column label="礼物总价值" align="center" prop="giftPrice">
        <templatev slot-scope="scope">
          <span v-if="scope.row.giftKindId==98">{{scope.row.giftPrice*scope.row.giftNum}}</span>
          <span v-else>{{scope.row.giftPrice}}</span>
        </templatev>
      </el-table-column>
      <el-table-column label="送礼时间" align="center" prop="acceptTime"/>
      <el-table-column label="送礼订单" align="center" prop="orderId" />
      <el-table-column label="礼物来源" align="center" prop="giftReceiveType" >
        <templatev slot-scope="scope">
          <span v-if="scope.row.giftReceiveType==1">兔币</span>
          <span v-if="scope.row.giftReceiveType==2">酷币</span>
          <span v-if="scope.row.giftReceiveType==3">背包</span>
        </templatev>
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
import {listLog, getLog, delLog, addLog, updateLog} from "@/api/gift/log";
import ScrollPane from "@/layout/components/TagsView/ScrollPane.vue";

export default {
  name: "Log",
  components: {ScrollPane},
  data() {
    return {
      // 遮罩层
      loading: true,
      createDate: [],
      // 处理时间,不允许超过当前时间段
      pickerOptions: {
        disabledDate(time) {
          return time.getTime() > Date.now()
        }
      },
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
      // 订单日志表格数据
      logList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderNum: null,
        userId:null,
        anchorId:null,
        operTime: null,
      },
      // 表单参数
      form: {},
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询订单日志列表 */
    getList() {
      this.loading = true;

      if(this.createDate instanceof Array){
        this.queryParams.createDate1 = this.createDate[0]
        this.queryParams.createDate2 = this.createDate[1]
      }
      else{
        this.queryParams.createDate1 = null
        this.queryParams.createDate2 = null
      }
      console.log(this.createDate)
      listLog(this.queryParams).then(response => {
        console.log(response)
        this.logList = response.rows;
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
        id: null,
        orderNum: null,
        userCurrentDiamond: null,
        userDecreaseDiamond: null,
        userDiamondNow: null,
        anchorIncreaseDiamond: null,
        anchorBeanNow: null,
        delFlag: null,
        operId: null,
        operPerson: null,
        operTime: null,
        operContent: null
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
      this.createDate =[]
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
      this.title = "添加订单日志";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getLog(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改订单日志";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateLog(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addLog(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除订单日志编号为"' + ids + '"的数据项？').then(function () {
        return delLog(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('gift/log/export', {
        ...this.queryParams
      }, `log_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
