import request from '@/utils/request'

// 查询按厅统计当天直播时长和流水列表
export function listDuration(query) {
  return request({
    url: '/operate/duration/list',
    method: 'get',
    params: query
  })
}

// 查询按厅统计当天直播时长和流水详细
export function getDuration(id) {
  return request({
    url: '/operate/duration/' + id,
    method: 'get'
  })
}

// 新增按厅统计当天直播时长和流水
export function addDuration(data) {
  return request({
    url: '/operate/duration',
    method: 'post',
    data: data
  })
}

// 修改按厅统计当天直播时长和流水
export function updateDuration(data) {
  return request({
    url: '/operate/duration',
    method: 'put',
    data: data
  })
}

// 删除按厅统计当天直播时长和流水
export function delDuration(id) {
  return request({
    url: '/operate/duration/' + id,
    method: 'delete'
  })
}
