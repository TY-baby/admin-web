<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="房间id" prop="roomId">
        <el-input
          v-model="queryParams.roomId"
          placeholder="请输入房间id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="房间所属公会id" prop="guildId">
        <el-input
          v-model="queryParams.guildId"
          placeholder="请输入房间所属公会id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="厅主id" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入厅主id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开始日" prop="startTime">
        <el-date-picker clearable
                        v-model="queryParams.startTime"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择开始日">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="截止日" prop="endTime">
        <el-date-picker clearable
                        v-model="queryParams.endTime"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择截止日">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="周期日总有效流水奖励" prop="totalDailyRewards">
        <el-input
          v-model="queryParams.totalDailyRewards"
          placeholder="请输入周期日总有效流水奖励"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="周期总有效流水" prop="cycleValidRevenue">
        <el-input
          v-model="queryParams.cycleValidRevenue"
          placeholder="请输入周期总有效流水"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="周期返点" prop="cycleReturnPoint">
        <el-input
          v-model="queryParams.cycleReturnPoint"
          placeholder="请输入周期返点"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="周期达标奖励" prop="cycleRewards">
        <el-input
          v-model="queryParams.cycleRewards"
          placeholder="请输入周期达标奖励"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="总计奖励" prop="totalRewards">
        <el-input
          v-model="queryParams.totalRewards"
          placeholder="请输入总计奖励"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="统计时间" prop="time">
        <el-date-picker clearable
                        v-model="queryParams.time"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择统计时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="审批人" prop="oper">
        <el-input
          v-model="queryParams.oper"
          placeholder="请输入审批人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审批人id" prop="operId">
        <el-input
          v-model="queryParams.operId"
          placeholder="请输入审批人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审批时间" prop="editTime">
        <el-date-picker clearable
                        v-model="queryParams.editTime"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择审批时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <!-- <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['money:MoneyRoomRewards:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['money:MoneyRoomRewards:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['money:MoneyRoomRewards:remove']"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['money:MoneyRoomRewards:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="MoneyRoomRewardsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <!-- <el-table-column label="记录编号" align="center" prop="id" /> -->
      <el-table-column label="房间id" align="center" prop="roomId"/>
      <el-table-column label="房间所属公会id" align="center" prop="guildId"/>
      <el-table-column label="厅主id" align="center" prop="userId"/>
      <el-table-column label="开始日" align="center" prop="startTime" width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.startTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="截止日" align="center" prop="endTime" width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.endTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <!--      <el-table-column label="日奖励数据" align="center" prop="dailyRewards" >-->
      <!--        <template slot-scope="scope">-->
      <!--    <el-tooltip-->
      <!--      :content="scope.row.dailyRewards"-->
      <!--      placement="top-start"-->
      <!--      effect="light"-->
      <!--      :visible-arrow="true"-->
      <!--      :open-delay="500">-->
      <!--      <span @click="showFullDailyRewards(scope.row.dailyRewards)">-->
      <!--        {{ scope.row.dailyRewards.slice(0, 20) + (scope.row.dailyRewards.length > 20 ? '...' : '') }}-->
      <!--      </span>-->
      <!--    </el-tooltip>-->
      <!--  </template>-->
      <!--      </el-table-column>-->
      <el-table-column label="周期总有效流水" align="center" prop="cycleValidRevenue"/>
      <!--      <el-table-column label="周期日总有效流水奖励" align="center" prop="totalDailyRewards" />-->
      <!--      <el-table-column label="周期返点" align="center" prop="cycleReturnPoint" />-->
      <!--      <el-table-column label="周期达标奖励" align="center" prop="cycleRewards" />-->
      <el-table-column label="房间流水达标奖励(2%)" align="center" prop="totalDailyRewards"/>
      <el-table-column label="考核奖励(3%)" align="center" prop="cycleRewards"/>

      <el-table-column label="考核发放" align="center">
        <template slot-scope="scope">
          <el-checkbox @change="cheacked=>examine(scope.row, scope.$index,cheacked)"></el-checkbox>
        </template>
      </el-table-column>
      <el-table-column label="总计奖励" align="center" prop="totalRewards"/>
      <el-table-column label="统计时间" align="center" prop="time" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.time, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="审批状态" align="center">
        <template scope="scope">
          <span v-text="getType(scope.row.approvalStatus)"> </span>
        </template>
      </el-table-column>
      <el-table-column label="审批人" align="center" prop="oper"/>
      <el-table-column label="审批人id" align="center" prop="operId"/>
      <el-table-column label="审批时间" align="center" prop="editTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.editTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <!-- <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['money:MoneyRoomRewards:edit']"
          >修改</el-button> -->
          <el-button
            v-if="scope.row.approvalStatus === 0&&scope.row.totalRewards!==0"

            size="mini"
            type="text"
            icon="el-icon-success"
            @click="handleDelete(scope.row)"
            v-hasPermi="['money:MoneyRoomRewards:remove']"
          >发放奖励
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

    <!-- 添加或修改房间奖励与返点对话框 -->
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
import {
  listMoneyRoomRewards,
  getMoneyRoomRewards,
  delMoneyRoomRewards,
  addMoneyRoomRewards,
  updateMoneyRoomRewards
} from "@/api/money/MoneyRoomRewards";

export default {
  name: "MoneyRoomRewards",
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
      // 房间奖励与返点表格数据
      MoneyRoomRewardsList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roomId: null,
        guildId: null,
        userId: null,
        startTime: null,
        endTime: null,
        totalDailyRewards: null,
        cycleValidRevenue: null,
        cycleReturnPoint: null,
        cycleRewards: null,
        totalRewards: null,
        time: null,
        approvalStatus: null,
        oper: null,
        operId: null,
        editTime: null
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
    getType(index){
      var typeArr = ['待审核', '通过'];
      return typeArr[index]
    },
    /** 修改总额统计*/
    examine(data, indexs, cheacked) {
      if (cheacked) {
        data.totalRewards = (data.totalDailyRewards*100 + data.cycleRewards*100)/100
        this.$set(this.MoneyRoomRewardsList, indexs, data);
      } else {
        data.totalRewards = data.totalDailyRewards
        this.$set(this.MoneyRoomRewardsList, indexs, data);
      }

    },

    /** 查询房间奖励与返点列表 */
    getList() {
      this.loading = true;
      listMoneyRoomRewards(this.queryParams).then(response => {
        this.MoneyRoomRewardsList = response.rows;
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
        roomId: null,
        guildId: null,
        userId: null,
        startTime: null,
        endTime: null,
        dailyRewards: null,
        totalDailyRewards: null,
        cycleValidRevenue: null,
        cycleReturnPoint: null,
        cycleRewards: null,
        totalRewards: null,
        time: null,
        approvalStatus: null,
        oper: null,
        operId: null,
        editTime: null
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
      this.title = "添加房间奖励与返点";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getMoneyRoomRewards(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改房间奖励与返点";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMoneyRoomRewards(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMoneyRoomRewards(this.form).then(response => {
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
      const userId = row.userId || this.userId;
      const flag = row.totalRewards !== row.totalDailyRewards;
      console.log(flag)
      this.$modal.confirm('是否向用户"' + userId + '"发放奖励？').then(function () {
        return delMoneyRoomRewards(ids,flag);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("发放成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('money/MoneyRoomRewards/export', {
        ...this.queryParams
      }, `MoneyRoomRewards_${new Date().getTime()}.xlsx`)
    }, showFullDailyRewards(dailyRewards) {
      this.$alert(dailyRewards, 'dailyRewards', {
        confirmButtonText: '确定',
        dangerouslyUseHTMLString: true,
        type: 'info'
      });
    },
  }
};
</script>
