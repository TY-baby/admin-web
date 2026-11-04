<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="宝箱等级" prop="treasureboxLevel">
        <el-input
          v-model="queryParams.treasureboxLevel"
          placeholder="请输入宝箱等级"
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
      <el-form-item label="添加时间" prop="buyTime">
        <el-date-picker clearable
                        v-model="queryParams.buyTime"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择添加时间">
        </el-date-picker>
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
          v-hasPermi="['treasurebox:treasurebox:add']"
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
          v-hasPermi="['treasurebox:treasurebox:edit']"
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
          v-hasPermi="['treasurebox:treasurebox:remove']"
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
          v-hasPermi="['treasurebox:treasurebox:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="treasureboxList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="宝箱等级" align="center" prop="treasureboxLevel">
        <template slot-scope="scope">
          <span v-if="scope.row.treasureboxLevel==0" style="color: #5a5e66">星辰</span>
          <span v-else-if="scope.row.treasureboxLevel==1" style="color: #ffba00">星光</span>
          <span v-else-if="scope.row.treasureboxLevel==2" style="color: #ff4949">星愿</span>
        </template>
      </el-table-column>
      <el-table-column label="宝箱图片" align="center" prop="boxPic" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.boxPic" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="宝箱价格(钻石)" align="center" prop="treasureboxPrice"/>
      <el-table-column label="添加时间" align="center" prop="buyTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.buyTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="stateType">
        <template slot-scope="scope">
          <span v-if="scope.row.stateType==0" style="color: #5a5e66">禁用</span>
          <span v-else-if="scope.row.stateType==1" style="color: #ffba00">启用</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleInitialize(scope.row)"
          >奖池初始化
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['treasurebox:treasurebox:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="giftdetail(scope.row)"
            v-hasPermi="['treasurebox:boxgift:list']"
          >奖品列表
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['treasurebox:treasurebox:remove']"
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

    <!-- 添加或修改宝箱对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="宝箱等级" prop="treasureboxLevel">
          <el-radio-group v-model="form.treasureboxLevel">
            <el-radio class="radio" :label="0">星辰</el-radio>
            <el-radio class="radio" :label="1">星光</el-radio>
            <el-radio class="radio" :label="2">星愿</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="是否启用" prop="stateType">
          <el-radio-group v-model="form.stateType">
            <el-radio class="radio" :label="1">启用</el-radio>
            <el-radio class="radio" :label="0">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="宝箱图片" prop="boxPic">
          <image-upload v-model="form.boxPic"/>
        </el-form-item>
        <el-form-item label="宝箱价格(钻石)" prop="treasureboxPrice">
          <el-input v-model="form.treasureboxPrice" placeholder="请输入宝箱价格(钻石)"/>
        </el-form-item>
        <el-form-item label="添加时间" prop="buyTime">
          <el-date-picker clearable
                          v-model="form.buyTime"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择添加时间">
          </el-date-picker>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>


    <!--  奖品列表  -->
    <el-dialog title="奖品列表" :visible.sync="trophy" :close-on-click-modal="false">
      <el-table :data="gifts">
        <el-table-column prop="giftId" label="礼物id" width="150"></el-table-column>
        <el-table-column prop="giftName" label="礼物名称" width="150"></el-table-column>
        <el-table-column prop="giftPic" label="礼物图片" width="150">
          <template slot-scope="scope">
            <image-preview :src="scope.row.giftGift.giftLittlePicture" :width="50" :height="50"/>
          </template>
        </el-table-column>
        <el-table-column prop="giftDiamond" label="礼物价格" width="150"></el-table-column>
        <el-table-column prop="probability" label="中将概率" width="150"></el-table-column>
        <el-table-column prop="addTime" label="添加时间" width="150"></el-table-column>
        <el-table-column prop="proportion" label="初始数量占比" width="150">
          <template slot-scope="scope">
            {{ scope.row.proportion + '份' }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150">
          <template scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleDetails(scope.row)"
            >查看
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>

    <!--  礼物详情   -->
    <el-dialog :title="title" :visible.sync="giftDetails" width="500px" append-to-body>
      <el-form ref="form" :model="giftform" :rules="rules" label-width="80px" disabled="true">
<!--        <el-form-item label="宝箱等级" prop="boxId">-->
<!--          <el-select v-model="giftform.boxId" placeholder="请选择宝箱等级">-->
<!--            <el-option-->
<!--              v-for="item in boxs"-->
<!--              :label="getBoxLabel(item.treasureboxLevel)"-->
<!--              :value="item.id"-->
<!--              :key="item.id">-->
<!--              <span>{{ item.treasureboxLevel }}</span>-->
<!--            </el-option>-->
<!--          </el-select>-->
<!--        </el-form-item>-->
        <el-form-item label="礼物名称" prop="giftName">
          <el-input v-model="giftform.giftName" placeholder="请输入礼物名称"/>
        </el-form-item>
<!--        <el-form-item label="礼物图片" prop="giftPic">-->
<!--          <image-upload v-model="giftform.giftPic"/>-->
<!--        </el-form-item>-->
        <el-form-item label="礼物价格(钻石)" prop="giftDiamond">
          <el-input v-model="giftform.giftDiamond" placeholder="请输入礼物价格(钻石)"/>
        </el-form-item>
        <el-form-item label="中将概率" prop="probability">
          <el-input v-model="giftform.probability" placeholder="请输入中将概率"/>
        </el-form-item>
        <el-form-item label="添加时间" prop="addTime">
          <el-date-picker clearable
                          v-model="giftform.addTime"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择添加时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="初始数量占比" prop="proportion">
          <el-input v-model="giftform.proportion" placeholder="请输入数量占比"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancelgiftDetails">取 消</el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import {
  listTreasurebox,
  getTreasurebox,
  delTreasurebox,
  addTreasurebox,
  updateTreasurebox,
  getBoxgifts,
  Initialize, doDrawPrize
} from '@/api/treasurebox/treasurebox'
import {getBoxgift, getBoxgiftDatil, getGiftDatils} from '@/api/treasurebox/boxgift'

export default {
  name: "Treasurebox",
  data() {
    return {
      boxs: [
        {id: 6, treasureboxLevel: 0},
        {id: 7, treasureboxLevel: 1},
        {id: 8, treasureboxLevel: 2}
      ],
      // 单个礼物详情框
      giftDetails: false,
      // 图片
      fileList: [],
      // 奖品详情框
      trophy: false,
      // 奖品礼物
      gifts: [],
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
      // 宝箱表格数据
      treasureboxList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        treasureboxLevel: null,
        stateType:null,
        boxPic: null,
        treasureboxPrice: null,
        buyTime: null
      },
      // 表单参数
      form: {},
      // 礼物表单
      giftform: {},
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
        return '低级宝箱';
      } else if (treasureboxLevel === 1) {
        return '中级宝箱';
      } else if (treasureboxLevel === 2) {
        return '高级宝箱';
      }
    },
    /** 礼物详情表单重置 */
    resetfigt() {
      this.giftform = {
        id: null,
        boxId: null,
        giftName: null,
        giftPic: null,
        giftDiamond: null,
        giftPrice: null,
        probability: null,
        addTime: null,
        proportion: null
      };
      this.resetForm("giftform");
    },
    /** 点击查看礼物详情 */
    handleDetails(row) {
      this.resetfigt();
      const id = row.id || this.ids
      this.giftDetails = true
      getGiftDatils(Number(row.giftId)).then(response => {
        this.giftform = response.data;
        this.title = "礼物详情"
      });
    },
    /** 查询宝箱列表 */
    getList() {
      this.loading = true;
      listTreasurebox(this.queryParams).then(response => {
        this.treasureboxList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    cancelgiftDetails() {
      this.giftDetails = false;
      this.resetfigt();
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
        treasureboxLevel: null,
        boxPic: null,
        treasureboxPrice: null,
        buyTime: null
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
      this.title = "添加宝箱";
    },
    /** 查询当期宝箱中得礼物 */
    giftdetail(row) {
      this.trophy = true;
      const id = row.id || this.ids
      getBoxgiftDatil(id).then(res => {
        this.gifts = res.rows;
        this.total = res.total;
        this.loading = false;
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTreasurebox(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改宝箱";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateTreasurebox(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTreasurebox(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除宝箱编号为"' + ids + '"的数据项？').then(function () {
        return delTreasurebox(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('treasurebox/treasurebox/export', {
        ...this.queryParams
      }, `treasurebox_${new Date().getTime()}.xlsx`)
    },
    handleInitialize(row) {
      const id = row.id || this.ids;
      Initialize(id).then(res => {
        this.$modal.msgSuccess("初始化成功");
      })
    },
    handledoDrawPrize(row) {
      const id = row.id || this.ids;
      doDrawPrize(id).then(res => {
        this.$modal.msgSuccess("抽奖成功");
      })
    }
  }
};
</script>
