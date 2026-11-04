import request from '@/utils/request'

// 查询幸运夺宝记录列表
export function loadHuntData() {
  return request({
    url: '/hunt_record/huntStatistics',
    method: 'get',
  })
}
export function loadHuntDataHis() {
  return request({
    url: '/hunt_record/huntStatisticsHis',
    method: 'get',
  })
}

