<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="120px">

      <el-form-item label="正在直播人数：">
        <span style="color: dodgerblue; font-size: 24px">{{ total }}</span>
      </el-form-item>


      <el-form-item label="房间ID" prop="roomId">
        <el-input
          v-model="queryParams.roomId"
          placeholder="请输入房间ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <!--      <el-form-item label="经纪人" prop="roomId">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.roomId"-->
      <!--          placeholder="请输入经纪人"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>
    <el-row :gutter="10" class="mb8">
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>
    <div v-loading="loading" class="table">
      <div v-for="(room, index) in roomList" class="table-li image-container">
        <el-image class="image-container" style="width: 100%; height: 278px;border-radius: 10px 10px 0 0"
                  :src="room.roomCover">
        </el-image>
        <div class="li-txt" style="font-size: 16px">{{ room.roomTitle }}</div>
        <div class="li-txt">{{ room.roomId }}</div>
        <div class="li-txt" style="margin-top: 10px">兔币：{{ room.map.total }}</div>
        <div class="li-txt">时长：{{ room.map.start_time }}</div>
        <!--        <div class="li-txt">地区：{{ room.roomId }}</div>-->
        <div class="li-txt" style="margin-top: 10px">
          <el-button type="primary"
                     @click="plusMonitor(room)"
                     :disabled="!checkPermi(['broadcast:monitor:push']) || room.roomActive=='1'"
          >{{room.roomActive=='1'?'热门房间':'推送热门'}}
          </el-button>
          <!--          <el-button @click="cancel">推同城</el-button>-->
        </div>
      </div>
      <div class="table-li" style="border:none"></div>
      <div class="table-li" style="border:none"></div>
      <div class="table-li" style="border:none"></div>
    </div>


    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />
    <!-- 添加或修改提示语对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">

        <el-form-item label="房间标题" prop="roomTitle">
          <el-input v-model="form.roomTitle" disabled placeholder="请输入主播ID"/>
        </el-form-item>

        <el-form-item label="热门卡" prop="cardId">
          <el-select v-model="form.broadcasrCard" placeholder="请选择热门卡">
            <el-option
              v-for="card in cardList"
              :key="card.guildCardId"
              :label="card.cardName"
              :value="card"
            ></el-option>
          </el-select>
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
import {listMobiter, usingCard} from "@/api/broadcast/monitor";
import {getCardList} from "@/api/broadcast/guildCard";
import Cookies from "js-cookie";
import {checkPermi, checkRole} from "@/utils/permission"; // 权限判断函数

export default {
  name: "Room",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 遮罩层
      loadingMember: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      roomList: null,
      cardList: null,

      // 总条数
      total: 0,
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,

      dateRange: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roomId: null,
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
    checkPermi,
    /** 查询房间（直播间）列表 */
    getList() {
      this.loading = true;
      listMobiter(this.queryParams).then(response => {
        this.roomList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
      this.cardList = [];
    },
    // 表单重置
    reset() {
      this.form = {};
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    /** 重置按钮操作 */
    resetMemberQuery() {
      this.resetForm("queryMemberForm");
      this.handleMemberQuery();
    },
    /** 推热门 */
    plusMonitor(row) {
      this.reset();
      const guildId = row.guildId
      console.log(row)
      if (guildId == null) {
        this.$message.error('无权操作');
      } else {
        getCardList(guildId).then(response => {
          this.cardList = response.rows;
          this.open = true;
          this.form.roomTitle = row.roomTitle
          this.form.roomId = row.roomId
          this.form.guildId = guildId
          this.title = "热门卡选择";
        });
      }
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        this.form.cardId = this.form.broadcasrCard.cardId
        this.form.guildCardId = this.form.broadcasrCard.guildCardId
        if (valid) {
          // this.loading = true;
          usingCard(this.form).then(response => {
            this.open = false;
            // this.loading = false;
            this.cardList = [];
            this.$modal.msgSuccess("推送成功");
            this.getList();
          });

        }
      });
    },

  }
};
</script>
<style>

.table {
  width: 100%;
  height: auto;
  display: flex;
  justify-content: space-between;
  flex-wrap: wrap;
}

.table-li {
  width: 252px;
  border: 2px solid #CCC;
  border-radius: 10px;
  padding-bottom: 20px;
  margin-right: 20px;
  margin-bottom: 20px;
}

.li-txt {
  padding-left: 10px;
  font-size: 14px;
}

.image-container {
  position: relative;

  display: inline-block;
}

.image-container::after {
  content: "";
  position: absolute;
  bottom: 10px; /* 调整小图标的底部距离 */
  right: 10px; /* 调整小图标的右部距离 */
  width: 20px; /* 调整小图标的宽度 */
  height: 20px; /* 调整小图标的高度 */
  background-image: url('/feitu-ui/src/assets/images/profile.jpg');
  background-repeat: no-repeat;
  background-size: cover;
}

</style>
