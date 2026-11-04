<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="用户ID" prop="userID">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入用户ID"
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
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="primary"-->
<!--          plain-->
<!--          icon="el-icon-plus"-->
<!--          size="mini"-->
<!--          @click="handleAdd"-->
<!--          v-hasPermi="['audio:audio:add']"-->
<!--        >新增</el-button>-->
<!--      </el-col>-->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['audio:audio:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>


    <el-table v-loading="loading" :data="audioList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="录音id" align="center" prop="audioId" />
      <el-table-column label="播放" align="center" prop="" >
        <template slot-scope="scope">
          <image-preview :src="scope.row.audioImg" :width="50" :height="50"
          />
        </template>
      </el-table-column>
      <el-table-column label="用户id" align="center" prop="userId" />
      <el-table-column label="录音图片" align="center" prop="audioImg" >
        <template slot-scope="scope">
<!--          <el-button v-if="scope.row.audioStatus" type="primary" @click="updateAudioStatus(scope.row,1)" plain size="mini">播放</el-button>-->
<!--          <el-button type="success" v-if="scope.row.audioPath" icon="el-icon-video-pause" circle></el-button>-->
          <el-button type="text" @click="handlePlay(scope.row)">播放</el-button>
        </template>
      </el-table-column>
      <el-table-column label="录音标题" align="center" prop="audioTitle" />
      <el-table-column label="音频标签id" align="center" prop="audioKindId" />
      <el-table-column label="音频描述" align="center" prop="audioDescribe" />
      <el-table-column label="录音创建时间" align="center" prop="audioCreateTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.audioCreateTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="音频时长" align="center" prop="audioTime" width="180">
        <template slot-scope="scope">
          <span>{{scope.row.audioTime}}s</span>
        </template>
      </el-table-column>
      <el-table-column label="音频状态" align="center" prop="audioStatus" >
        <template slot-scope="scope">
          <el-button v-if="scope.row.audioStatus==0" type="primary" @click="updateAudioStatus(scope.row,1)" plain size="mini">通过</el-button>
          <el-button v-if="scope.row.audioStatus==1" type="danger" @click="updateAudioStatus(scope.row,0)" plain size="mini">驳回</el-button>
        </template>
      </el-table-column>
<!--      <el-table-column label="审核" align="center" prop="isDelete" ></el-table-column>-->
<!--      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">-->
<!--        <template slot-scope="scope">-->
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-edit"-->
<!--            @click="handleUpdate(scope.row)"-->
<!--            v-hasPermi="['audio:audio:edit']"-->
<!--          >修改</el-button>-->
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-delete"-->
<!--            @click="handleDelete(scope.row)"-->
<!--            v-hasPermi="['audio:audio:remove']"-->
<!--          >删除</el-button>-->
<!--        </template>-->
<!--      </el-table-column>-->
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />
    <el-dialog title="录音播放" :visible.sync="dialogVisible" width="20%" :before-close="stop">
      <template>
        <center>
          <audio
            :src="src"
            autoplay="autoplay"
            controls="controls"
            ref="audio"
          >Your browser does not support the audio element.</audio>
        </center>
      </template>
    </el-dialog>
    <!-- 添加或修改录音对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="录音图片" prop="audioImg">
          <el-input v-model="form.audioImg" placeholder="请输入录音图片" />
        </el-form-item>
        <el-form-item label="录音标题" prop="audioTitle">
          <el-input v-model="form.audioTitle" placeholder="请输入录音标题" />
        </el-form-item>
        <el-form-item label="音频标签id" prop="audioKindId">
          <el-input v-model="form.audioKindId" placeholder="请输入音频标签id" />
        </el-form-item>
        <el-form-item label="音频描述" prop="audioDescribe">
          <el-input v-model="form.audioDescribe" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="录音创建时间" prop="audioCreateTime">
          <el-date-picker clearable
            v-model="form.audioCreateTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择录音创建时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="音频时长" prop="audioTime">
          <el-date-picker clearable
            v-model="form.audioTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择音频时长">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="删除" prop="isDelete">
          <el-input v-model="form.isDelete" placeholder="请输入删除" />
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
import { listAudio, getAudio, delAudio, addAudio, updateAudio } from "@/api/audio/audio";

export default {
  name: "Audio",
  data() {
    return {
      // 遮罩层
      loading: true,
      dialogVisible: false,
      src: "",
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
      // 录音表格数据
      audioList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        audioImg: null,
        audioTitle: null,
        audioKindId: null,
        audioDescribe: null,
        audioCreateTime: null,
        audioTime: null,
        audioStatus: null,
        audioPath:null,
        isDelete: null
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
    handlePlay(row){
      this.src = row.audioPath;
      this.play();
    },
    play() {
      this.dialogVisible = true;
      this.$refs.audio.play();
    },
    stop() {
      this.dialogVisible = false;
      this.$refs.audio.pause();
      this.$refs.audio.currentTime = 0;
    },
    updateAudioStatus(row,status){
      row.audioStatus = status
      updateAudio(row).then(response => {
        this.$modal.msgSuccess("修改成功");
        this.open = false;
        this.getList();
      });
    },
    /** 查询录音列表 */
    getList() {
      this.loading = true;
      listAudio(this.queryParams).then(response => {
        this.audioList = response.rows;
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
        audioId: null,
        audioImg: null,
        audioTitle: null,
        audioKindId: null,
        audioDescribe: null,
        audioCreateTime: null,
        audioTime: null,
        audioStatus: null,
        isDelete: null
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
      this.ids = selection.map(item => item.audioId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加录音";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const audioId = row.audioId || this.ids
      getAudio(audioId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改录音";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.audioId != null) {
            updateAudio(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addAudio(this.form).then(response => {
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
      const audioIds = row.audioId || this.ids;
      this.$modal.confirm('是否确认删除录音编号为"' + audioIds + '"的数据项？').then(function() {
        return delAudio(audioIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('audio/audio/export', {
        ...this.queryParams
      }, `audio_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
