<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="装扮名称" prop="shopName">
        <el-input
          v-model="queryParams.shopName"
          placeholder="请输入装扮名称"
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
          v-hasPermi="['titivate:shop:add']"
        >新增
        </el-button>
        <el-button
          type="primary"
          plain
          icon="el-icon-upload2"
          size="mini"
          @click="handleGrounding"
          v-hasPermi="['titivate:shop:handleGrounding']"
        >批量上架
        </el-button>
        <el-button
          type="primary"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleUndercarriage"
          v-hasPermi="['titivate:shop:handleUndercarriage']"
        >批量下架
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
          v-hasPermi="['titivate:shop:edit']"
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
          v-hasPermi="['titivate:shop:remove']"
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
          v-hasPermi="['titivate:shop:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="shopList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="序号" align="center" type="index" :index="indexMethod"></el-table-column>
      <el-table-column label="装扮名称" align="center" prop="shopName"/>
      <el-table-column label="装扮图片" align="center">
        <template slot-scope="scope">
          <image-preview :src="scope.row.shopImg" :width="50" :height="50"
          />
        </template>
      </el-table-column>
      <el-table-column label="装扮价格" align="center" prop="shopPrice"/>
      <el-table-column label="装扮有效期" align="center" prop="shopLifespan"/>
      <el-table-column label="装扮类型" align="center" prop="attireType"/>
      <el-table-column label="状态" align="center" prop="shopStatus"/>
      <el-table-column label="创建时间" align="center" prop="createdTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createdTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="更新时间" align="center" prop="updatedTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.updatedTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['titivate:shop:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['titivate:shop:remove']"
          >删除
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-upload2"
            @click="handleGrounding(scope.row)"
            v-hasPermi="['titivate:shop:grounding']"
            v-if="scope.row.shopStatus==1"
          >上架
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-download"
            @click="handleUndercarriage(scope.row)"
            v-hasPermi="['titivate:shop:offsale']"
            v-if="scope.row.shopStatus==0"
          >下架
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

    <!-- 添加或修改装扮列对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="装扮名称" prop="shopName">
          <el-input v-model="form.shopName" placeholder="请输入装扮名称"/>
        </el-form-item>
        <el-form-item label="装扮图片" prop="shopImg">
          <image-upload :limit="12" v-model="form.shopImg" class="imgUpLoad" />
<!--          <svgaplayer class="svga" @click.stop="update" :src="form.shopImg"></svgaplayer>-->
        </el-form-item>
        <el-form-item label="装扮价格" prop="shopPrice">
          <el-input v-model="form.shopPrice" placeholder="请输入装扮价格"/>
        </el-form-item>
        <el-form-item label="有效期" prop="shopLifespan">
          <el-input v-model="form.shopLifespan" placeholder="请输入装扮有效期"/>
        </el-form-item>
        <el-form-item label="装扮类型" prop="categoryId">
          <!--          <el-input v-model="form.categoryId" placeholder="请输入装扮类型"/>-->
          <el-select v-model="form.categoryId" filterable placeholder="请选择">
            <el-option
              v-for="item in categoryList"
              :key="item.id"
              :label="item.attireType"
              :value="item.id"
            >
            </el-option>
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
import {
  listShop,
  getShop,
  delShop,
  addShop,
  updateShop,
  grounding,
  offsale
} from '@/api/titivate/shop'
import request from '@/utils/request'
import svgaplayer from '@/components/SvgaPreview/index.vue'  // 引入组件
export default {
  name: 'Shop',
  components: { svgaplayer },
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
      // 装扮列表格数据
      shopList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        shopName: null,
        shopImg: null,
        shopPrice: null,
        shopLifespan: null,
        categoryId: null,
        attireType: null,
        shopStatus: null,
        createdTime: null,
        updatedTime: null
      },
      categoryList: {},
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        shopName: [
          { required: true, message: '装扮名称不能为空', trigger: 'red' }
        ],
        shopImg: [
          { required: true, message: '装扮图片不能为空', trigger: 'red' }
        ],
        shopPrice: [
          { required: true, message: '装扮价格不能为空', trigger: 'red' },
          { pattern: /^\d+$/, message: '只能是正整数', trigger: 'red' }
        ],
        shopLifespan: [
          { required: true, message: '有效期不能为空', trigger: 'red' },
          { pattern: /^(?:[1-3]?[0-9]|40|0)$/, message: '只能是0-40内的正整数', trigger: 'red' }
        ],
        attireType: [
          { required: true, message: '装扮类型不能为空', trigger: 'red' }
        ]

      }

    }
  },
  created() {
    this.getList()
  },
  methods: {
    //序号递增
    indexMethod(index) {
      let limitpage = this.queryParams.pageSize // 每页条数
      let curpage = this.queryParams.pageNum // 当前页码
      return index + 1 + (curpage - 1) * limitpage
    },
    /** 查询装扮列列表 */
    getList() {
      this.loading = true
      listShop(this.queryParams).then(response => {
        this.shopList = response.rows
        this.total = response.total
        this.loading = false
      })
    },

    update:function(){
      console.log(123)
      console.log(this.$refs.imageUpload)
    },

    // 装扮类型
    getCategoryList() {
      request({
        url: '/titivate/category/all',
        method: 'get',
        params: null
      }).then(response => {
        console.log(response)
        this.categoryList = response.data
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        shopName: null,
        shopImg: null,
        shopPrice: null,
        shopLifespan: null,
        categoryId: null,
        attireType: null,
        shopStatus: null,
        createdTime: null,
        updatedTime: null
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
      this.getCategoryList()
      this.open = true
      this.title = '添加装扮列'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      this.getCategoryList()
      const id = row.id || this.ids
      getShop(id).then(response => {
        this.form = response.data
        console.log(this.form)
        // this.dialogImageUrl = this.form.shopImg
        // this.dialogVisible =true
        this.open = true
        this.title = '修改装扮列'
      })
    },
    /** 提交按钮 */
    submitForm() {
      // console.log(this.dialogImageUrl)
      // this.form.shopImg = this.dialogImageUrl
      console.log(this.form)
      this.$refs['form'].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateShop(this.form).then(response => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addShop(this.form).then(response => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除装扮编号为"' + ids + '"的数据项？').then(function() {
        return delShop(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {
      })
    },

    //上架
    handleGrounding(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认上架装扮编号为"' + ids + '"的数据项？"').then(function() {
        return grounding(ids)
      }).then((response) => {
        if (response.code == 200) {
          this.getList()
          this.$modal.msgSuccess(response.msg)
        }
      }).catch(responsse => {
        this.$modal.msgWarning(responsse)
      })
    },
    // 下架
    handleUndercarriage(row) {
      const ids = row.id || this.ids
      console.log(ids)
      this.$modal.confirm('是否确认下架装扮编号为"' + ids + '"的数据项？"').then(function() {
        return offsale(ids)
      }).then((response) => {
        if (response.code == 200) {
          this.getList()
          this.$modal.msgSuccess(response.msg)
        }
      }).catch(responsse => {
        this.$modal.msgWarning(responsse)
      })
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('titivate/shop/export', {
        ...this.queryParams
      }, `shop_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>

<style>
.avatar-uploader .el-upload {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}

.avatar-uploader .el-upload:hover {
  border-color: #409EFF;
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  line-height: 178px;
  text-align: center;
}

.avatar {
  width: 178px;
  height: 178px;
  display: block;
}
</style>
