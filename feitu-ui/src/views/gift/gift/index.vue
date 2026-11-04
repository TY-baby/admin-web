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
      <el-form-item label="礼物类别" prop="giftKindId">
        <el-input
          v-model="queryParams.giftKindId"
          placeholder="请输入礼物类别"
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
          v-hasPermi="['gift:gift:add']"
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
          v-hasPermi="['gift:gift:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['gift:gift:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="giftList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <!--      <el-table-column label="礼物id" align="center" prop="id" />-->
      <el-table-column label="礼物名称" align="center" prop="giftName"/>
      <el-table-column label="价值" align="center" prop="giftDiamond"/>
      <!--      <el-table-column label="礼物等级，稀有度" align="center" prop="giftLevel" />-->
      <el-table-column label="礼物类别" align="center" prop="giftKindName"/>
      <el-table-column label="稀有度" align="center" prop="giftLevel">
        <template slot-scope="scope">
          <!--          <image-preview :src="scope.row.giftLevel" :width="50" :height="50"/>-->
          <!--          <image-preview :src="scope.row.giftLevel" :width="50" :height="50"/>-->
          <span v-if="scope.row.giftLevel == 0">小礼物</span>
          <span v-if="scope.row.giftLevel == 1">大礼物</span>
          <span></span>
        </template>
      </el-table-column>
      <el-table-column label="灰图片" align="center" prop="giftGrayPicture">
        <template slot-scope="scope">
          <image-preview :src="scope.row.giftGrayPicture" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="小图片" align="center" prop="giftLittlePicture">
        <template slot-scope="scope">
          <image-preview :src="scope.row.giftLittlePicture" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="礼物图片" align="center" prop="giftPicture">
        <!--        <template slot-scope="scope">-->
        <!--          <image-preview :src="scope.row.giftPicture"  :width="50" :height="50"/>-->
        <!--        </template>-->
        <template slot-scope="scope">
          <!--          <image-preview :src="scope.row.giftPicture" :width="50" :height="50"-->
          <!--                         v-if="scope.row.giftPicture.includes('.png') || scope.row.giftPicture.includes('.jpg') || scope.row.giftPicture.includes('.jpeg')"-->
          <!--          />-->
          <!--          <div>{{scope.row.giftPicture}}}</div>-->
          <svgaplayer :src="scope.row.giftPicture" :styleObj="{ height: '100px' }"
                      v-if="scope.row.giftPicture.includes('svga')"
          ></svgaplayer>
        </template>
      </el-table-column>
      <!--      <el-table-column label="排序" align="center" prop="sort" />-->
      <!--      <el-table-column label="增加时间" align="center" prop="addTime" width="180">-->
      <!--        <template slot-scope="scope">-->
      <!--          <span>{{ parseTime(scope.row.addTime, '{y}-{m}-{d}') }}</span>-->
      <!--        </template>-->
      <!--      </el-table-column>-->
      <!--      <el-table-column label="删除时间" align="center" prop="deleteTime" width="180">-->
      <!--        <template slot-scope="scope">-->
      <!--          <span>{{ parseTime(scope.row.deleteTime, '{y}-{m}-{d}') }}</span>-->
      <!--        </template>-->
      <!--      </el-table-column>-->
      <el-table-column label="操作人id" align="center" prop="operId"/>
      <el-table-column label="操作人" align="center" prop="operPerson"/>
      <el-table-column label="状态" align="center" prop="delFlag">
        <template slot-scope="scope">
          <el-button type="primary" v-if="scope.row.delFlag == 0" @click="handleDelete(scope.row,1)">禁用</el-button>
          <el-button type="warning" v-if="scope.row.delFlag == 1" @click="handleDelete(scope.row,0)">启用</el-button>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['gift:gift:edit']"
          >修改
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
    <el-dialog :title="title" :visible.sync="openAdd" width="30%">
      <div style="text-align: center">
        <el-button type="primary" @click="handleAddGIft">添加普通礼物</el-button>
        <el-button type="primary" @click="handleAddBox">添加宝箱礼物</el-button>
      </div>
    </el-dialog>

    <el-dialog :title="title" :visible.sync="openAddBox" width="30%">
      <el-form ref="form" :model="formBox" label-width="80px">
        <el-form-item label="礼物" prop="giftName">
          <el-select v-model="formBox.id" placeholder="请选择礼物">
            <el-option
              v-for="dict in giftAddBoxList"
              :key="dict.id"
              :label="dict.giftName"
              :value="dict.id"
            >
              <div style="width: 100%; display:flex;justify-content:flex-start;">
                <span>{{ dict.giftName }}</span>
                <div style="margin-left: auto">
                  <span>{{ dict.giftDiamond }}</span>
                  <span style=" color: #8492a6; font-size: 13px"> 钻石</span>
                </div>
              </div>
            </el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitBox">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 添加或修改礼物对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="礼物名称" prop="giftName">
          <el-input v-model="form.giftName" placeholder="请输入礼物名称"/>
        </el-form-item>
        <el-form-item label="价值" prop="giftDiamond">
          <el-input v-model="form.giftDiamond" placeholder="请输入购买该礼物的所需的钻石币"/>
        </el-form-item>
        <el-form-item label="稀有度" prop="giftLevel">
          <el-select v-model="form.giftLevel" placeholder="请选择礼物稀有度">
            <el-option
              v-for="dict in giftLevel"
              :key="dict.key"
              :label="dict.value"
              :value="dict.key"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="礼物类别" prop="giftKind">
          <el-select v-model="form.giftKindId" placeholder="请选择礼物类型">
            <el-option
              v-for="dict in giftKind"
              :key="dict.id"
              :label="dict.kindName"
              :value="dict.id"
            ></el-option>
          </el-select>

        </el-form-item>
        <el-form-item label="灰图片" prop="giftGrayPicture">
          <image-upload :limit="1" v-model="form.giftGrayPicture" class="imgUpLoad"/>
          <!--          <el-input v-model="form.giftGrayPicture" placeholder="请输入灰图片" />-->
        </el-form-item>
        <el-form-item label="小图片" prop="giftLittlePicture">
          <image-upload :limit="1" v-model="form.giftLittlePicture" class="imgUpLoad"/>
          <!--          <el-input v-model="form.giftLittlePicture" placeholder="请输入小图片" />-->
        </el-form-item>
        <el-form-item label="礼物图片" prop="giftPicture">
          <image-upload v-model="form.giftPicture" class="imgUpLoad"/>
          <!--          <el-input v-model="form.giftPicture" placeholder="请输入礼物图片" />-->
        </el-form-item>
        <el-form-item label="礼物音频" prop="giftAudio">
          <file-upload :limit="1" v-model="form.giftAudi0" class=""/>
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
import { listGift, getGift, delGift, addGift, updateGift, giftKindList, giftList,addBoxGift } from '@/api/gift/gift'
import svgaplayer from '@/components/SvgaPreview/index.vue'

export default {
  name: 'Gift',
  components: { svgaplayer },
  data() {
    return {
      giftLevel: [{ key: 0, value: '小礼物' }, { key: 1, value: '大礼物' }],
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
      // 礼物表格数据
      giftList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      openAdd:false,
      openAddBox:false,
      giftAddBoxList:[],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        giftName: null,
        giftDiamond: null,
        giftLevel: null,
        giftKindId: null,
        giftGrayPicture: null,
        giftLittlePicture: null,
        giftPicture: null,
        charmValue: null,
        experienceValue: null,
        wealthValue: null,
        sort: null,
        addTime: null,
        deleteTime: null,
        operId: null,
        operPerson: null
      },
      // 表单参数
      form: {},
      giftKind: [],
      formBox:{},
      // 表单校验
      rules: {
        giftName: [
          { required: true, message: '礼物名称不能为空', trigger: 'blur' }
        ],
        giftDiamond: [
          { required: true, message: '购买该礼物的所需的钻石币不能为空', trigger: 'blur' }
        ],
        giftKindId: [
          { required: true, message: '礼物类别不能为空', trigger: 'blur' }
        ],
        giftPicture: [
          { required: true, message: '礼物图片不能为空', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询礼物列表 */
    getList() {
      this.loading = true
      listGift(this.queryParams).then(response => {
        this.giftList = response.rows
        this.total = response.total
        this.loading = false
        console.log(this.giftList)
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.openAdd = false
      this.openAddBox = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        giftName: null,
        giftDiamond: null,
        giftLevel: null,
        giftKindId: null,
        giftGrayPicture: null,
        giftLittlePicture: null,
        giftPicture: null,
        charmValue: null,
        experienceValue: null,
        wealthValue: null,
        sort: null,
        delFlag: null,
        addTime: null,
        deleteTime: null,
        updateTime: null,
        operId: null,
        operPerson: null
      }
      this.resetForm('form')
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.openAdd = true
      this.title = '添加礼物'
    },

    handleAddGIft(){
      this.reset()
      this.open = true
      this.title = '添加礼物'
      giftKindList().then(response => {
        this.giftKind = response.data
        console.log(response)
      })
    },
    handleAddBox(){
      this.reset()
      this.openAddBox = true
      this.title = '添加宝箱礼物'
      giftList().then(response => {
        console.log(response)
        this.giftAddBoxList = response.data
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getGift(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改礼物'
      })
      giftKindList().then(response => {
        this.giftKind = response.data
        console.log(response)
      })

    },
    submitBox(){
      console.log(this.formBox)
      this.$refs['form'].validate(valid => {
        if(valid){
          addBoxGift(this.formBox).then(res=>{
            this.$modal.msgSuccess('添加成功')
            this.openAddBox = false
            this.openAdd = false;
            this.open = false;
            this.getList()
            this.form = {}
          })
        }
      })
    },
    /** 提交按钮 */
    submitForm() {
      console.log(this.form)
      this.$refs['form'].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateGift(this.form).then(response => {
              this.$modal.msgSuccess('修改成功')
              this.openAdd = false;
              this.open = false
              this.getList()
              this.form = {}
            })
          } else {
            addGift(this.form).then(response => {
              this.$modal.msgSuccess('新增成功')
              this.openAdd = false;
              this.open = false
              this.getList()
              this.form = {}
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row, delFlag) {
      const ids = row.id || this.ids
      delGift(ids, delFlag);
      this.getList()
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('gift/gift/export', {
        ...this.queryParams
      }, `gift_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
