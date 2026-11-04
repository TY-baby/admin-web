<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="主播id" prop="anchorId">
        <el-input
          v-model="queryParams.anchorId"
          placeholder="请输入主播id"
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
          v-hasPermi="['money:MoneyAnchorBean:add']"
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
          v-hasPermi="['money:MoneyAnchorBean:edit']"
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
          v-hasPermi="['money:MoneyAnchorBean:remove']"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['money:MoneyAnchorBean:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="MoneyAnchorBeanList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="id" align="center" prop="id" /> -->
      <el-table-column label="主播id" align="center" prop="anchorId" />
      <el-table-column label="昵称" align="center" prop="nickName" />
      <el-table-column label="可提现收益" align="center" prop="anchorBean" />
      <el-table-column label="不可提现收益" align="center" prop="anchorBeanLock" />
      <el-table-column label="兔币礼物收益" align="center" prop="rabbitCoinGift" />
      <el-table-column label="兔币宝箱收益" align="center" prop="rabbitCoinBox" />
      <el-table-column label="酷币礼物收益" align="center" prop="kuCoinGift" />
      <el-table-column label="酷币宝箱收益" align="center" prop="kuCoinBox" />
      <el-table-column label="背包收益" align="center" prop="knapsack" />
      <el-table-column label="累计收益" align="center" prop="cumulativeBeanNum">
        <template scope="scope">
          <el-button type="text" @click="handlePlay(scope.row)" v-hasPermi="['money:MoneyAnchorBeanRecord:list']">{{scope.row.cumulativeBeanNum}}</el-button>
        </template>
      </el-table-column>
      <el-table-column label="本日提现统计（元）" align="center" prop="dayAccumulate"/>
      <el-table-column label="累计提现统计（元）" align="center" prop="accumulate"/>
      <el-table-column label="创建时间" align="center" prop="addTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.addTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <!-- <el-table-column label="状态" align="center" prop="status" /> -->
      <!-- <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope"> -->
          <!-- <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['money:MoneyAnchorBean:edit']"
          >修改</el-button> -->
          <!-- <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['money:MoneyAnchorBean:remove']"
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

<!--    <el-dialog :title="anchorTitle" :visible.sync="anchorOpen" width="500px" append-to-body>-->
<!--      <el-table v-loading="anchorLoading" :data="MoneyAnchorBeanRecordList">-->
<!--        <el-table-column label="收益" align="center" prop="amount" />-->
<!--        <el-table-column label="房间ID" align="center" prop="liveRoomId" />-->
<!--        <el-table-column label="订单ID" align="center" prop="orderId" />-->
<!--        <el-table-column label="时间" align="center" prop="time" />-->
<!--        <el-table-column label="提现类型" align="center" prop="mode" >-->
<!--          <template scope="scope">-->
<!--            <span v-if="scope.row.mode == 0">自提</span>-->
<!--            <span v-if="scope.row.mode == 1">结算</span>-->
<!--          </template>-->
<!--        </el-table-column>-->
<!--        <el-table-column label="收礼类型" align="center" prop="type" >-->
<!--          <template scope="scope">-->
<!--            <span v-if="scope.row.type == 0">送礼</span>-->
<!--            <span v-if="scope.row.type == 1">提现</span>-->
<!--            <span v-if="scope.row.type == 2">奖励</span>-->
<!--            <span v-if="scope.row.type == 3">厅主抽成</span>-->
<!--            <span v-if="scope.row.type == 4">会长抽成</span>-->
<!--          </template>-->
<!--        </el-table-column>-->
<!--      </el-table>-->
<!--      <pagination-->
<!--        v-show="anchorTotal>0"-->
<!--        :total="anchorTotal"-->
<!--        :page.sync="queryAnchor.pageNum"-->
<!--        :limit.sync="queryAnchor.pageSize"-->
<!--        @pagination="anchorRecord()"-->
<!--      />-->
<!--    </el-dialog>-->
    <!-- 添加或修改主播收益对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="主播id" prop="anchorId">
          <el-input v-model="form.anchorId" placeholder="请输入主播id" />
        </el-form-item>
        <el-form-item label="主播收益" prop="anchorBean">
          <el-input v-model="form.anchorBean" placeholder="请输入主播收益" />
        </el-form-item>
        <el-form-item label="主播收益" prop="anchorBeanLock">
          <el-input v-model="form.anchorBeanLock" placeholder="请输入主播收益" />
        </el-form-item>
        <el-form-item label="累计胡萝卜" prop="cumulativeBeanNum">
          <el-input v-model="form.cumulativeBeanNum" placeholder="请输入累计胡萝卜" />
        </el-form-item>
        <el-form-item label="创建时间" prop="addTime">
          <el-date-picker clearable
            v-model="form.addTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择创建时间">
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
import {
  listMoneyAnchorBean,
  getMoneyAnchorBean,
  delMoneyAnchorBean,
  addMoneyAnchorBean,
  updateMoneyAnchorBean,
  listMoneyAnchorBeanLog
} from "@/api/money/MoneyAnchorBean";

export default {
  name: "MoneyAnchorBean",
  data() {
    return {
      createDate: [],
      pickerOptions: {
        disabledDate(time) {
          return time.getTime() > Date.now()
        }
      },
      // 遮罩层
      loading: true,
      anchorLoading: true,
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
      anchorTotal:0,
      // 主播收益表格数据
      MoneyAnchorBeanList: [],
      MoneyAnchorBeanRecordList:[],
      // 弹出层标题
      title: "",
      anchorTitle:"",
      // 是否显示弹出层
      open: false,
      anchorOpen:false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        anchorId: null,
        anchorBean: null,
        anchorBeanLock: null,
        cumulativeBeanNum: null,
        addTime: null,
        status: null
      },
      queryAnchor: {
        pageNum: 1,
        pageSize: 10,
        anchorId: null,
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
    anchorRecord(){
      this.anchorLoading = true;
      listMoneyAnchorBeanLog(this.queryAnchor).then(res=>{
        console.log(res);
        this.MoneyAnchorBeanRecordList = res.rows;
        this.anchorTotal = res.total;
        this.anchorLoading = false;
      })
    },
    handlePlay(row){
      // this.anchorTitle = "主播:"+row.anchorId;
      // this.anchorOpen = true;
      console.log(row.anchorId)
      this.$router.push({
        path: '/money/BeanRecord',
        query: {anchorId: row.anchorId}
      }).catch(() => {
      });
      /**
       * 查询明细
       */
      // this.queryAnchor.anchorId = row.anchorId;
      // this.anchorRecord();
    },
    /** 查询主播收益列表 */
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
      listMoneyAnchorBean(this.queryParams).then(response => {
        console.log(response.rows)
        this.MoneyAnchorBeanList = response.rows;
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
        anchorId: null,
        nickName:null,
        anchorBean: null,
        anchorBeanLock: null,
        cumulativeBeanNum: null,
        cumulativeMoney: null,
        addTime: null,
        status: null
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
      this.createDate = '';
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
      this.title = "添加主播收益";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getMoneyAnchorBean(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改主播收益";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMoneyAnchorBean(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMoneyAnchorBean(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除主播收益编号为"' + ids + '"的数据项？').then(function() {
        return delMoneyAnchorBean(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('money/MoneyAnchorBean/export', {
        ...this.queryParams
      }, `MoneyAnchorBean_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
