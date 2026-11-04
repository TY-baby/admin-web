<template>
	<div class="page">
		<!-- 顶部导航栏 -->
		<div class="top">
			<div class="top-title">
				<el-tabs v-model="activeName" @tab-click="handleClick" style="padding-left: 50px;">
					<el-tab-pane label="首页" name="first">
						<!-- 内部内容 -->
						<div class="center" style="display: inline-flex; margin-bottom: 15px;">
							<!-- 内部左边导航栏 -->
							<div class="center-left">
								<el-menu :default-active="activeIndex2" class="el-menu-vertical-demo" @open="handleOpen"
									@close="handleClose">
									<el-menu-item index="11">
										<span>结算管理</span>
									</el-menu-item>
									<el-menu-item index="22">
										<span>频道礼物价值</span>
									</el-menu-item>
								</el-menu>
							</div>

							<div class="center-right" style="margin-left: 20px; border-radius: 20px; padding: 10px;">
								<div class="right-title">
									<span style="color: #16be54; font-weight: 600;">自动结算流程</span>

								</div>
								<div class="right-notice">
									<span class="notice-span">1、签约主播收到兔币(被冻结不能提现)</span>
									<span class="notice-span">2、到达结算日，按家族分成比例自动分配兔币</span>
									<span class="notice-span">3、家族和主播分别得到荔枝(可提现)</span>
								</div>
								<div style="margin-left: 50px;">
									<span
										style="font-size: 13px; text-align: center; color: darkgray;">注:结算后，兔币自动进入家族所有者账户，所有者可通过关注做信公众号「兔币FM服务」提现兔币;如需大额提现，请点击申请虑现。如有疑问。请联系客服QQ:123456789</span>
								</div>
								<div style="margin-top: 80px;">
									<div style="margin-left: 40px; padding: 10px;">剩余兔币:</div>
									<span
										style="color: red; font-size: 25px; font-weight: 600; margin-left: 50px;">0</span>
									<el-button type="success" style="margin-left: 80px;">提现申请</el-button>
									<el-button type="success" style="margin-left: 55%;"
										@click="formOut()">导出明细表</el-button>
									<el-button type="primary" style="margin-left: 20px;">查看结算函</el-button>
								</div>
								<div style="padding: 10px 0 10px 40px;">
									<div class="center-year" style="padding: 10px;">
										结算年份：
										<el-date-picker v-model="gysForm.year" type="year" placeholder="选择年份"
											format="yyyy" value-format="yyyy" style="width: 20%;" />
									</div>
									<div class="center-month" style="padding: 10px;">
										结算月份：
										<el-date-picker popper-class="due_month" style="width: 20%;"
											v-model="gysForm.month" type="month" format="M月" value-format="M"
											placeholder="选择月份">
										</el-date-picker>
									</div>
									<div class="center-year" style="padding: 10px;">
										结算周期：
										<el-select v-model="value" style="width: 20%;">
											<el-option v-for="item in options" :key="item.value" :label="item.label"
												:value="item.value">
											</el-option>
										</el-select>
									</div>
								</div>
								<div class="from" style="height: 200px;">
									<el-table :data="tableData"
										style="width: 100%; font-size: 15px; text-align: center;" max-height="200">
										<el-table-column fixed prop="name" label="主播名" width="120">
										</el-table-column>
										<el-table-column prop="rangeId" label="波段号" width="80">
										</el-table-column>
										<el-table-column prop="frequencyId" label="频道号" width="80">
										</el-table-column>
										<el-table-column prop="frequencyName" label="频道名称" width="80">
										</el-table-column>
										<el-table-column prop="days" label="直播有效天数" width="100">
										</el-table-column>
										<el-table-column prop="tbCount" label="打赏兔币收入(兔币数)" width="120">
										</el-table-column>
										<el-table-column prop="reachCount" label="达标奖金(人民币元)" width="120">
										</el-table-column>
										<el-table-column prop="stimulateCount" label="激励奖励" width="120">
										</el-table-column>
										<el-table-column prop="stimulateMoney" label="激励奖励(人民币元)" width="120">
										</el-table-column>
										<el-table-column prop="otherCount" label="平台其他奖励(人民币元)" width="120">
										</el-table-column>
										<el-table-column prop="totalCount" label="合计金额(人民币元)" width="120">
										</el-table-column>
									</el-table>
								</div>
							</div>
						</div>
					</el-tab-pane>
					<el-tab-pane label="主播管理" name="second">22</el-tab-pane>
					<el-tab-pane label="结算管理" name="third">33</el-tab-pane>
					<el-tab-pane label="数据中心" name="four">44</el-tab-pane>
				</el-tabs>
				<!-- <div class="logo float-left">
					<img class="logo-img" src="../../../assets/logo/logo.png" />
					<span class="title-span">飞兔</span>
				</div> -->

				<!-- <div class="top-navigation float-left">
					<el-menu :default-active="activeIndex" router="true" class="el-menu-demo" mode="horizontal"
						@select="handleSelect">
						<el-menu-item index="/guildSettlement">首页</el-menu-item>
						<el-menu-item index="2">主播管理</el-menu-item>
						<el-menu-item index="3">结算管理</el-menu-item>
						<el-menu-item index="4">数据中心</el-menu-item>
					</el-menu>
				</div> -->

				<!-- <div class="loginout ">
					<span class="out-span">退出</span>
				</div> -->
			</div>
		</div>


	</div>
</template>

<script>
	import FileSaver from 'file-saver'
	// import XLSX from 'xlsx'

	export default {
		name: "",
		data() {
			return {
				activeName: 'first',
				gysForm: {
					year: '',
					month: ''
				},
				options: [{
					value: '选项1',
					label: '已结算'
				}, {
					value: '选项2',
					label: '未结算'
				}],
				value: '',
				tableData: [{
					name: '飞兔桑',
					rangeId: '123456',
					frequencyId: '',
					frequencyName: '',
					days: '100',
					tbCount: '1000',
					reachCount: '1000',
					stimulateCount: '1000',
					stimulateMoney: '1000',
					otherCount: '1000',
					totalCount: '100000',
				}]
			};

		},
		created() {

		},
		methods: {
			handleSelect(key, keyPath) {},
			handleOpen(key, keyPath) {},
			handleClose(key, keyPath) {},
			formOut() {
				console.log('111')
				// 1.生成Excel工作簿对象
				var wb = XLSX.utils.table_to_book(document.querySelector('#educe-table'));
				// 2.手机号，身份证号等会默认使用科学计数法表示，则需要这样设置
				var wb = XLSX.utils.table_to_book(
					document.querySelector("#educe-table"), {
						raw: true
					}
				);
				// 获取二进制字符串作为输出
				var wbout = XLSX.write(wb, {
					bookType: 'xlsx',
					book: true,
					type: 'array',
				})
				try {
					FileSaver.saveAs(
						// Blob: 对象表示一个不可变 原始数据的类文件对象,不一定是JS原生格式的数据。
						// File: 基于Blob，继承了blob的功能并将其扩展使其支持用户系统上的文件。
						new Blob([wbout], {
							type: 'appliction/octet-stream'
						}),
						// 设置导出的文件名称可随意
						'result.xlsx'
					)
				} catch (e) {
					if (typeof console != 'undefined') console.log(e, wbout);
				}
				// 返回一个新创建的Blob对象，其内容由参数中给定的数组串联组成。
				return wbout
			}


		}
	}
</script>

<style>
	.page {
		background-color: #eeeeee;
	}

	.top-title {
		width: 100%;
		border: 1px solid #000000;
	}

	.float-left {
		float: left;
	}

	.logo {
		width: 200px;
		margin-left: 100px;
	}

	.logo-img {
		vertical-align: middle;
	}

	.title-span {
		color: black;
		font-size: 30px;
		font-weight: 700;
		line-height: 60px;
	}

	.el-menu.el-menu--horizontal {
		height: 60px;
		background-color: #eeeeee;
	}

	.el-menu--horizontal>.el-menu-item.is-active {
		border-bottom: 2px solid #000000;
		color: #303133;
	}

	.el-menu--horizontal>.el-menu-item {
		height: 60px;
		line-height: 60px;
	}

	.out-span {
		margin-left: 50%;
		line-height: 60px;
		font-weight: 600;
	}

	.center-left {
		width: 200px;
		height: 100%;
		margin-top: 10px;
	}

	.el-menu-vertical-demo {
		width: 100%;
		height: 110px;
		text-align: center;
		border-radius: 10px;
	}

	.center-right {
		width: 100%;
		height: 100%;
		background-color: white;
	}

	.right-notice {}

	.notice-span {
		width: 300px;
		height: 50px;
		line-height: 50px;
		background-color: #eeeeee;
		border-radius: 5px;
		padding: 10px;
		font-size: 15px;
		margin-left: 50px;
		padding-right: 50px;
	}

	.due_month .el-date-picker__header {
		display: none;
	}

	.el-tabs__item.is-active {
		color: skyblue;
	}

	.el-tabs__active-bar {
		position: absolute;
		bottom: 0;
		left: 0;
		height: 2px;
		background-color: skyblue;
		z-index: 1;
	}

	.el-tabs__item:hover {
		color: skyblue;
	}

</style>
