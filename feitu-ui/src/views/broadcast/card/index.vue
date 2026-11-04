<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="热门卡名" prop="cardName">
        <el-input
          v-model="queryParams.cardName"
          placeholder="请输入热门卡名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="卡片使用场景" prop="cardScene">
        <el-select v-model="queryParams.cardScene" placeholder="请选择卡片使用场景" clearable>
          <el-option
            v-for="dict in dict.type.card_usage_scenarios"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['broadcast:card:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['broadcast:card:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['broadcast:card:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['broadcast:card:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="cardList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="热门卡标题" align="center" prop="cardName"/>
      <el-table-column label="价值" align="center" prop="cardPrice"/>
      <el-table-column label="卡片使用场景" align="center" prop="cardScene">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.card_usage_scenarios" :value="scope.row.cardScene"/>
        </template>
      </el-table-column>
      <el-table-column label="每张卡片时长" align="center" prop="cardAgeing"/>
      <el-table-column label="卡片生效日期" align="center" width="175px">
        <template slot-scope="scope">
          {{ scope.row.effectiveDateStart }}~{{ scope.row.effectiveDateEnd }}
        </template>
      </el-table-column>

      <el-table-column label="卡片生效时段" align="center">
        <template slot-scope="scope">
          {{ scope.row.effectiveTimeStart }}~{{ scope.row.effectiveTimeEnd }}
        </template>
      </el-table-column>

      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleGive(scope.row)"
            v-hasPermi="['broadcast:card:give']"
          >赠送
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['broadcast:card:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['broadcast:card:remove']"
          >删除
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

    <!-- 添加或修改热门卡对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
        <el-form ref="form" :model="form" :rules="rules" label-width="120px">

          <div v-if="displaystatus==1">
            <el-form-item label="热门卡标题" prop="cardName">
              <el-input v-model="form.cardName" style="width:350px" placeholder="请输入热门卡名"/>
            </el-form-item>

            <el-form-item label="卡片使用场景" prop="cardScene">
              <el-select v-model="form.cardScene"style="width:350px" disabled placeholder="请选择卡片使用场景">
                <el-option
                  v-for="dict in dict.type.card_usage_scenarios"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>

            <el-form-item label="时效(分)" prop="cardAgeing">
              <el-input-number v-model="form.cardAgeing" :step="1" style="width:350px" controls-position="right" :min="1"/>

            </el-form-item>
            <el-form-item label="价值(元)" prop="cardPrice">
              <el-input-number v-model="form.cardPrice" :step="1" style="width:350px" controls-position="right" :min="1"/>
            </el-form-item>

            <el-form-item label="生效日期" prop="dateRange">
              <div class="block" width="100px">
                <el-date-picker
                  v-model="form.dateRange"
                  type="daterange"
                  :picker-options="pickerOptions"
                  value-format="yyyy-MM-dd"
                  unlink-panels
                  range-separator="至"
                  start-placeholder="开始日期"
                  end-placeholder="结束日期"
                  align="right"
                />
               </div>
            </el-form-item>

            <el-form-item label="生效时段"  prop="timeRange">
              <div class="block" width="100px">
                <el-time-picker
                  is-range
                  v-model="form.timeRange"
                  value-format="HH:mm:ss"
                  range-separator="至"
                  start-placeholder="开始日期"
                  end-placeholder="结束日期"
                  align="right"
                />
              </div>
            </el-form-item>
          </div>

          <div v-if="displaystatus==2">
            <el-form-item label="热门卡标题" prop="cardName">
              <el-input v-model="form.cardName"   style="width:350px" disabled/>
            </el-form-item>
            <el-form-item label="公会ID" prop="guildId">
              <el-input-number   controls-position="right"  style="width:350px"   v-model="form.guildId" :min="1" />
            </el-form-item>
            <el-form-item label="数量" prop="cardTotal">
              <el-input-number   controls-position="right"  style="width:350px"   v-model="form.cardTotal" :min="1"/>
            </el-form-item>
          </div>

        </el-form>


      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listCard, getCard, delCard, addCard, updateCard} from "@/api/broadcast/card";
import {addGuildCard} from '@/api/broadcast/guildCard'
export default {
  name: "Card",
  dicts: ['card_usage_scenarios'],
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
      // 热门卡表格数据
      cardList: [],
      displaystatus: 0,
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 处理时间,不允许超过当前时间段
      pickerOptions: {
        disabledDate(time) {
          var date = new Date();
          date.setDate(date.getDate() - 1)
          return time.getTime() < date;
        }
      },

      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        cardName: null,
        cardScene: null,
      },
      // 表单参数
      form: {
        dateRange: [],
        timeRange: []
      },
      // 表单校验
      rules: {
        cardName: [{required: true, message: "请输入热门卡标题", trigger: "blur"}],
        cardAgeing: [{required: true, message: "请设置时效", trigger: "blur"}],
        cardPrice: [{required: true, message: "请设置价格", trigger: "blur"}],
        cardScene: [{required: true, message: "请选择卡片类型", trigger: "blur"}],
        dateRange: [{type: 'array', required: true, message: "选择生效日期范围", trigger: "blur"}],
        timeRange: [{required: true, message: "选择生效时段范围", trigger: "blur", type: 'array'}],
        cardTotal: [{required: true, message: "请输入赠送张数", trigger: "blur", type: 'number'}],
        guildId: [{required: true, message: "请输入公会ID", trigger: "blur", type: 'number'}],
      },
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询热门卡列表 */
    getList() {
      this.loading = true;
      listCard(this.queryParams).then(response => {
        this.cardList = response.rows;
        console.log(this.cardList)
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      sleep(100).then(() => {
        this.reset()
      })
    },

    // 表单重置
    reset() {
      this.form = {
        cardId: null,
        cardName: null,
        cardNumber: null,
        cardAgeing: 30,
        createTime: null,
        cardPrice: null,
        createBy: null,
        effectiveDateStart: null,
        effectiveDateEnd: null,
        effectiveTimeStart: null,
        effectiveTimeEnd: null,
        cardScene: null,
        dateRange: [],
        timeRange: ["08:00:00", "20:00:00"],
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
      this.ids = selection.map(item => item.cardId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.form.cardScene = '1';
      this.displaystatus = 1;
      this.open = true;
      this.title = "添加热门卡";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const cardId = row.cardId || this.ids
      getCard(cardId).then(response => {
        this.form = response.data;
        this.timeConversionTool()
        this.displaystatus = 1;
        this.open = true;
        this.title = "修改热门卡";
      });
    },
    /** 赠送记录 */
    handleRecord(row) {
      this.reset();
      const cardId = row.cardId || this.ids
      getCard(cardId).then(response => {
        this.form = response.data;
        this.timeConversionTool()
        this.displaystatus = 1;
        this.open = true;
        this.title = "修改热门卡";
      });
    },

    /** 赠送按钮操作 */
    handleGive(row) {
      this.reset();
      this.form.cardId= row.cardId;
      this.form.cardName= row.cardName;
      this.form.cardTotal= 1;
      this.displaystatus = 2;
      this.open = true;
      this.title = "赠送卡片";
    },

    /** 时间转换工具 */
    timeConversionTool() {
      var effectiveDateStart = this.form.effectiveDateStart.replace(/-/g, "/");
      var effectiveDateEnd = this.form.effectiveDateEnd.replace(/-/g, "/");
      var effectiveTimeStart = this.form.effectiveTimeStart
      var effectiveTimeEnd = this.form.effectiveTimeEnd
      if (this.form.effectiveDateStart != "" && this.form.effectiveDateStart != null && this.form.effectiveDateEnd != "" && this.form.effectiveDateEnd != null)
        this.$set(this.form, "dateRange", [new Date(effectiveDateStart), new Date(effectiveDateEnd)]);
      if (this.form.effectiveTimeStart != "" && this.form.effectiveTimeStart != null && this.form.effectiveTimeEnd != "" && this.form.effectiveTimeEnd != null)
        this.$set(this.form, "timeRange", [effectiveTimeStart, effectiveTimeEnd]);

    },

    /** 提交按钮 */
    submitForm() {
      this.form.effectiveDateStart = this.form.dateRange[0];
      this.form.effectiveDateEnd = this.form.dateRange[1];
      this.form.effectiveTimeStart = this.form.timeRange[0];
      this.form.effectiveTimeEnd = this.form.timeRange[1];
      console.log(this.form)
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.cardId != null && this.displaystatus==1) {
            updateCard(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else if (this.displaystatus==2){
            addGuildCard(this.form).then(response => {
              this.$modal.msgSuccess("赠送成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCard(this.form).then(response => {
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
      const cardIds = row.cardId || this.ids;
      this.$modal.confirm('是否确认删除热门卡编号为"' + cardIds + '"的数据项？').then(function () {
        return delCard(cardIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('broadcast/card/export', {
        ...this.queryParams
      }, `card_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
