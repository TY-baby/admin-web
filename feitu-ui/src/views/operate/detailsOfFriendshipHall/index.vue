<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">

      <el-form-item label="房间id" prop="liveRoomId">
        <el-input
          v-model="queryParams.liveRoomId"
          placeholder="房间id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="厅主id" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="厅主id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="创建时间">
        <el-date-picker
          v-model="dateRange"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          @change="handleChange"
        ></el-date-picker>
      </el-form-item>

      <el-form-item label="上麦主播id" prop="anchorId">
        <el-input
          v-model="queryParams.anchorId"
          placeholder="上麦主播id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>


      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['operate:detailsOfFriendshipHall:export']"
        >导出
        </el-button>
      </el-form-item>

      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-form>

    <!--    <el-row :gutter="10" class="mb8">-->
    <!--      <el-col :span="1.5">-->
    <!--        <el-button-->
    <!--          type="warning"-->
    <!--          plain-->
    <!--          icon="el-icon-download"-->
    <!--          size="mini"-->
    <!--          @click="handleExport"-->
    <!--          v-hasPermi="['operate:detailsOfFriendshipHall:export']"-->
    <!--        >导出-->
    <!--        </el-button>-->
    <!--      </el-col>-->
    <!--      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>-->
    <!--    </el-row>-->

    <el-table v-loading="loading" :data="operateList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="60" align="center"/>

      <el-table-column label="直播间id" align="center" prop="liveRoomId"/>
      <el-table-column label="直播间名" align="center" prop="roomTitle"/>

      <el-table-column label="工会id" align="center" prop="familyId"/>

      <el-table-column label="工会名称" align="center" prop="guildName"/>

      <el-table-column label="厅主id" align="center" prop="userId"/>

      <el-table-column label="交友厅类型" align="center" prop="labelName"/>

      <el-table-column label="开始时间" align="center" prop="startTime"/>

      <el-table-column label="结束时间" align="center" prop="endTime"/>

      <el-table-column label="上麦主播id" align="center" prop="anchorId"/>

      <el-table-column label="昵称" align="center" prop="nickName"/>

      <el-table-column label="主播类型" align="center" prop="anchorType"/>

      <el-table-column label="总流水" align="center" prop="total"/>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改实时数据对话框 -->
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
import {listOperate, delOperate, addOperate, updateOperate} from "@/api/operate/detailsOfFriendshipHall";

export default {
  name: "detailsOfFriendshipHall",
  dicts: ['broadcast_anchor_type'],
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
      //日期分割
      dateRange: [],
      // 实时数据表格数据
      operateList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        /**直播间id*/
        liveRoomId: "",
        /**厅主id*/
        userId: "",
        /**开始时间*/
        startTime: "",
        /**结束时间*/
        endTime: "",
        /** 上麦主播id*/
        anchorId: "",
      },
      // 表单参数
      form: {
        /** 交友厅类型 */
        labelName: "",
        /**直播间id*/
        liveRoomId: "",
        /**厅主id*/
        userId: "",
        /**开始时间*/
        startTime: "",
        /**结束时间*/
        endTime: "",
        /** 上麦主播id*/
        anchorId: "",
        /**主播类型*/
        anchorType: "",
        /**昵称*/
        nickName: "",
        /**总流水*/
        total: "",
        /**工会id*/
        familyId: "",
        /**工会名称*/
        guildName: "",
      },
      // 表单校验
      rules: {}
    };
  },
  created() {
    //接收参数
    if(this.$route.query.roomId){
      this.queryParams.liveRoomId = this.$route.query.roomId
      let date = this.$route.query.time;
      this.queryParams.startTime = date;
      this.queryParams.endTime = date;
      this.dateRange[0] = date;
      this.dateRange[1] = date;
      console.log(this.queryParams)
      listOperate(this.queryParams).then(response => {
        this.operateList = response.rows;
        this.total = response.total;
        this.loading = false;
        this.$route.query.roomId = undefined;
      });
    }else {
      /** 获取当前月的第一天和最后一天显示*/
      let startTime = this.getCurMonthFirstOrLast(0);
      let endTime = this.getCurMonthFirstOrLast(1);
      this.queryParams.startTime = startTime;
      this.queryParams.endTime = endTime;
      this.dateRange[0] = startTime;
      this.dateRange[1] = endTime;
    }

    this.getList();
  },
  methods: {
    /** 时间分割*/
    handleChange() {
      this.queryParams.startTime = this.dateRange[0]
      this.queryParams.endTime = this.dateRange[1]
    },
    /** 时间的第一天和最后一天    type 0 第一天; 1 最后一天;  */
    getCurMonthFirstOrLast(type) {
      let date = new Date;
      let y = date.getFullYear().toString();
      let m = (date.getMonth() + 1).toString().padStart(2, 0);
      let d = (['1', new Date(y, m, 0).getDate(), date.getDate()][type]).toString().padStart(2, 0);
      return [y, m, d].join("-");
    },
    /** 查询实时数据列表 */
    getList() {
      this.loading = true;
      listOperate(this.queryParams).then(response => {
        this.operateList = response.rows;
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
        id: null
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
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateOperate(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addOperate(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除实时数据编号为"' + ids + '"的数据项？').then(function () {
        return delOperate(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('operate/detailsOfFriendshipHall/export', {
        ...this.queryParams
      }, `operate_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
