<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="用户" prop="userId">
        <el-input
          v-model="queryParams.user"
          placeholder="请输入用户ID或用户名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装扮名称" prop="shopId">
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
          v-hasPermi="['titivate:myattire:add']"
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
          v-hasPermi="['titivate:myattire:edit']"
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
          v-hasPermi="['titivate:myattire:remove']"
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
          v-hasPermi="['titivate:myattire:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="myattireList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="序号" align="center" type="index" :index="indexMethod" ></el-table-column>
      <el-table-column label="用户" align="center" prop="userName"/>
      <el-table-column label="装扮名称" align="center" prop="shopName"/>
      <el-table-column label="装扮图片" align="center" >
        <template slot-scope="scope">
<!--          <img :src="scop.row.shopImg"  style="width: 80px;height: 80%" />-->
          <image-preview :src="scope.row.shopImg" :width="50" :height="50"
                         v-if="scope.row.shopImg.endsWith('.png') || scope.row.shopImg.endsWith('.jpg') || scope.row.shopImg.endsWith('.jpeg')"
          />
          <svgaplayer :src="scope.row.shopImg" :styleObj="{ height: '100px' }"
                      v-if="scope.row.shopImg.endsWith('.svga')"
          ></svgaplayer>
        </template>
      </el-table-column>
      <el-table-column label="装扮类型" align="center" prop="attireType"/>

      <el-table-column label="过期时间" align="center" prop="expireTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.expireTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>

      <el-table-column label="使用状态" align="center">
        <template slot-scope="scope" >
          <span v-if="scope.row.status ==0">未使用</span>
          <span v-if="scope.row.status ==1">使用中</span>
        </template>
      </el-table-column>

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

      <el-table-column label="状态" align="center" width="180">
        <template slot-scope="scope">
          <el-button type="primary" v-if="scope.row.isDelete==1" disabled>未过期</el-button>
          <el-button type="warning" v-if="scope.row.isDelete==0" disabled>已过期</el-button>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['titivate:myattire:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['titivate:myattire:remove']"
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

    <!-- 添加或修改我的装扮对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="用户" prop="userName">
          <!--          <el-input v-model="form.userName" placeholder="请输入用户" />-->
          <el-select v-model="form.userName" filterable placeholder="请选择" v-if="isStatus==1">
            <el-option
              v-for="item in userList"
              :key="item.key"
              :label="item.value"
              :value="item.key">
            </el-option>
          </el-select>
          <el-input v-model="form.userName" placeholder="" v-if="isStatus==0" disabled/>
        </el-form-item>
        <el-form-item label="装扮名称">
<!--          <el-input v-model="form.shopId" placeholder="请输入装扮"/>-->
          <el-select v-model="form.shopId" filterable placeholder="请选择">
            <el-option
              v-for="item in shopList"
              :key="item.id"
              :label="item.shopName"
              :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="装扮类型" prop="categoryId">
<!--          <el-input v-model="form.categoryId" placeholder="请输入装扮类型"/>-->
          <el-select v-model="form.categoryId" filterable placeholder="请选择">
            <el-option
              v-for="item in categoryList"
              :key="item.id"
              :label="item.attireType"
              :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="过期时间" prop="expireTime">
          <el-date-picker clearable
                          v-model="form.expireTime"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择过期时间">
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
import {listMyattire, getMyattire, delMyattire, addMyattire, updateMyattire} from "@/api/titivate/myattire"
import {listCategory} from "@/api/titivate/category";
import {listShop} from "@/api/titivate/shop"
import request from "@/utils/request";
import Svgaplayer from '@/components/SvgaPreview/index.vue'
export default {
  name: "Myattire",
  components: { Svgaplayer },
  data() {
    return {
      //用户列表
      userList: [],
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
      // 我的装扮表格数据
      myattireList: [],
      //类型列表
      categoryList:{},
      shopList:{},
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        user: null,
        userId: null,
        userName: null,
        shopId: null,
        shopName: null,
        categoryId: null,
        attireType: null,
        createdTime: null,
        updatedTime: null,
        expireTime: null
      },
      // 表单参数
      form: {},
      isStatus: null,

      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    //序号递增
    indexMethod(index) {
      let limitpage = this.queryParams.pageSize; // 每页条数
      let curpage = this.queryParams.pageNum; // 当前页码
      return index + 1 + (curpage - 1) * limitpage;
    },
    /** 查询我的装扮列表 */
    getList() {
      this.loading = true;
      let changdu = this.queryParams.user+'';
      if(changdu.length==11){
        this.queryParams.userId=null;
        this.queryParams.userName=this.queryParams.user;
      }else{
        this.queryParams.userName=null;
        this.queryParams.userId=this.queryParams.user;
      }
      listMyattire(this.queryParams).then(response => {
        this.myattireList = response.rows;
        this.total = response.total;
        console.log(this.myattireList)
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
        shopId: null,
        categoryId: null,
        createdTime: null,
        updatedTime: null,
        expireTime: null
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
      this.getCategoryList();
      this.getShopList();
      this.reset();
      this.isStatus = 1;
      this.open = true;
      this.title = "添加我的装扮";

    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.getCategoryList();
      this.getShopList();
      this.reset();
      this.isStatus = 0;
      const id = row.id || this.ids
      getMyattire(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改我的装扮";
      });
    },
    getCategoryList(){
      request({
        url: '/titivate/category/all',
        method: 'get',
        params:null
      }).then(response=>{
        console.log(response)
        this.categoryList=response.data;
      })
    },
    getShopList(){
      request({
        url: '/titivate/shop/all',
        method: 'get',
        params:null
      }).then(response=>{
        console.log(response)
        this.shopList=response.data;
      })
    },

    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMyattire(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMyattire(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除我的装扮编号为"' + ids + '"的数据项？').then(function () {
        return delMyattire(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('titivate/myattire/export', {
        ...this.queryParams
      }, `myattire_${new Date().getTime()}.xlsx`)
    },


    // 查询用户列表userList
    getUserList() {

    }
  }
};
</script>
