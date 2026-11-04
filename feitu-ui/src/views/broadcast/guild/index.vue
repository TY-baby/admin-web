<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="公会名称" prop="guildName">
        <el-input
          v-model="queryParams.guildName"
          placeholder="请输入公会名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="审核状态" prop="guildType">
        <el-select v-model="queryParams.guildType" clearable placeholder="请选择">
          <el-option
            v-for="item in options"
            :key="item.guildType"
            :label="item.label"
            :value="item.guildType">
          </el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="提现方式" prop="inviteStatus">
        <el-select v-model="queryParams.guildMode" placeholder="请选择提现方式" clearable>
          <el-option
            v-for="dict in dict.type.broadcast_guild_mode"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>

      <el-form-item label="创建日期" label-width="160">
        <div class="block">
          <el-date-picker
            v-model="dateRange"
            type="datetimerange"
            :picker-options="pickerOptions"
            value-format="yyyy-MM-dd HH:mm:ss"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            align="right"
          />
        </div>
      </el-form-item>


      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-if="false"
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['broadcast:guild:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-if="true"
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['broadcast:guild:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-if="false"
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['broadcast:guild:remove']"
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
          v-hasPermi="['broadcast:guild:export']"
          v-if="false"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="guildList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="公会ID" align="center" prop="guildId"/>
      <el-table-column label="公会头像" align="center" prop="guildHead" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.guildHead" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="公会名称" align="center" prop="guildName"/>
      <el-table-column label="公会简介" align="center" prop="guildBlurb"   :show-overflow-tooltip='true'/>
      <el-table-column label="公会公告" align="center" prop="guildNotice"   :show-overflow-tooltip='true'/>
      <el-table-column label="企业法人姓名" align="center" prop="legalName" />
      <el-table-column label="法人邮箱" align="center" prop="legalEmail" />
      <el-table-column label="法人手机号" align="center" prop="legalPhone" />
      <el-table-column label="法人微信" align="center" prop="legalWechat" />
      <el-table-column label="企业法人身份证号" align="center" prop="legalCard" />
      <el-table-column label="公司名称" align="center" prop="companyName" />
      <el-table-column label="公司地址" align="center" prop="companyAddress" />
      <el-table-column label="统一社会信用代码" align="center" prop="guildUscc" />
      <el-table-column label="代理人姓名" align="center" prop="agentName" />
      <el-table-column label="代理人手机号" align="center" prop="agentPhone" />
      <el-table-column label="代理人微信" align="center" prop="agentWechat" />
      <el-table-column label="代理人邮箱" align="center" prop="agentEmail" />
      <el-table-column label="代理人身份证号" align="center" prop="agentCard" />
      <el-table-column label="公司账户名" align="center" prop="companyAccount" />
      <el-table-column label="公司开户银行" align="center" prop="companyBank" />
      <el-table-column label="公司开户账号" align="center" prop="companyNumber" />
<!--      <el-table-column label="结算税点" align="center" prop="taxPoint" />-->
      <el-table-column label="法人身份证正面" align="center" prop="legalCardFront" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.legalCardFront" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="法人身份证反面" align="center" prop="legalCardBack" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.legalCardBack" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="营业执照" align="center" prop="guildLicense" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.guildLicense" :width="50" :height="50"/>
        </template>
      </el-table-column>

      <el-table-column label="开户许可证" align="center" prop="accountPermit" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.accountPermit" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="营业性演出许可证" align="center" prop="performancePermit" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.performancePermit" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="提现方式" align="center" prop="guildMode">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.broadcast_guild_mode" :value="scope.row.guildMode"/>
        </template>
      </el-table-column>

      <el-table-column prop="guildType" label="审核状态" width="80">
        <template slot-scope="scope">
          <el-button v-if="scope.row.guildType==0" type="warning" plain size="mini"
                     :disabled="!checkPermi(['broadcast:guild:examine'])"
                     @click="examine(scope.row)">审核</el-button>
          <el-button v-else-if="scope.row.guildType==1" type="primary" plain disabled size="mini">通过</el-button>
          <el-button v-else-if="scope.row.guildType==2" type="danger" plain disabled size="mini">驳回</el-button>
          <el-button v-else-if="scope.row.guildType==3" type="Info" plain disabled size="mini">注册</el-button>
          <el-button v-else-if="scope.row.guildType==4" type="Info" plain disabled size="mini">简介</el-button>
        </template>
      </el-table-column>

      <el-table-column label="审核备注" align="center" prop="guildNotes"   :show-overflow-tooltip='true'/>
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['broadcast:guild:edit']"
            v-if="false"
          >成员管理
          </el-button>
          <el-button
            size="mini"
            type="text"
            @click="examine(scope.row)"
            v-hasPermi="['broadcast:guild:examine']"
            :disabled="scope.row.guildType!=0"
          >审核
          </el-button>
          <el-button
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['broadcast:guild:edit']"
            v-if="true"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['broadcast:guild:remove']"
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

    <!-- 添加或修改公会对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules"  label-width="100px">
        <div v-if="displaystatus==1">
          <el-form-item label="公会头像" prop="guildHead">
            <image-upload :limit="1" v-model="form.guildHead" disabled/>
          </el-form-item>

<!--          <el-form-item label="公会名称" prop="guildName"  >-->
<!--            <el-input v-model="form.guildName" placeholder="请输入公会名称" />-->
<!--          </el-form-item>-->

          <el-form-item label="公会简介" prop="guildBlurb">
            <el-input v-model="form.guildBlurb" type="textarea" placeholder="请输入内容" style="width: 80%" :rows="5"/>
          </el-form-item>
          <el-form-item label="公会公告" prop="guildNotice">
            <el-input v-model="form.guildNotice" type="textarea" placeholder="请输入内容" style="width: 80%"  :rows="5" />
          </el-form-item>


<!--          <el-form-item label="企业法人姓名" prop="legalName">-->
<!--            <el-input v-model="form.legalName" placeholder="请输入企业法人姓名" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="法人邮箱" prop="legalEmail">-->
<!--            <el-input v-model="form.legalEmail" placeholder="请输入法人邮箱" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="法人手机号" prop="legalPhone">-->
<!--            <el-input v-model="form.legalPhone" placeholder="请输入法人手机号" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="法人微信" prop="legalWechat">-->
<!--            <el-input v-model="form.legalWechat" placeholder="请输入法人微信" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="企业法人身份证号" prop="legalCard">-->
<!--            <el-input v-model="form.legalCard" placeholder="请输入企业法人身份证号" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="公司名称" prop="companyName">-->
<!--            <el-input v-model="form.companyName" placeholder="请输入公司名称" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="公司地址" prop="companyAddress">-->
<!--            <el-input v-model="form.companyAddress" placeholder="请输入公司地址" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="统一社会信用代码" prop="guildUscc">-->
<!--            <el-input v-model="form.guildUscc" placeholder="请输入统一社会信用代码" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="代理人姓名" prop="agentName">-->
<!--            <el-input v-model="form.agentName" placeholder="请输入代理人姓名" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="代理人手机号" prop="agentPhone">-->
<!--            <el-input  v-model="form.agentPhone" placeholder="请输入代理人手机号" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="代理人微信" prop="agentWechat">-->
<!--            <el-input v-model="form.agentWechat" placeholder="请输入代理人微信" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="代理人邮箱" prop="agentEmail">-->
<!--            <el-input v-model="form.agentEmail" placeholder="请输入代理人邮箱" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="代理人身份证号" prop="agentCard">-->
<!--            <el-input v-model="form.agentCard" placeholder="请输入代理人身份证号" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="公司账户名" prop="companyAccount">-->
<!--            <el-input v-model="form.companyAccount" placeholder="请输入公司账户名" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="公司开户银行" prop="companyBank">-->
<!--            <el-input v-model="form.companyBank" placeholder="请输入公司开户银行" />-->
<!--          </el-form-item>-->
<!--          <el-form-item label="公司开户账号" prop="companyNumber">-->
<!--            <el-input v-model="form.companyNumber" placeholder="请输入公司开户账号" />-->
<!--          </el-form-item>-->
<!--&lt;!&ndash;          <el-form-item label="结算税点" prop="taxPoint">&ndash;&gt;-->
<!--&lt;!&ndash;            <el-input v-model="form.taxPoint" placeholder="请输入结算税点" />&ndash;&gt;-->
<!--&lt;!&ndash;          </el-form-item>&ndash;&gt;-->
<!--          <el-form-item label="法人身份证正面" prop="legalCardFront">-->
<!--            <image-upload :limit="1" v-model="form.legalCardFront"/>-->
<!--          </el-form-item>-->
<!--          <el-form-item label="法人身份证反面" prop="legalCardBack">-->
<!--            <image-upload  :limit="1" v-model="form.legalCardBack"/>-->
<!--          </el-form-item>-->
<!--          <el-form-item label="营业执照" prop="guildLicense">-->
<!--            <image-upload :limit="1" v-model="form.guildLicense"/>-->
<!--          </el-form-item>-->
<!--          <el-form-item label="开户许可证" prop="accountPermit">-->
<!--            <image-upload  :limit="1" v-model="form.accountPermit"/>-->
<!--          </el-form-item>-->
<!--          <el-form-item label="营业性演出许可证" prop="performancePermit">-->
<!--            <image-upload  :limit="1" v-model="form.performancePermit"/>-->
<!--          </el-form-item>-->
        </div>
<!--        <el-form-item label="提现方式" prop="anchorType">-->
<!--          <el-select v-model="form.guildMode" placeholder="提现方式">-->
<!--            <el-option-->
<!--              v-for="dict in dict.type.	broadcast_guild_mode"-->
<!--              :key="dict.value"-->
<!--              :label="dict.label"-->
<!--              :value="dict.value"-->
<!--            ></el-option>-->
<!--          </el-select>-->
<!--        </el-form-item>-->
        <div v-if="displaystatus==2">
          <el-form-item prop="guildId"></el-form-item>
          <el-form-item label="备注：" prop="guildNotes">
            <el-input v-model="form.guildNotes" placeholder="请输入备注内容"/>
          </el-form-item>
          <el-form-item label="" prop="guildType">
          <el-radio v-model="form.guildType" :label="1">通过</el-radio>
          <el-radio v-model="form.guildType" :label="2">驳回</el-radio>
          </el-form-item>
        </div>
      </el-form>

      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 管理人员 -->
<!--    <el-dialog :title="memberTitle" :visible.sync="memberOpen" width="80%"  >-->

<!--      <el-form :model="queryMemberParams" ref="queryMemberForm" size="small" :inline="true" v-show="showSearch" label-width="68px">-->
<!--        <el-form-item label="用户ID" prop="roomTitle">-->
<!--          <el-input-->
<!--            v-model="queryMemberParams.userId"-->
<!--            placeholder="请输入用户ID"-->
<!--            clearable-->
<!--            @keyup.enter.native="handleMemberQuery"-->
<!--          />-->
<!--        </el-form-item>-->
<!--        <el-form-item label="用户昵称/手机号" label-width="120px" prop="roomPassword">-->
<!--          <el-input-->
<!--            v-model="queryMemberParams.phonenumber"-->
<!--            placeholder="请输入用户昵称/手机号"-->
<!--            clearable-->
<!--            @keyup.enter.native="handleMemberQuery"-->
<!--          />-->
<!--        </el-form-item>-->

<!--        <el-form-item label="房间角色" prop="guildType">-->
<!--          <el-select v-model="queryMemberParams.roleName" clearable placeholder="请选择">-->
<!--                        <el-option-->
<!--                          v-for="item in roleList"-->
<!--                          :key="item.guildType"-->
<!--                          :label="item.label"-->
<!--                          :value="item.guildType">-->
<!--                        </el-option>-->
<!--          </el-select>-->
<!--        </el-form-item>-->

<!--        <el-form-item>-->
<!--          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleMemberQuery">搜索</el-button>-->
<!--          <el-button icon="el-icon-refresh" size="mini" @click="resetMemberQuery">重置</el-button>-->
<!--        </el-form-item>-->
<!--      </el-form>-->


<!--      <el-table v-loading="loadingMember" :data="userList" @selection-change="handleSelectionChange">-->
<!--        <el-table-column label="成员名称" align="center" prop="userName"/>-->
<!--        <el-table-column label="公会" align="center" prop="guildName"/>-->
<!--        <el-table-column label="角色" align="center" prop="roleName"/>-->
<!--        <el-table-column label="房间" align="center" prop="roomTitle"/>-->
<!--        <el-table-column label="加入时间" align="center" prop="createTime" width="180">-->
<!--          <template slot-scope="scope">-->
<!--            <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>-->
<!--          </template>-->
<!--        </el-table-column>-->
<!--      </el-table>-->

<!--      <pagination-->
<!--        v-show="memberTotal>0"-->
<!--        :total="memberTotal"-->
<!--        :page.sync="queryMemberParams.pageNum"-->
<!--        :limit.sync="queryMemberParams.pageSize"-->
<!--      />-->

<!--    </el-dialog>-->



  </div>
</template>

<script>
import {listGuild, getGuild, delGuild, addGuild, updateGuild} from "@/api/broadcast/guild";
import { checkPermi, checkRole } from "@/utils/permission"; // 权限判断函数
export default {
  dicts: ['broadcast_guild_mode'],
  name: "Guild",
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
      // 公会
      guildList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 处理时间,不允许超过当前时间段
      pickerOptions: {
        disabledDate(time) {
          return time.getTime() > Date.now();
        }
      },
      options: [{
        guildType: 0,
        label: '审核中'
      }, {
        guildType: 1,
        label: '通过'
      }, {
        guildType: 2,
        label: '驳回'
      },{
        guildType: 3,
        label: '注册'
      },{
        guildType: 4,
        label: '简介'
      }],
      dateRange: [],
      displaystatus: 0,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        guildName: null,
        guildBlurb: null,
        legalName: null,
        legalEmail: null,
        legalPhone: null,
        legalWechat: null,
        legalCard: null,
        companyName: null,
        companyAddress: null,
        guildUscc: null,
        agentName: null,
        agentPhone: null,
        agentEmail: null,
        agentWechat: null,
        agentCard: null,
        companyAccount: null,
        companyBank: null,
        companyNumber: null,
        guildType: null,
        createTime: null,
        guildMode: null
      },
      // 表单参数
      form: {},
      rules: {
        guildName: [
          { required: true, message: "请取一个响亮的公会名字吧", trigger: "blur" }
        ],
        legalName: [
          { required: true, message: "请输入企业法人姓名", trigger: "blur" }
        ],
        legalEmail: [
          {  required: true, message: "请输入邮箱地址", trigger: "blur" },
          {  type: 'email',message: '请输入正确的邮箱地址',trigger: ['blur', 'change']}
        ],
        legalPhone:[
          {  required: true, message: "请输入手机号码", trigger: "blur" },
          {  pattern: /^1[3456789]\d{9}$/, message: "请输入正确的手机号码",trigger: ['blur', 'change']}
        ],
        legalWechat:[
          { required: true, message: "请输入法人微信", trigger: "blur" }
        ],
        legalCard:[
          {  required: true, message: "请输入法人身份证号", trigger: "blur" },
          {  pattern: /^([1-6][1-9]|50)\d{4}(18|19|20)\d{2}((0[1-9])|10|11|12)(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/, message: "请输入正确的法人身份证号", trigger: ['blur', 'change'] }
        ],
        companyName:[
          { required: true, message: "请输入公司名称", trigger: "blur" }
        ],
        companyAddress:[
          { required: true, message: "请输入公司地址", trigger: "blur" }
        ],
        guildUscc:[
          { required: true, message: "请输入统一社会信用代码", trigger: "blur" },
          {   pattern:/^[0-9A-HJ-NPQRTUWXY]{2}\d{6}[0-9A-HJ-NPQRTUWXY]{10}$/ ,message: "请输入正确的统一社会信用代码", trigger: ['blur', 'change'] }
        ],
        agentName:[
          { required: true, message: "请输入代理人名称", trigger: "blur" }
        ],
        agentPhone:[
          {  required: true, message: "请输入手机号码", trigger: "blur" },
          {  pattern: /^1[3456789]\d{9}$/, message: "请输入正确的手机号码",trigger: ['blur', 'change']}
        ],
        agentEmail:[
          {  required: true, message: "请输入邮箱地址", trigger: "blur" },
          { required: true,  type: 'email',message: '请输入正确的邮箱地址',trigger: ['blur', 'change']}
        ],
        agentWechat:[
          { required: true, message: "请输入代理人微信", trigger: "blur" }
        ],
        agentCard:[
          {  required: true, message: "请输入代理人身份证号", trigger: "blur" },
          {  pattern: /^([1-6][1-9]|50)\d{4}(18|19|20)\d{2}((0[1-9])|10|11|12)(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/, message: "请输入正确的代理人身份证号", trigger: ['blur', 'change'] }
        ],
        companyAccount:[
          { required: true, message: "请输入公司账号名", trigger: "blur" }
        ],
        companyBank:[
          { required: true, message: "请输入公司开户银行", trigger: "blur" }
        ],
        companyNumber:[
          { required: true, message: "请输入公司开户账号", trigger: "blur" },
          // {  pattern: /^((4\d{3})|(5[1-5]\d{2})|(6(011|5[0-9]{2}))[0-9]{2}[0-9]{3,}|(3[47][0-9]{2})([0-9]{6,})|(3(0[0-5]|[68][0-9])[0-9]{11})|((2131|1800|35\d{3})\d{11}))$/, message: "请输入正确的公司开户账号", trigger:  ['blur', 'change'] }
          {  pattern: /^([1-9]{1})(\d{14}|\d{18})$/, message: "请输入正确的公司开户账号", trigger:  ['blur', 'change'] }
        ],

        legalCardFront:[
          { required: true, message: "请上传法人身份证国徽面", trigger: "blur" }
        ],
        legalCardBack:[
          { required: true, message: "请上传法人身份证人像面", trigger: "blur" }
        ],
        guildLicense:[
          { required: true, message: "请输上传营业执照", trigger: "blur" }
        ],
        accountPermit:[
          { required: true, message: "请输上传开户许可证", trigger: "blur" }
        ],
        guildMode:[
          { required: true, message: "请选择提现方式", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    checkPermi,
    /** 查询公会
     列表 */
    getList() {
      this.loading = true;
      listGuild(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.guildList = response.rows;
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
        guildId: null,
        guildHead: null,
        guildName: null,
        guildBlurb: null,
        guildNotice: null,
        legalName: null,
        legalEmail: null,
        legalPhone: null,
        legalWechat: null,
        legalCard: null,
        companyName: null,
        companyAddress: null,
        guildUscc: null,
        userId: null,
        agentName: null,
        agentPhone: null,
        agentEmail: null,
        agentWechat: null,
        agentCard: null,
        companyAccount: null,
        companyBank: null,
        companyNumber: null,
        taxPoint: null,
        legalCardFront: null,
        legalCardBack: null,
        guildLicense: null,
        accountPermit: null,
        performancePermit: null,
        legalHandCardFront: null,
        legalHandCardBack: null,
        guildCardFront: null,
        guildCardBack: null,
        guildHandCardFront: null,
        guildHandCardBack: null,
        guildNotes: null,
        guildType: null,
        createTime: null,
        createBy: null,
        updateTime: null,
        updateBy: null,
        delFlag: null,
        guildMode: null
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
      this.dateRange = [];
      this.resetForm("queryForm");
      this.$refs.tree.setCurrentKey(null);
      this.handleQuery();

    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.guildId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.displaystatus = 1
      this.title = "添加公会";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const guildId = row.guildId || this.ids
      getGuild(guildId).then(response => {
        this.form = response.data;
        this.open = true;
        this.displaystatus = 1
        this.title = "修改公会";
      });
    },
    /**审核**/
    examine(row) {
      this.reset();
      this.form.guildId = row.guildId || this.ids
      this.form.guildType = 1
      this.form.agentPhone =row.agentPhone
      this.open = true;
      this.displaystatus = 2
      this.title = "审核";
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.guildId != null) {
            updateGuild(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addGuild(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    // 节点单击事件
    handleNodeClick(data) {
      this.queryParams.deptId = data.id;
      this.handleQuery();
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const guildIds = row.guildId || this.ids;
      this.$modal.confirm('是否确认删除公会编号为"' + guildIds + '"的数据项？').then(function () {
        return delGuild(guildIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('broadcast/guild/export', {
        ...this.queryParams
      }, `guild_${new Date().getTime()}.xlsx`)
    }
  },

};
</script>
