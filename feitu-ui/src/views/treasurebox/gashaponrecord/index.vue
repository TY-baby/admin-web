<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="批号" prop="batchNum">
        <el-input
          v-model="queryParams.batchNum"
          placeholder="请输入批号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用户ID" prop="sysUserInformation.id">
        <el-input
          v-model="queryParams.id"
          placeholder="请输入用户ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="幸运扭蛋" prop="luckGashapon">
        <el-input
          v-model="queryParams.luckGashapon"
          placeholder="请输入幸运扭蛋"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="选择个数" prop="userDefined">
        <el-input
          v-model="queryParams.userDefined"
          placeholder="请输入选择个数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="抽奖时间" prop="writeMoment">
        <el-date-picker clearable
          v-model="queryParams.writeMoment"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择抽奖时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="奖励金额" prop="prizeCurrency">
        <el-input
          v-model="queryParams.prizeCurrency"
          placeholder="请输入奖励金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否中奖" prop="winner">
        <el-input
          v-model="queryParams.winner"
          placeholder="请输入是否中奖"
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
          v-hasPermi="['treasurebox:gashaponrecord:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="gashaponrecordList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="批号" align="center" prop="batchNum" width="180" />
      <el-table-column label="用户ID" align="center" prop="sysUserInformation.id" />
      <el-table-column label="昵称" align="center" prop="sysUserInformation.nickName" />
      <el-table-column label="直播间ID" align="center" prop="broadcastRoom.roomId" />
      <el-table-column label="选择扭蛋" align="center" prop="positionSelected" />
      <el-table-column label="幸运扭蛋" align="center" prop="luckGashapon" />
      <el-table-column label="支付金额" align="center" prop="userDefined" />
      <el-table-column label="抽奖时间" align="center" prop="writeMoment" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.writeMoment, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="奖金" align="center" prop="prizeCurrency" />
      <el-table-column label="是否中奖" align="center" prop="winner">
        <template slot-scope="scope">
          <span v-if="scope.row.winner==1" style="color: #FEC171">中奖</span>
          <span v-else-if="scope.row.winner==0"style="color: #2c3e50">未中奖</span>
          <span v-else-if="scope.row.winner==2"style="color: #00afff">无人参与</span>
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

    <!-- 添加或修改扭蛋机抽奖记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="批次号" prop="batchNum">
          <el-input v-model="form.batchNum" placeholder="请输入批次号" />
        </el-form-item>
        <el-form-item label="用户id" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入用户id" />
        </el-form-item>
        <el-form-item label="主播id" prop="anchorId">
          <el-input v-model="form.anchorId" placeholder="请输入主播id" />
        </el-form-item>
        <el-form-item label="直播间id" prop="roomId">
          <el-input v-model="form.roomId" placeholder="请输入直播间id" />
        </el-form-item>
        <el-form-item label="玩家选择的扭蛋" prop="positionSelected">
          <el-input v-model="form.positionSelected" placeholder="请输入玩家选择的扭蛋" />
        </el-form-item>
        <el-form-item label="该玩家本轮中奖扭蛋" prop="luckGashapon">
          <el-input v-model="form.luckGashapon" placeholder="请输入该玩家本轮中奖扭蛋" />
        </el-form-item>
        <el-form-item label="自定义倍数" prop="userDefined">
          <el-input v-model="form.userDefined" placeholder="请输入自定义倍数" />
        </el-form-item>
        <el-form-item label="抽奖时间" prop="writeMoment">
          <el-date-picker clearable
            v-model="form.writeMoment"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择抽奖时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="奖励金额(如果没中奖则奖金为空)" prop="prizeCurrency">
          <el-input v-model="form.prizeCurrency" placeholder="请输入奖励金额(如果没中奖则奖金为空)" />
        </el-form-item>
        <el-form-item label="此轮游戏是否中奖，0：没中奖，1：中奖" prop="winner">
          <el-input v-model="form.winner" placeholder="请输入此轮游戏是否中奖，0：没中奖，1：中奖" />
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
import { listGashaponrecord, getGashaponrecord, delGashaponrecord, addGashaponrecord, updateGashaponrecord } from "@/api/treasurebox/gashaponrecord";

export default {
  name: "Gashaponrecord",
  data() {
    return {
      sysUserInformation:[],
      broadcastRoom:[],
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
      // 扭蛋机抽奖记录表格数据
      gashaponrecordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        batchNum: null,
        userId: null,
        roomId: null,
        positionSelected: null,
        luckGashapon: null,
        userDefined: null,
        writeMoment: null,
        prizeCurrency: null,
        winner: null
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
    /** 查询扭蛋机抽奖记录列表 */
    getList() {
      this.loading = true;
      listGashaponrecord(this.queryParams).then(response => {
        this.gashaponrecordList = response.rows;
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
        batchNum: null,
        userId: null,
        anchorId: null,
        roomId: null,
        positionSelected: null,
        luckGashapon: null,
        userDefined: null,
        writeMoment: null,
        prizeCurrency: null,
        winner: null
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
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加扭蛋机抽奖记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getGashaponrecord(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改扭蛋机抽奖记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateGashaponrecord(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addGashaponrecord(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除扭蛋机抽奖记录编号为"' + ids + '"的数据项？').then(function() {
        return delGashaponrecord(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('treasurebox/gashaponrecord/export', {
        ...this.queryParams
      }, `gashaponrecord_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
