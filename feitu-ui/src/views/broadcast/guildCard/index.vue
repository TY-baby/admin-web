<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
     <el-form-item label="创建日期" label-width="160">
        <div class="block">
          <el-date-picker
            v-model="dateRange"
            type="datetimerange"
            value-format="yyyy-MM-dd"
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

<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="warning"-->
<!--          plain-->
<!--          icon="el-icon-download"-->
<!--          size="mini"-->
<!--          @click="handleExport"-->
<!--          v-hasPermi="['broadcast:guildCard:export']"-->
<!--        >导出</el-button>-->
<!--      </el-col>-->
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="guildCardList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="公会ID" align="center" prop="guildId" />
      <el-table-column label="公会名称" align="center" prop="guildName" />
      <el-table-column label="卡片标题" align="center" prop="cardName" />
      <el-table-column label="卡片生效日期" align="center" width="175px">
        <template slot-scope="scope">
          {{ scope.row.effectiveDateStart }}~{{ scope.row.effectiveDateEnd }}
        </template>
      </el-table-column>
      <el-table-column label="卡片生效时段" align="center" width="175px">
        <template slot-scope="scope">
          {{ scope.row.effectiveTimeStart }}~{{ scope.row.effectiveTimeEnd }}
        </template>
      </el-table-column>
      <el-table-column label="卡片总数" align="center" prop="cardTotal" />
      <el-table-column label="卡片使用数" align="center" prop="cardSed" />
      <el-table-column label="卡片剩余数" align="center" >
        <template slot-scope="scope">
          {{ scope.row.cardTotal-scope.row.cardSed}}
        </template>
      </el-table-column>
      <el-table-column label="每张卡片时长" align="center" prop="cardAgeing" />
      <el-table-column label="操作" align="center" v-if="checkPermi(['broadcast:guildCard:push'])" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            type="success"
            size="small"
            @click="pushPopular(scope.row)"
            v-hasPermi="['broadcast:guildCard:push']"
          >推热门</el-button>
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
import { listGuildCard } from "@/api/broadcast/guildCard";
import { checkPermi, checkRole } from "@/utils/permission"; // 权限判断函数

export default {
  name: "GuildCard",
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
      // 公会热门卡关联表格数据
      guildCardList: [],
      dateRange: [],

      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        cardId: null,
        guildId: null,
        cardTotal: null,
        cardSed: null,
        cardAccess: null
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
    checkPermi,
    /** 查询公会热门卡关联列表 */
    getList() {
      this.loading = true;
      listGuildCard(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.guildCardList = response.rows;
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
        guildCardId: null,
        cardId: null,
        guildId: null,
        cardTotal: null,
        cardSed: null,
        createTime: null,
        createBy: null,
        cardAccess: null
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
      this.dateRange=[];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.guildCardId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },

    /** 推热门 */
    pushPopular(row) {
      this.reset();
      this.loading = true;
        this.$router.push({ path:'/broadcast/monitor'});
      this.loading = false;
      },



  }
};
</script>
