<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="概率" prop="odds">
        <el-input
          v-model="queryParams.odds"
          placeholder="请输入概率"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="活动id" prop="huntId">
        <el-input
          v-model="queryParams.huntId"
          placeholder="请输入活动id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="奖品价值" prop="price">
        <el-input
          v-model="queryParams.price"
          placeholder="请输入奖品价值"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="奖品名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入奖品名称"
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
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['hunt:gift:add']"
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
          v-hasPermi="['hunt:gift:edit']"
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
          @click="handleDeletes"
          v-hasPermi="['hunt:gift:remove']"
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
          v-hasPermi="['hunt:gift:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="giftList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="主键id" align="center" prop="id"/>
      <el-table-column label="活动id" align="center" prop="huntId"/>
      <el-table-column label="礼物id" align="center" prop="giftId"/>
      <el-table-column label="奖品名称" align="center" prop="name"/>
      <el-table-column label="奖品图片" align="center" prop="giftLittlePicture" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.giftLittlePicture" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="奖品价值" align="center" prop="price"/>
      <el-table-column label="概率" align="center" prop="odds"/>
      <!--      v2版本删除-->
<!--      <el-table-column label="奖品类型0礼物1兔币" align="center" prop="type"/>-->
<!--      <el-table-column label="是否头奖0否1是" align="center" prop="jackpot"/>-->
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['hunt:gift:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['hunt:gift:remove']"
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

    <!-- 添加或修改幸运夺宝-奖品对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="活动" prop="huntId">
          <el-select v-model="form.huntId" placeholder="活动">
            <el-option
              v-for="item in hunts"
              :value="item.id"
              :key="item.id"
              :label="item.name">
              <span style="float: left">{{ item.name }}</span>
              <!--              <span style="float: right; color: #8492a6; font-size: 13px">{{ item.giftDiamond }}钻石</span>-->
            </el-option>
          </el-select>
        </el-form-item>
<!--        <el-form-item label="奖品类型" prop="type">-->
<!--          <el-select v-model="form.type" @change="handleTypeChange" placeholder="请选择奖品类型">-->
<!--            <el-option-->
<!--              v-for="item in typeOptions"-->
<!--              :key="item.value"-->
<!--              :label="item.label"-->
<!--              :value="item.value">-->
<!--            </el-option>-->
<!--          </el-select>-->
<!--        </el-form-item>-->
<!--        <el-form-item label="是否头奖" prop="jackpot">-->
<!--          <el-select v-model="form.jackpot" placeholder="请选择是否头奖">-->
<!--            <el-option-->
<!--              v-for="item in jackpotOptions"-->
<!--              :key="item.value"-->
<!--              :label="item.label"-->
<!--              :value="item.value">-->
<!--            </el-option>-->
<!--          </el-select>-->
<!--        </el-form-item>-->
        <el-form-item label="礼物" prop="giftId">
          <el-select v-model="form.giftId" @change="onGiftChange"  placeholder="请选择礼物">
            <el-option
              v-for="item in gifts"
              :value="item"
              :key="item.id"
              :label="item.giftName">
              <span style="float: left">{{ item.giftName }}</span>
              <span style="float: right; color: #8492a6; font-size: 13px">{{ item.giftDiamond }}钻石</span>
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="图片" prop="picture">
          <image-upload v-model="form.picture"/>
        </el-form-item>
        <el-form-item label="概率" prop="odds">
          <el-input v-model="form.odds" placeholder="请输入概率"/>
        </el-form-item>

        <el-form-item label="奖品价值" prop="price">
          <el-input v-model="form.price" placeholder="请输入奖品价值"/>
        </el-form-item>
        <el-form-item label="奖品名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入奖品名称"/>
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
import {listGift, getGift, delGift,delGifts, addGift, updateGift, getGiftList, getHuntList} from "@/api/hunt/gift";
import {getHunt} from "../../../api/hunt/hunt";

export default {
  name: "Gift",
  data() {
    return {
      gifts: [],
      hunts: [],
      type: [],
      typeOptions: [
        {value: '0', label: '礼物'},
        {value: '1', label: '兔币'}
      ],
      jackpot: [],
      jackpotOptions: [
        {value: '0', label: '否'},
        {value: '1', label: '是'}
      ],
      isGiftDisabled: false,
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
      // 幸运夺宝-奖品表格数据
      giftList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        giftId: null,
        odds: null,
        huntId: null,
        type: null,
        price: null,
        name: null,
        jackpot: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        odds: [
          {required: true, message: "概率不能为空", trigger: "blur"}
        ],
        huntId: [
          {required: true, message: "活动id不能为空", trigger: "blur"}
        ],
        type: [
          {required: true, message: "奖品类型0礼物1兔币不能为空", trigger: "change"}
        ],
        jackpot: [
          {required: true, message: "是否头奖0否1是不能为空", trigger: "change"}
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    onGiftChange(selected) {
      if (selected) {
        this.form.giftId = selected.id;
        this.form.name = selected.giftName;
        this.form.price = selected.giftDiamond;
        this.form.picture = selected.giftLittlePicture;
      } else {
        this.form.name = null;
        this.form.price = null;
      }
    },
    handleTypeChange() {
      if (this.form.type === '1') {
        this.form.giftId = null; // 清空礼物框
        this.isGiftDisabled = true; // 禁用礼物框
      } else {
        this.isGiftDisabled = false; // 启用礼物框
      }
    },
    /** 查询幸运夺宝-奖品列表 */
    getList() {
      this.loading = true;
      listGift(this.queryParams).then(response => {
        this.giftList = response.rows;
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
        deleted: null,
        uTime: null,
        cTime: null,
        giftId: null,
        odds: null,
        huntId: null,
        type: null,
        price: null,
        name: null,
        jackpot: null,
        giftLittlePicture:null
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
      this.title = "添加幸运夺宝-奖品";
      this.getGifts();
      this.getHunts();
    },
    //获取礼物
    getGifts() {
      getGiftList().then(res => {
        this.gifts = res.rows
      })
    },
    getHunts() {
      getHuntList().then(res => {
        this.hunts = res.rows
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getGift(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改幸运夺宝-奖品";
      });
      this.getGifts();
      this.getHunts();
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateGift(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addGift(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除幸运夺宝-奖品编号为"' + ids + '"的数据项？').then(function () {
        return delGift(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    handleDeletes(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除幸运夺宝-奖品编号为"' + ids + '"的数据项？').then(function () {
        return delGifts(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('lucky_hunt_gift/export', {
        ...this.queryParams
      }, `gift_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
