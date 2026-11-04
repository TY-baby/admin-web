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
      <!--      <el-form-item label="兔币数" prop="diamondNum">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.diamondNum"-->
      <!--          placeholder="请输入兔币数"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <!--      <el-form-item label="累充兔币" prop="cumulativeDiamondNum">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.cumulativeDiamondNum"-->
      <!--          placeholder="请输入用户累计充值兔币数"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <!--      <el-form-item label="累消兔币" prop="cumulativeMoney">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.cumulativeMoney"-->
      <!--          placeholder="请输入用户累计消费兔币数"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <!-- <el-form-item label="删除时间" prop="deleteTime">
        <el-date-picker clearable
          v-model="queryParams.deleteTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择删除时间">
        </el-date-picker>
      </el-form-item> -->
      <!-- <el-form-item label="操作人id" prop="operId">
        <el-input
          v-model="queryParams.operId"
          placeholder="请输入操作人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="操作人" prop="operPerson">
        <el-input
          v-model="queryParams.operPerson"
          placeholder="请输入操作人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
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
          v-hasPermi="['money:MoneyUserDiamond:add']"
        >新增</el-button>
      </el-col> -->
      <!-- <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['money:MoneyUserDiamond:edit']"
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
          v-hasPermi="['money:MoneyUserDiamond:remove']"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['money:MoneyUserDiamond:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="MoneyUserDiamondList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <!-- <el-table-column label="id" align="center" prop="id" /> -->
      <el-table-column label="用户id" align="center" prop="userId"/>
      <el-table-column label="昵称" align="center" prop="nickName"/>
      <el-table-column label="充值累计(兔币)" align="center">
        <template scope="scope">
          <el-button type="text"
                     @click="handleCumulativeDiamondNum(scope.row)">
            {{ scope.row.cumulativeDiamondNum }}
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="礼物累计(兔币)" align="center" prop="accumulatedGift">
        <template scope="scope">
          <el-button type="text"
                     @click="handleAccumulatedGift(scope.row)">
            {{ scope.row.accumulatedGift }}
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="宝箱累计(兔币)" align="center" prop="accumulatedBox">
        <template scope="scope">
          <el-button type="text"
                     @click="handleAccumulatedBox(scope.row)">
            {{ scope.row.accumulatedBox }}
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="其他累计(兔币)" align="center" prop="accumulatedOther">
        <template scope="scope">
          <el-button type="text"
                     @click="handleAccumulatedOther(scope.row)">
            {{ scope.row.accumulatedOther }}
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="剩余兔币" align="center" prop="diamondNum"/>
      <el-table-column label="兑换酷币" align="center" prop="accumulatedExchange">
        <template scope="scope">
          <el-button type="text"
                     @click="handleAccumulatedExchange(scope.row)">
            {{ scope.row.accumulatedExchange }}
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="活动累计(酷币)" align="center" prop="accumulatedActivity">
        <template scope="scope">
          <el-button type="text"
                     @click="handleAccumulatedActivity(scope.row)">
            {{ scope.row.accumulatedActivity }}
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="活动参与累计(酷币)" align="center" prop="starCoinConsumeTotal">
        <template scope="scope">
          <el-button type="text"
                     @click="handleStarCoinConsumeTotal(scope.row)">
            {{ scope.row.starCoinConsumeTotal }}
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="活动获取累计(酷币)" align="center" prop="starCoinTotal">
        <template scope="scope">
          <el-button type="text"
                     @click="handleStarCoinTotal(scope.row)">
            {{ scope.row.starCoinTotal }}
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="剩余酷币" align="center" prop="starCoin"/>
      <!-- <el-table-column label="删除时间" align="center" prop="deleteTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deleteTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column> -->
      <!-- <el-table-column label="操作人id" align="center" prop="operId" />
      <el-table-column label="操作人" align="center" prop="operPerson" /> -->
      <!-- <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope"> -->
      <!-- <el-button
        size="mini"
        type="text"
        icon="el-icon-edit"
        @click="handleUpdate(scope.row)"
        v-hasPermi="['money:MoneyUserDiamond:edit']"
      >修改</el-button> -->
      <!-- <el-button
        size="mini"
        type="text"
        icon="el-icon-delete"
        @click="handleDelete(scope.row)"
        v-hasPermi="['money:MoneyUserDiamond:remove']"
      >删除</el-button> -->
      <!-- </template>
    </el-table-column> -->
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改用户兔币对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="兔币数" prop="diamondNum">
          <el-input v-model="form.diamondNum" placeholder="请输入兔币数"/>
        </el-form-item>
        <el-form-item label="用户累计充值兔币数" prop="cumulativeDiamondNum">
          <el-input v-model="form.cumulativeDiamondNum" placeholder="请输入用户累计充值兔币数"/>
        </el-form-item>
        <el-form-item label="用户累计消费兔币数" prop="cumulativeMoney">
          <el-input v-model="form.cumulativeMoney" placeholder="请输入用户累计消费兔币数"/>
        </el-form-item>
        <!-- <el-form-item label="删除时间" prop="deleteTime">
          <el-date-picker clearable
            v-model="form.deleteTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择删除时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="操作人id" prop="operId">
          <el-input v-model="form.operId" placeholder="请输入操作人id" />
        </el-form-item>
        <el-form-item label="操作人" prop="operPerson">
          <el-input v-model="form.operPerson" placeholder="请输入操作人" />
        </el-form-item> -->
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
  listMoneyUserDiamond,
  getMoneyUserDiamond,
  delMoneyUserDiamond,
  addMoneyUserDiamond,
  updateMoneyUserDiamond
} from "@/api/money/MoneyUserDiamond";

export default {
  name: "MoneyUserDiamond",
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
      // 用户兔币表格数据
      MoneyUserDiamondList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        diamondNum: null,
        cumulativeDiamondNum: null,
        cumulativeMoney: null,
        deleteTime: null,
        operId: null,
        operPerson: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        diamondNum: [
          {required: true, message: "兔币数不能为空", trigger: "blur"}
        ],
        cumulativeDiamondNum: [
          {required: true, message: "用户累计充值兔币数不能为空", trigger: "blur"}
        ],
        cumulativeMoney: [
          {required: true, message: "用户累计消费兔币数不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /**重定向方法*/
    handleCumulativeDiamondNum(data) {
      //用户充值记录
      this.$router.push({
        path: '/money/MoneyRechargeRecord',
        query: {userId: data.userId}
      }).catch(() => {
      });
    },
    handleAccumulatedGift(data) {
      //用户礼物消费记录
      this.$router.push({
        path: '/money/MoneyUserConsumeRecord',
        query: {userId: data.userId, type: "gift"}
      }).catch(() => {
      });
    },
    handleAccumulatedBox(data) {
      //用户宝箱消费记录
      this.$router.push({
        path: '/money/MoneyUserConsumeRecord',
        query: {userId: data.userId, type: "box"}
      }).catch(() => {
      });
    },
    handleAccumulatedOther(data) {
      //用户其他消费记录
      this.$router.push({
        path: '/money/MoneyUserConsumeRecord',
        query: {userId: data.userId, type: "other"}
      }).catch(() => {
      });
    },
    handleAccumulatedExchange(data) {
      //用户兑换酷币
      this.$router.push({
        path: '/money/MoneyUserConsumeRecord',
        query: {userId: data.userId, type: "exchange"}
      }).catch(() => {
      });
    },
    handleAccumulatedActivity(data) {
      //用户活动消费累计
      this.$router.push({
        path: '/money/coinRecord',
        query: {userId: data.userId}
      }).catch(() => {
      });
    },
    handleStarCoinConsumeTotal(data) {
      //用户活动参与累计
      this.$router.push({
        path: '/money/coinRecord',
        query: {userId: data.userId, type: 1}
      }).catch(() => {
      });
    },
    handleStarCoinTotal(data) {
      //用户活动获得
      this.$router.push({
        path: '/money/coinRecord',
        query: {userId: data.userId, type: 2}
      }).catch(() => {
      });
    },

    /** 查询用户兔币列表 */
    getList() {
      this.loading = true;
      listMoneyUserDiamond(this.queryParams).then(response => {
        this.MoneyUserDiamondList = response.rows;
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
        userId: null,
        nickName: null,
        diamondNum: null,
        cumulativeDiamondNum: null,
        cumulativeMoney: null,
        addTime: null,
        updateTime: null,
        deleteTime: null,
        operId: null,
        operPerson: null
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
      this.title = "添加用户兔币";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getMoneyUserDiamond(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改用户兔币";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMoneyUserDiamond(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMoneyUserDiamond(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除用户兔币编号为"' + ids + '"的数据项？').then(function () {
        return delMoneyUserDiamond(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('money/MoneyUserDiamond/export', {
        ...this.queryParams
      }, `MoneyUserDiamond_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
