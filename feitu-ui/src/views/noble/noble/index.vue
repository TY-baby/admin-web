<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="贵族名称" prop="nobleName">
        <el-input
          v-model="queryParams.nobleName"
          placeholder="请输入贵族名称"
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
          v-hasPermi="['noble:noble:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['noble:noble:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['noble:noble:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['noble:noble:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="nobleList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="贵族id" align="center" prop="nobleId" />
      <el-table-column label="贵族名称" align="center" prop="nobleName" />
      <el-table-column label="头像" align="center" prop="nobleHead" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.nobleHead" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="勋章" align="center" prop="nobleMedal" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.nobleMedal" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="气泡" align="center" prop="nobleBubble" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.nobleBubble" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="进场特效" align="center" prop="nobleMobilization" >
        <template slot-scope="scope">
          <image-preview :src="scope.row.nobleMobilization" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="坐骑" align="center" prop="nobleMount" >
        <template slot-scope="scope">
          <image-preview :src="scope.row.nobleMount" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="贵族价格" align="center" prop="noblePrice" />
      <el-table-column label="有效期" align="center" prop="nobleLifespan" />
      <el-table-column label="状态" align="center" prop="status" />
      <el-table-column label="删除" align="center" prop="isDelete" />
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
            v-hasPermi="['noble:noble:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['noble:noble:remove']"
          >删除</el-button>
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

    <!-- 添加或修改贵族对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="贵族名称" prop="nobleName">
          <el-input v-model="form.nobleName" placeholder="请输入贵族名称" />
        </el-form-item>
        <el-form-item label="头像" prop="nobleHead">
          <image-upload v-model="form.nobleHead"/>
        </el-form-item>
        <el-form-item label="勋章" prop="nobleMedal">
          <image-upload v-model="form.nobleMedal"/>
        </el-form-item>
        <el-form-item label="气泡" prop="nobleBubble">
          <image-upload v-model="form.nobleBubble"/>
        </el-form-item>
        <el-form-item label=" 色彩" prop="colour">
          <el-input v-model="form.colour" placeholder="请输入贵族气泡颜色" ></el-input>
        </el-form-item>
        <el-form-item label="进场特效" prop="nobleMobilization">
          <image-upload v-model="form.nobleMobilization"/>
        </el-form-item>
        <el-form-item label="坐骑" prop="nobleMount">
          <image-upload v-model="form.nobleMount"/>
        </el-form-item>
        <el-form-item label="贵族价格" prop="noblePrice">
          <el-input v-model="form.noblePrice" placeholder="请输入贵族价格" />
        </el-form-item>
        <el-form-item label="有效期" prop="nobleLifespan">
          <el-input v-model="form.nobleLifespan" placeholder="请输入有效期" />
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
import { listNoble, getNoble, delNoble, addNoble, updateNoble } from "@/api/noble/noble";

export default {
  name: "Noble",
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
      // 贵族表格数据
      nobleList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        nobleName: null,
        nobleHead: null,
        nobleMedal: null,
        nobleBubble: null,
        nobleMobilization: null,
        noblePrice: null,
        nobleLifespan: null,
        status: null,
        isDelete: null,
        createdTime: null,
        updatedTime: null,
        colour:null,
        nobleMount:null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询贵族列表 */
    getList() {
      this.loading = true;
      listNoble(this.queryParams).then(response => {
        this.nobleList = response.rows;
        console.log(this.nobleList)
        this.nobleList.forEach((element,index)=>{
          let e = element.nobleBubble.split(',')
          element.nobleBubble=e[e.length-1]
        })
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
        nobleId: null,
        nobleName: null,
        nobleHead: null,
        nobleMedal: null,
        nobleBubble: null,
        nobleMobilization: null,
        noblePrice: null,
        nobleLifespan: null,
        status: null,
        isDelete: null,
        createdTime: null,
        updatedTime: null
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
      this.ids = selection.map(item => item.nobleId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加贵族";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const nobleId = row.nobleId || this.ids
      getNoble(nobleId).then(response => {
        this.form = response.data;
        let arr = this.form.nobleBubble.split(",")
        this.form.colour = arr[0]
        arr.splice(0,1)
        let str = arr.join(",")
        this.form.nobleBubble = str
        this.open = true;
        this.title = "修改贵族";
      });
    },
    /** 提交按钮 */
    submitForm() {
      console.log("colour",this.form.colour)
      if(this.form.colour){
        this.form.nobleBubble = this.form.colour+","+this.form.nobleBubble;
      }
      console.log(this.form)
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.nobleId != null) {
            updateNoble(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addNoble(this.form).then(response => {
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
      const nobleIds = row.nobleId || this.ids;
      this.$modal.confirm('是否确认删除贵族编号为"' + nobleIds + '"的数据项？').then(function() {
        return delNoble(nobleIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('noble/noble/export', {
        ...this.queryParams
      }, `noble_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
