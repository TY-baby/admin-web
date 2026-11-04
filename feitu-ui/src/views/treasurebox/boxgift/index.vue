<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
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
          placeholder="请输入礼物价格"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
<!--      <el-form-item label="中将概率" prop="probability">-->
<!--        <el-input-->
<!--          v-model="queryParams.probability"-->
<!--          placeholder="请输入中将概率"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
      <el-form-item label="添加时间" prop="addTime">
        <el-date-picker clearable
                        v-model="queryParams.addTime"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择添加时间">
        </el-date-picker>
      </el-form-item>
<!--      <el-form-item label="数量占比" prop="proportion">-->
<!--        <el-input-->
<!--          v-model="queryParams.proportion"-->
<!--          placeholder="请输入数量占比"-->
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
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['treasurebox:boxgift:add']"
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
          @click="handleUpdate()"
          v-hasPermi="['treasurebox:boxgift:edit']"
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
          v-hasPermi="['treasurebox:boxgift:remove']"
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
          v-hasPermi="['treasurebox:boxgift:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="boxgiftList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="宝箱等级" align="center" prop="treasureboxLevel">
        <template slot-scope="scope">
          <span v-if="scope.row.treasurebox.treasureboxLevel==0" style="color: #5a5e66">星辰</span>
          <span v-else-if="scope.row.treasurebox.treasureboxLevel==1" style="color: #ffba00">星光</span>
          <span v-else-if="scope.row.treasurebox.treasureboxLevel==2" style="color: #ff4949">星愿</span>
        </template>
      </el-table-column>
      <el-table-column label="礼物名称" align="center" prop="giftGift.giftName"/>
      <el-table-column label="礼物图片" align="center" prop="giftGift.giftLittlePicture" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.giftGift.giftLittlePicture" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="礼物价格" align="center" prop="giftGift.giftDiamond"/>
      <el-table-column label="配比" align="center" prop="probability"/>
      <el-table-column label="初始占比" align="center" prop="proportion">
        <template slot-scope="scope">
          {{ scope.row.proportion + '份' }}
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['treasurebox:boxgift:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['treasurebox:boxgift:remove']"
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

    <!-- 添加或修改宝箱礼物对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="宝箱等级" prop="treasureboxId">
          <el-select v-model="form.treasureboxId" placeholder="请选择宝箱等级">
            <el-option
              v-for="item in boxs"
              :label="getBoxLabel(item.treasureboxLevel)"
              :value="item.id"
              :key="item.id"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="礼物" prop="giftId">
          <el-select v-model="form.giftId" placeholder="请选择礼物">
            <el-option
              v-for="item in gifts"
              :value="item.id"
              :key="item.id"
              :label="item.giftName">
              <span style="float: left">{{ item.giftName }}</span>
              <span style="float: right; color: #8492a6; font-size: 13px">{{ item.giftDiamond }}钻石</span>
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="中将概率" prop="probability">
          <el-input v-model="form.probability" placeholder="请输入中将概率"/>
        </el-form-item>
        <el-form-item label="数量占比" prop="proportion">
          <el-input v-model="form.proportion" placeholder="请输入数量占比"/>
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
  listBoxgift,
  getBoxgift,
  delBoxgift,
  addBoxgift,
  updateBoxgift,
  giftlist, getgiftId,getgiftListByMiddle,getGiftsList
} from "@/api/treasurebox/boxgift";
import {listTreasurebox} from "@/api/treasurebox/treasurebox";
import axios from "axios";

export default {
  name: "Boxgift",
  data() {
    return {
      tempBox: [],
      gifts: [],
      // 宝箱
      boxs: [
        {id: 6, treasureboxLevel: 0},
        {id: 7, treasureboxLevel: 1},
        {id: 8, treasureboxLevel: 2}
      ],
      // 遮罩层
      loading: true,
      treasurebox: [],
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
      // 宝箱礼物表格数据
      boxgiftList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        treasurebox: null,
        pageNum: 1,
        pageSize: 10,
        giftId: null,
        giftName: null,
        // giftPic: null,
        giftPrice: null,
        probability: null,
        addTime: null,
        proportion: null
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
    getBoxLabel(treasureboxLevel) {
      if (treasureboxLevel === 0) {
        return '星辰';
      } else if (treasureboxLevel === 1) {
        return '星光';
      } else if (treasureboxLevel === 2) {
        return '星愿';
      }
    },
    getBoxs() {
      getgiftListByMiddle(this.form).then(res => {
        this.boxs = res.rows;
      })
    },
    /** 查询宝箱礼物列表 */
    getList() {
      this.loading = true;
      listBoxgift(this.queryParams).then(response => {
        this.boxgiftList = response.rows;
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
        giftId: null,
        probability: null,
        addTime: null,
        proportion: null,
        giftName: '',
        treasurebox: null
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
      this.title = "添加宝箱礼物";
      this.getGifts();
      this.getBoxs()
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      this.getGifts();
      this.getBoxs();
      this.tempBox = row
      getgiftId(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改宝箱礼物";
      }).catch(res => {
        console.log(res)
      })
    },
    /** 提交按钮 */
    submitForm(row) {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null && this.form.giftId != null) {
            updateBoxgift(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addBoxgift(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除宝箱礼物编号为"' + ids + '"的数据项？').then(function () {
        return delBoxgift(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('treasurebox/boxgift/export', {
        ...this.queryParams
      }, `boxgift_${new Date().getTime()}.xlsx`)
    },
    getGifts() {
      getGiftsList().then(res => {
        this.gifts = res.rows
      })
    },
  },
};
</script>
