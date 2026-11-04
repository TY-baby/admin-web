<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="靓号ID" prop="specialValue">
        <el-input
          v-model="queryParams.specialValue"
          placeholder="请输入靓号ID"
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
          v-hasPermi="['law:special:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-star-off"
          size="mini"
          @click="handleGenerate"
          v-hasPermi="['law:special:random']"
          v-if="false"
        >生成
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
          v-hasPermi="['law:special:edit']"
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
          v-hasPermi="['law:special:remove']"
          v-if="false"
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
          v-hasPermi="['law:special:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="specialList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="靓号" align="center" prop="specialValue"/>
      <el-table-column label="靓号价格" align="center" prop="specialPrice"/>
      <el-table-column label="所属房间ID" align="center" prop="roomId">
        <template slot-scope="scope"> 　　
          {{ scope.row.roomId || 0 }}
        </template>
      </el-table-column>
      <el-table-column label="所属房间标题" align="center" prop="roomTitle"/>
      <el-table-column label="靓号有效期" align="center" prop="specialSustain"/>
      <el-table-column label="购买时间" align="center" prop="buyTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.buyTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="到期时间" align="center" prop="expireTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.expireTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="获取类型" align="center" prop="obtainType">
        <template slot-scope="scope"> 　
          <el-tag v-if="scope.row.obtainType==1" type="success">购买</el-tag>
          <el-tag v-if="scope.row.obtainType==0">赠送</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="160">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            :disabled="scope.row.roomId!=null"
            icon="el-icon-edit"
            @click="handleGive(scope.row)"
            v-hasPermi="['law:special:give']"
          >赠送
          </el-button>
          <el-button
            size="mini"
            type="text"
            :disabled="scope.row.roomId!=null"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['law:special:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['law:special:remove']"
            v-if="false"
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

    <!-- 添加或修改靓号管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="靓号ID" prop="specialValue">
          <el-input v-model="form.specialValue" :disabled="specialOff" placeholder="请输入靓号ID"/>
        </el-form-item>
        <el-form-item label="靓号价格" prop="specialPrice">
          <el-input-number v-model="form.specialPrice" controls-position="right" :min="1"
                           :disabled="displaystatus==2"></el-input-number>
        </el-form-item>
        <el-form-item label="靓号有效期(天)" prop="specialSustain">
          <el-input-number v-model="form.specialSustain" controls-position="right" :min="1"></el-input-number>
        </el-form-item>
        <div v-if="displaystatus==2">
          <el-form-item label="赠送房间ID" prop="roomId">
            <el-input v-model="form.roomId" placeholder="请输入房间ID"/>
          </el-form-item>
          <el-form-item label="备注" prop="specialNotes">
            <div width="200px">
              <el-input
                type="textarea"
                :autosize="{ minRows: 6, maxRows: 12}"
                placeholder="请输入内容"
                v-model="form.specialNotes">
              </el-input>
            </div>
          </el-form-item>
        </div>
      </el-form>


      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 随机生成靓号 -->
    <el-dialog :title="title" :visible.sync="openAccount" width="500px" append-to-body>
      <el-form ref="formAccount" :model="formAccount" :rules="rulesAccount" label-width="120px">
        <el-form-item label="随机条数" prop="index">
          <el-select v-model="formAccount.index" ref="mySelect" placeholder="请选择随机条数">
            <el-option
              v-for="item in options"
              :key="item.index"
              :label="item.value"
              :value="item.index">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="随机靓号" prop="">
          <el-input
            type="textarea"
            :rows="10"
            placeholder="请输入内容"
            :disabled="true"
            v-model="formAccount.textarea">
          </el-input>
        </el-form-item>
      </el-form>


      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="random" :loading="loadingStatus">生 成</el-button>
        <el-button type="success" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listSpecial, getSpecial, delSpecial, addSpecial, updateSpecial, giveSpecial,randomSpecial} from "@/api/law/special";
import Log from "@/views/gift/log/index.vue";

export default {
  name: "Special",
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
      specialOff: false,
      loadingStatus: false,

      // 总条数
      total: 0,
      displaystatus: 0,
      // 靓号管理表格数据
      specialList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      openAccount: false,
      index: 1,
      options: [{
        index: 1,
        value: 10
      }, {
        index: 2,
        value: 20
      }, {
        index: 3,
        value: 30
      }],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        specialValue: null,
        specialType: 1,
        createTime: null,
      },
      // 表单参数
      form: {},
      formAccount: {},
      // 表单校验
      rules: {
        roomId: [{required: true, message: "赠送房间ID不能为空", trigger: "blur"}],
        specialValue: [{required: true, message: "靓号ID不能为空", trigger: "blur"}],
      },
      rulesAccount: {
        index: [{required: true, message: "请选择随机条数", trigger: "blur"}],
      }
    };
  },
  created() {
    this.queryParams.specialType = 1;
    this.getList();
  },
  methods: {
    /** 查询靓号管理列表 */
    getList() {
      this.loading = true;
      listSpecial(this.queryParams).then(response => {
        this.specialList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {

      this.open = false;
      this.openAccount = false;
      this.loadingStatus = false;
      this.formAccount.index=null;
      setTimeout(() => {
        this.reset();
      }, 1000)

    },
    // 表单重置
    reset() {
      this.form = {
        specialId: null,
        specialValue: null,
        specialPrice: null,
        specialType: 1,
        createTime: null,
        createBy: null,
        delFlag: null,
        roomId: null,
        specialSustain: null,
        specialNotes: null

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
      this.ids = selection.map(item => item.specialId)
      this.single = selection.length !== 1

      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.specialOff = false;
      this.displaystatus = 1;
      this.open = true;
      this.title = "添加";
    },
    /** 生成按钮操作 */
    handleGenerate() {
      this.reset();
      this.specialOff = false;
      this.openAccount = true;
      this.title = "生成";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      console.log(row)
      this.reset();
      this.displaystatus = 1;
      this.specialOff = true;
      const specialId = row.specialId || this.ids
      getSpecial(specialId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改";
      });
    },
    /** 赠送按钮操作 */
    handleGive(row) {
      console.log(row)
      this.reset();
      this.displaystatus = 2
      this.specialOff = true;
      this.form.roomId = row.roomId
      this.form.specialValue = row.specialValue
      this.form.specialId = row.specialId
      this.form.specialPrice = row.specialPrice
      this.form.specialSustain = row.specialSustain
      console.log(this.form.specialSustain)
      this.open = true;
      this.title = "赠送";
    },

    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.specialId != null && this.displaystatus == 1) {
            updateSpecial(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.specialOff = false;
              this.getList();
            });
          } else if (this.form.specialId != null && this.displaystatus == 2) {
            giveSpecial(this.form).then(response => {
              this.$modal.msgSuccess("赠送成功");
              this.open = false;
              this.specialOff = false;
              this.getList();
            });
          } else {
            addSpecial(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.specialOff = false;
              this.getList();
            });
          }
        }

      });
    },
    random() {
      this.$refs["formAccount"].validate(valid => {
        if (valid) {
          this.formAccount.value= this.$refs.mySelect.selectedLabel
          this.loadingStatus = true;
          this.formAccount.specialType=1;
          randomSpecial(this.formAccount.specialType,this.formAccount.value).then(response => {
            console.log(response.data)
            this.loadingStatus = false;
          })  .catch(error => {
            this.loadingStatus = false;
          });

        }

      });

    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const specialIds = row.specialId || this.ids;
      this.$modal.confirm('是否确认删除靓号管理编号为"' + specialIds + '"的数据项？').then(function () {
        return delSpecial(specialIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('law/special/export', {
        ...this.queryParams
      }, `special_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
