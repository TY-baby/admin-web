<template>
  <div class="app-container">
    <h2 v-if="msg">{{msg}}</h2>
    <div class="eacthsbox">
      <div class="eacthsbox-top">
        <div class="eacthsbox-left" id="main"></div>
        <div class="eacthsbox-cen" id="cenmain"></div>
        <div class="eacthsbox-right" id="rightmain"></div>
      </div>
      <div class="eacthsbox-bottom" id="bottommain"></div>
    </div>
  </div>
</template>

<script>
import {getIndex} from "@/api/system/user";
import * as echarts from 'echarts';

export default {
  name: "Plcaedetalis",
  data() {
    return {
      msg:'',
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
  mounted() {

  },
  created() {
    getIndex().then(res => {
      console.log(res.data)
      if(res.data.code == 400){
        this.msg = res.data.msg
      }else{
        let regList = []
      let userList = []
      res.data.third.forEach(val =>{
        regList.push(val.registerNum)
        userList.push(val.userNum)

      })

      this.initCharts(regList,userList)
      console.log(res)
      let day =[ { value: res.data.first.todayRecharge, name: '充值' }, { value: res.data.first.todayConsume, name: '消费' }, { value: res.data.first.todayExchange, name: '收益兑换' },]
      this.initChart(day)
      let weekList = [[],[]]
      res.data.second.forEach(val =>{
        weekList[0].push(val.recharge)
        weekList[1].push(val.consume)

      })
      this.initChartCen(weekList)
      let month = [[],[]]
      let monthDay = []
      res.data.fourth.forEach((val,index)=>{
        month[0].push(val.recharge)
        month[1].push(val.consume)
        monthDay.push(index+1)
      })
      this.initChartBottom(month,monthDay)
      }
    });
  },
  methods: {
    initChart(arr) {
      console.log(arr)
      let chartDom = document.getElementById('main');
      let myChart = echarts.init(chartDom);
      let option;
      option = {
        title: {
          text: '当日充值和消费记录',
          //subtext: 'Fake Data',
          left: 'center'
        },
        tooltip: {
          trigger: 'item'
        },
        legend: {
          orient: 'vertical',
          left: 'left'
        },
        color:['#1bd9ad','#4685f6','#4747b6'],
        series: [
          {
            name: '金额',
            type: 'pie',
            radius: '76%',
            data: arr,
            emphasis: {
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
    initChartCen(arr) {
      let chartDom = document.getElementById('cenmain');
      let myChart = echarts.init(chartDom);
      let option;
      const rawData = arr;
      const totalData = [];
      for (let i = 0; i < rawData[0].length; ++i) {
        let sum = 0;
        for (let j = 0; j < rawData.length; ++j) {
          sum += rawData[j][i];
        }
        totalData.push(sum);
      }
      const grid = {
        left: 100,
        right: 100,
        top: 50,
        bottom: 50
      };
      const series = ['充值', '消费'].map((name, sid) => {
        return {
          name,
          type: 'bar',
          stack: 'total',
          barWidth: '60%',
          label: {
            show: true,
          },
          data: rawData[sid].map((d, did) => d )};
      });
      option = {
        title: {
          text: '当周充值和消费记录',
          //subtext: 'Fake Data',
          left: 'left'
        },
        legend: {
          selectedMode: false
        },
        grid,
        yAxis: {
          type: 'value'
        },
        xAxis: {
          type: 'category',
          data: ['周一', '周二', '周三', '周四', '周五', '周六', '周天']
        },
        color:['#1bd9ad','#4685f6'],
        series
      };
       option && myChart.setOption(option);
    },
    initCharts(regList,userList) {
      let chartDom = document.getElementById('rightmain');
      let myChart = echarts.init(chartDom);
      let option;
      option = {
        title: {
          text: '本周活跃人数'
        },
        tooltip: {
          trigger: 'axis'
        },
        legend: {
          data: ['使用人数', '注册人数']
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        toolbox: {
          feature: {
            saveAsImage: {}
          }
        },
        xAxis: {
          type: 'category',
          boundaryGap: false,
          data: ['周一', '周二', '周三', '周四', '周五', '周六', '周天']
        },
        yAxis: {
          type: 'value'
        },
        color:['#1bd9ad','#4685f6'],
        series: [
          {
            name: '使用人数',
            type: 'line',
            data:  userList
          },
          {
            name: '注册人数',
            type: 'line',
            data: regList
          },
        ]
      };
      option && myChart.setOption(option);
    },
    initChartBottom(arr,month) {
      let chartDom = document.getElementById('bottommain');
      let myChart = echarts.init(chartDom);
      let option;
      const rawData = arr
      const totalData = [];
      for (let i = 0; i < rawData[0].length; ++i) {
        let sum = 0;
        for (let j = 0; j < rawData.length; ++j) {
          sum += rawData[j][i];
        }
        totalData.push(sum);
      }
      const grid = {
        left: 100,
        right: 100,
        top: 50,
        bottom: 50
      };
      const series = ['充值', '消费'].map((name, sid) => {
        return {
          name,
          type: 'bar',
          stack: 'total',
          barWidth: '60%',
          label: {
            show: true,
          },
          data: rawData[sid].map((d, did) => d )};
      });
      option = {
        title: {
          text: '当月充值和消费记录',
          //subtext: 'Fake Data',
          left: 'left'
        },
        legend: {
          selectedMode: false
        },
        grid,
        yAxis: {
          type: 'value'
        },
        xAxis: {
          type: 'category',
          data: month
        },
        color:['#1bd9ad','#4685f6'],
        series
      };
       option && myChart.setOption(option);

    },

  },


};
</script>
<style lang="less" scoped>
.eacthsbox {
  width: 100%;
  height: 600px;
  .eacthsbox-top{
    width: 100%;
    height: 300px;
    display: flex;
    .eacthsbox-left {
      height: 100%;
      flex: 1;
    }
    .eacthsbox-cen{
      height: 100%;
      flex: 1;
    }

    .eacthsbox-right {
      height: 100%;
      flex: 1;
    }
  }
  .eacthsbox-bottom{
    width: 100%;
    height: 500px;
    margin-top: 20px;
  }
}


</style>
