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
      <el-form-item label="直播间id" prop="liveRoomId">
        <el-input
          v-model="queryParams.liveRoomId"
          placeholder="请输入直播间id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="宝箱id" prop="treasureboxId">
        <el-input
          v-model="queryParams.treasureboxId"
          placeholder="请输入宝箱id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="宝箱价格" prop="treasureboxPrice">
        <el-input
          v-model="queryParams.treasureboxPrice"
          placeholder="请输入宝箱价格(钻石)"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="礼物id" prop="boxgiftId">
        <el-input
          v-model="queryParams.boxgiftId"
          placeholder="请输入宝箱中礼物的id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="礼物名称" prop="giftName">
        <el-input
          v-model="queryParams.giftName"
          placeholder="请输入礼物名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="礼物价格" prop="giftPrice">
        <el-input
          v-model="queryParams.giftPrice"
          placeholder="请输入礼物价格(钻石)"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="抽奖时间" prop="drawTime">
        <el-date-picker clearable
          v-model="queryParams.drawTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择抽奖时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="danger"-->
<!--          plain-->
<!--          icon="el-icon-delete"-->
<!--          size="mini"-->
<!--          :disabled="multiple"-->
<!--          @click="handleDelete"-->
<!--          v-hasPermi="['treasurebox:boxrecord:remove']"-->
<!--        >删除</el-button>-->
<!--      </el-col>-->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['treasurebox:boxrecord:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="boxrecordList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="用户昵称" align="center" prop="sysUserInformation.nickName" />
      <el-table-column label="主播id" align="center" prop="anchorId" />
      <el-table-column label="直播间id" align="center" prop="liveRoomId" />
<!--      <el-table-column label="直播间账号" align="center" prop="liveRoomAccount" />-->
      <el-table-column label="宝箱" align="center" prop="treasurebox.boxName" />
      <el-table-column label="宝箱价格(钻石)" align="center" prop="treasureboxPrice" />
      <el-table-column label="宝箱图片" align="center" prop="boxPic" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.boxPic" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="礼物id" align="center" prop="boxgiftId" />
      <el-table-column label="礼物名称" align="center" prop="giftName" />
      <el-table-column label="礼物图片" align="center" prop="giftPic" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.giftPic" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="礼物价格(钻石)" align="center" prop="giftPrice" />
      <el-table-column label="抽奖时间" align="center" prop="drawTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.drawTime, '{y}-{m}-{d}-{h}:{m}:{s}') }}</span>
        </template>
      </el-table-column>
<!--      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">-->
<!--        <template slot-scope="scope">-->
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-delete"-->
<!--            @click="handleDelete(scope.row)"-->
<!--            v-hasPermi="['treasurebox:boxrecord:remove']"-->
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

    <!-- 添加或修改抽奖记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="用户id(抽奖人)" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入用户id(抽奖人)" />
        </el-form-item>
        <el-form-item label="主播id" prop="anchorId">
          <el-input v-model="form.anchorId" placeholder="请输入主播id" />
        </el-form-item>
        <el-form-item label="直播间id" prop="liveRoomId">
          <el-input v-model="form.liveRoomId" placeholder="请输入直播间id" />
        </el-form-item>
        <el-form-item label="直播间账号" prop="liveRoomAccount">
          <el-input v-model="form.liveRoomAccount" placeholder="请输入直播间账号" />
        </el-form-item>
        <el-form-item label="宝箱id" prop="treasureboxId">
          <el-input v-model="form.treasureboxId" placeholder="请输入宝箱id" />
        </el-form-item>
        <el-form-item label="宝箱价格(钻石)" prop="treasureboxPrice">
          <el-input v-model="form.treasureboxPrice" placeholder="请输入宝箱价格(钻石)" />
        </el-form-item>
        <el-form-item label="宝箱图片" prop="boxPic">
          <image-upload v-model="form.boxPic"/>
        </el-form-item>
        <el-form-item label="宝箱中礼物的id" prop="boxgiftId">
          <el-input v-model="form.boxgiftId" placeholder="请输入宝箱中礼物的id" />
        </el-form-item>
        <el-form-item label="礼物名称" prop="giftName">
          <el-input v-model="form.giftName" placeholder="请输入礼物名称" />
        </el-form-item>
        <el-form-item label="礼物图片" prop="giftPic">
          <image-upload v-model="form.giftPic"/>
        </el-form-item>
        <el-form-item label="礼物价格(钻石)" prop="giftPrice">
          <el-input v-model="form.giftPrice" placeholder="请输入礼物价格(钻石)" />
        </el-form-item>
        <el-form-item label="抽奖时间" prop="drawTime">
          <el-date-picker clearable
            v-model="form.drawTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择抽奖时间">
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
import { listBoxrecord, getBoxrecord, delBoxrecord, addBoxrecord, updateBoxrecord } from "@/api/treasurebox/boxrecord";

export default {
  name: "Boxrecord",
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
      // 抽奖记录表格数据
      boxrecordList: [],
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
        liveRoomAccount: null,
        treasureboxId: null,
        treasureboxPrice: null,
        boxPic: null,
        boxgiftId: null,
        giftName: null,
        giftPic: null,
        giftPrice: null,
        drawTime: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        userId: [
          { required: true, message: "用户id(抽奖人)不能为空", trigger: "blur" }
        ],
        anchorId: [
          { required: true, message: "主播id不能为空", trigger: "blur" }
        ],
        liveRoomId: [
          { required: true, message: "直播间id不能为空", trigger: "blur" }
        ],
        treasureboxId: [
          { required: true, message: "宝箱id不能为空", trigger: "blur" }
        ],
        treasureboxPrice: [
          { required: true, message: "宝箱价格(钻石)不能为空", trigger: "blur" }
        ],
        boxgiftId: [
          { required: true, message: "宝箱中礼物的id不能为空", trigger: "blur" }
        ],
        giftPrice: [
          { required: true, message: "礼物价格(钻石)不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询抽奖记录列表 */
    getList() {
      this.loading = true;
      listBoxrecord(this.queryParams).then(response => {
        this.boxrecordList = response.rows;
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
        liveRoomAccount: null,
        treasureboxId: null,
        treasureboxPrice: null,
        boxPic: null,
        boxgiftId: null,
        giftName: null,
        giftPic: null,
        giftPrice: null,
        drawTime: null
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
      this.title = "添加抽奖记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getBoxrecord(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改抽奖记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateBoxrecord(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addBoxrecord(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除抽奖记录编号为"' + ids + '"的数据项？').then(function() {
        return delBoxrecord(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('treasurebox/boxrecord/export', {
        ...this.queryParams
      }, `boxrecord_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
