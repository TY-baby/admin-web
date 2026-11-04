<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="用户ID" prop="userId">
        <el-input
          v-model="queryParams.id"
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
      <el-form-item label="花费金额" prop="consumption">
        <el-input
          v-model="queryParams.consumption"
          placeholder="请输入花费金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="选择牌面" prop="positionSelected">
        <el-input
          v-model="queryParams.positionSelected"
          placeholder="请输入选择牌面"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="选择数量" prop="chooseNum">
        <el-input
          v-model="queryParams.chooseNum"
          placeholder="请输入选择数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收益倍数" prop="earningsNum">
        <el-input
          v-model="queryParams.earningsNum"
          placeholder="请输入收益倍数"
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
          v-hasPermi="['treasurebox:magicrecord:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="magicrecordList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="用户ID" align="center" prop="userId" />
      <el-table-column label="昵称" align="center" prop="sysUserInformation.nickName" />
      <el-table-column label="主播ID" align="center" prop="anchorId" />
      <el-table-column label="房间ID" align="center" prop="liveRoomId" />
      <el-table-column label="花费金额" align="center" prop="consumption" />
      <el-table-column label="中奖牌面" align="center" prop="nowPlace" />
      <el-table-column label="选择牌面" align="center" prop="positionSelected" />
      <el-table-column label="选择数量" align="center" prop="chooseNum" />
<!--      <el-table-column label="统计概率" align="center" prop="probabilityNum" />-->
      <el-table-column label="统计概率" align="center" prop="probabilityNum">
        <template slot-scope="scope">
          <span>{{ scope.row.probabilityNum / 10 }}%</span>
        </template>
      </el-table-column>
      <el-table-column label="收益倍数" align="center" prop="earningsNum" />
      <el-table-column label="抽奖时间" align="center" prop="writeMoment" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.writeMoment, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="酷币奖金" align="center" prop="prizeCurrency" />
      <el-table-column label="奖品类型" align="center" prop="type">
        <template slot-scope="scope">
          <span v-if="scope.row.type==null" style="color: #FEC171">气泡</span>
          <span v-else-if="scope.row.type==0" style="color: #11e4d3">酷币+气泡</span>
        </template>
      </el-table-column>
      <el-table-column label="是否中奖" align="center" prop="winner">
        <template slot-scope="scope">
          <span v-if="scope.row.winner==1" style="color: #FEC171">中奖</span>
          <span v-else-if="scope.row.winner==0"style="color: #2c3e50">未中奖</span>
        </template>
      </el-table-column>
<!--      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">-->
<!--        <template slot-scope="scope">-->
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-edit"-->
<!--            @click="handleUpdate(scope.row)"-->
<!--            v-hasPermi="['treasurebox:magicrecord:edit']"-->
<!--          >修改</el-button>-->
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-delete"-->
<!--            @click="handleDelete(scope.row)"-->
<!--            v-hasPermi="['treasurebox:magicrecord:remove']"-->
<!--          >删除</el-button>-->
<!--        </template>-->
<!--      </el-table-column>-->
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改魔法学院玩法抽奖记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="用户id" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入用户id" />
        </el-form-item>
        <el-form-item label="主播id" prop="anchorId">
          <el-input v-model="form.anchorId" placeholder="请输入主播id" />
        </el-form-item>
        <el-form-item label="房间id" prop="liveRoomId">
          <el-input v-model="form.liveRoomId" placeholder="请输入房间id" />
        </el-form-item>
        <el-form-item label="花费金额" prop="consumption">
          <el-input v-model="form.consumption" placeholder="请输入花费金额" />
        </el-form-item>
        <el-form-item label="玩家选择的位置" prop="positionSelected">
          <el-input v-model="form.positionSelected" placeholder="请输入玩家选择的位置" />
        </el-form-item>
        <el-form-item label="此次游戏选择的数量" prop="chooseNum">
          <el-input v-model="form.chooseNum" placeholder="请输入此次游戏选择的数量" />
        </el-form-item>
        <el-form-item label="此次游戏累计概率" prop="probabilityNum">
          <el-input v-model="form.probabilityNum" placeholder="请输入此次游戏累计概率" />
        </el-form-item>
        <el-form-item label="收益倍数" prop="earningsNum">
          <el-input v-model="form.earningsNum" placeholder="请输入收益倍数" />
        </el-form-item>
        <el-form-item label="抽奖时间" prop="writeMoment">
          <el-date-picker clearable
            v-model="form.writeMoment"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择抽奖时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="酷币(奖励)" prop="prizeCurrency">
          <image-upload v-model="form.prizeCurrency"/>
        </el-form-item>
        <el-form-item label="气泡(奖励)" prop="bubble">
          <el-input v-model="form.bubble" placeholder="请输入气泡(奖励)" />
        </el-form-item>
        <el-form-item label="是否中奖" prop="winner">
          <el-input v-model="form.winner" placeholder="请输入是否中奖" />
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
import { listMagicrecord, getMagicrecord, delMagicrecord, addMagicrecord, updateMagicrecord } from "@/api/treasurebox/magicrecord";

export default {
  name: "Magicrecord",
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
      // 魔法学院玩法抽奖记录表格数据
      magicrecordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        anchorId: null,
        liveRoomId: null,
        consumption: null,
        positionSelected: null,
        chooseNum: null,
        probabilityNum: null,
        earningsNum: null,
        writeMoment: null,
        prizeCurrency: null,
        bubble: null,
        type: null,
        winner: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        userId: [
          { required: true, message: "用户id(参与人)不能为空", trigger: "blur" }
        ],
        anchorId: [
          { required: true, message: "主播id不能为空", trigger: "blur" }
        ],
        liveRoomId: [
          { required: true, message: "房间id不能为空", trigger: "blur" }
        ],
        type: [
          { required: true, message: "奖品类型，0：酷币，1：气泡不能为空", trigger: "change" }
        ],
        winner: [
          { required: true, message: "是否中奖，0：没中奖，1：中奖不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询魔法学院玩法抽奖记录列表 */
    getList() {
      this.loading = true;
      listMagicrecord(this.queryParams).then(response => {
        this.magicrecordList = response.rows;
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
        anchorId: null,
        liveRoomId: null,
        consumption: null,
        positionSelected: null,
        chooseNum: null,
        probabilityNum: null,
        earningsNum: null,
        writeMoment: null,
        prizeCurrency: null,
        bubble: null,
        type: null,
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
      this.title = "添加魔法学院玩法抽奖记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getMagicrecord(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改魔法学院玩法抽奖记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMagicrecord(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMagicrecord(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除魔法学院玩法抽奖记录编号为"' + ids + '"的数据项？').then(function() {
        return delMagicrecord(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('treasurebox/magicrecord/export', {
        ...this.queryParams
      }, `magicrecord_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
