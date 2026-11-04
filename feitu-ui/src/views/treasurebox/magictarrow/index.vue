<template>
  <div class="app-container">
    <el-tabs v-model="activeName" @tab-click="handleClick">
      <el-tab-pane v-for="(v,i) in tabsList" :key="i" :label="v.label" :name="v.id"></el-tab-pane>
    </el-tabs>
    <div class="eacthsbox">
      <div class="eacthsbox-left" id="main"></div>
      <div class="eacthsbox-right" id="rightmain"></div>
    </div>
  </div>
</template>

<script>
import {
  tarbox, tarboxResult, gashaponRevenueRatioHistory, gashaponRevenueRatioNow, treasureboxRevenueRatioHistory, treasureboxRevenueRatioNow
} from "@/api/treasurebox/tar";
import * as echarts from 'echarts';
import {loadHuntData, loadHuntDataHis} from "../../../api/hunt/tar";

export default {
  name: "Plcaedetalis",
  data() {
    return {
      activeName:'',
      tabsList: [{
        label: '塔罗牌',
        id: '0'
      },
        {
          label: '宝箱',
          id: '1'
        },
        {
          label: '扭蛋机',
          id: '2'
        },
        {
          label: '幸运夺宝',
          id: '3'
        }
        ],
      historyResult:{
        consumption: 0,
        prizeCurrency: 0
      },
      nowResult:{
        consumption: 0,
        prizeCurrency: 0
      },
    };
  },
  created() {
    loadHuntData().then(res => {
      this.nowResult.consumption = res.data.consumption;
      this.nowResult.prizeCurrency = res.data.prizeCurrency;
      this.initCharts(); // 在获取数据后调用initChart方法
    });
    loadHuntDataHis().then(res => {
      this.historyResult.consumption = res.data.consumption;
      this.historyResult.prizeCurrency = res.data.prizeCurrency;
      this.initChart(); // 在获取数据后调用initChart方法
    });
    treasureboxRevenueRatioNow().then(res => {
      this.nowResult.consumption = res.data.consumption;
      this.nowResult.prizeCurrency = res.data.prizeCurrency;
      this.initCharts(); // 在获取数据后调用initChart方法
    });
    treasureboxRevenueRatioHistory.then(res => {
      this.historyResult.consumption = res.data.consumption;
      this.historyResult.prizeCurrency = res.data.prizeCurrency;
      this.initChart(); // 在获取数据后调用initChart方法
    });
    gashaponRevenueRatioHistory().then(res => {
      this.historyResult.consumption = res.data.consumption;
      this.historyResult.prizeCurrency = res.data.prizeCurrency;
      this.initChart(); // 在获取数据后调用initChart方法
    });
    gashaponRevenueRatioNow().then(res => {
      this.nowResult.consumption = res.data.consumption;
      this.nowResult.prizeCurrency = res.data.prizeCurrency;
      this.initCharts(); // 在获取数据后调用initChart方法
    });
    tarbox().then(res => {
      this.historyResult.consumption = res.data.consumption;
      this.historyResult.prizeCurrency = res.data.prizeCurrency;
      this.initChart(); // 在获取数据后调用initChart方法
    });
    tarboxResult().then(res => {
      this.nowResult.consumption = res.data.consumption;
      this.nowResult.prizeCurrency = res.data.prizeCurrency;
      this.initCharts(); // 在获取数据后调用initChart方法
    });
  },
  methods: {
    // 根据不同的标签加载不同的数据和图表
    handleClick(tab) {
      if (tab.name === '0') {
        this.loadTarotData();
      }else if (tab.name === '1') {
        this.loadBoxData();
      } else if (tab.name === '2') {
        this.loadGashaponData();
      }else if (tab.name === '3'){
        this.loadHuntData()
      }
    },
    loadBoxData(){
      treasureboxRevenueRatioHistory().then((res) => {
        this.historyResult = res.data;
        this.initChart('main');
      });
      treasureboxRevenueRatioNow().then((res) => {
        this.nowResult = res.data;
        this.initCharts('rightmain');
      });
    },
    loadTarotData() {
      tarbox().then((res) => {
        this.historyResult = res.data;
        this.initChart('main');
      });
      tarboxResult().then((res) => {
        this.nowResult = res.data;
        this.initCharts('rightmain');
      });
    },
    loadGashaponData() {
      gashaponRevenueRatioHistory().then((res) => {
        this.historyResult = res.data;
        this.initChart('main');
      });
      gashaponRevenueRatioNow().then((res) => {
        this.nowResult = res.data;
        this.initCharts('rightmain');
      });
    },
    loadHuntData(){
      loadHuntDataHis().then((res) => {
        this.historyResult = res.data;
        this.initChart('main');
      });
      loadHuntData().then((res) => {
        this.nowResult = res.data;
        this.initCharts('rightmain');
      });
    },
    initChart() {
      let chartDom = document.getElementById('main');
      let myChart = echarts.init(chartDom);
      let option;
      option = {
        title: {
          text: '历史记录',
          left: 'center'
        },
        tooltip: {
          trigger: 'item',
          formatter: "{a} <br/>{b}: {c} ({d}%)"
        },
        label: {
          show: true,
          formatter: '{b}: {c} ({d}%)',
        },
        labelLine: {  //删除指示线
          show: false
        },
        series: [
          {
            type: 'pie',
            radius: '50%',
            labelLine: {  //删除指示线
              show: false
            },
            data: [
              {value: this.historyResult.consumption, name: '收益'},
              {value: this.historyResult.prizeCurrency, name: '参与'},
            ],
            emphasis: {
              labelLine: {  //删除指示线
                show: false
              },
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      };

      option && myChart.setOption(option);
    },
    initCharts() {
      let chartDom = document.getElementById('rightmain');
      let myChart = echarts.init(chartDom);
      let option;

      option = {
        title: {
          text: '今日记录',
          left: 'center'
        },
        tooltip: {
          trigger: 'item',
          formatter: "{a} <br/>{b}: {c} ({d}%)"
        },
        label: {
          show: true,
          formatter: '{b}: {c} ({d}%)',

        },
        labelLine: {  //删除指示线
          show: false
        },
        // legend: {
        //   orient: 'vertical',
        //   left: 'left'
        // },
        series: [
          {
            labelLine: {  //删除指示线
              show: false
            },
            type: 'pie',
            radius: '50%',
            data: [
              {value: this.nowResult.consumption, name: '收益'},
              {value: this.nowResult.prizeCurrency, name: '参与'},

            ],
            emphasis: {
              labelLine: {  //删除指示线
                show: false
              },
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      };

      option && myChart.setOption(option);
    },
    // handleClick(item) {
    //   // if(table.)
    // },
  //   getHistoryResult() {
  //     tarbox.then(res => {
  //       console.log("asdadsa")
  //       this.data = res.data()
  //     })
  //   }
  },
  mounted() {
    this.initChart()
    this.initCharts()
    this.loadTarotData();
  },

};
</script>
<style>
.eacthsbox {
  width: 100%;
  height: 600px;
  display: flex;
}

.eacthsbox-left {
  height: 100%;
  flex: 1;
}

.eacthsbox-right {
  height: 100%;
  flex: 1;
}
</style>
