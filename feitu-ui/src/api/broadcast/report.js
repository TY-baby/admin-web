import request from '@/utils/request'

// 查询房间举报列表
export function listReport(query) {
  return request({
    url: '/broadcast/report/list',
    method: 'get',
    params: query
  })
}

// 查询房间举报详细
export function getReport(reportId) {
  return request({
    url: '/broadcast/report/' + reportId,
    method: 'get'
  })
}

// 新增房间举报
export function addReport(data) {
  return request({
    url: '/broadcast/report',
    method: 'post',
    data: data
  })
}

// 修改房间举报
export function updateReport(data) {
  return request({
    url: '/broadcast/report',
    method: 'put',
    data: data
  })
}
// 处理房间举报
export function handleReport(data) {
  console.log("处理房间举报")
  console.log(data)
  return request({
    url: '/broadcast/report/handleReport',
    method: 'put',
    data: data
  })
}

// 删除房间举报
export function delReport(reportId) {
  return request({
    url: '/broadcast/report/' + reportId,
    method: 'delete'
  })
}
