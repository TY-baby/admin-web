import request from '@/utils/request'

// 查询举报动态列表
export function listReport(query) {
  return request({
    url: '/trends/report/selectReportList',
    method: 'get',
    params: query
  })
}

// 查询举报动态详细
export function getReport(reportId) {
  return request({
    url: '/trends/report/' + reportId,
    method: 'get'
  })
}

export function process(params) {
  return request({
    url: '/trends/report/process',
    method: 'post',
    data:params
  })
}


// 新增举报动态
export function addReport(data) {
  return request({
    url: '/trends/report',
    method: 'post',
    data: data
  })
}

// 修改举报动态
export function updateReport(data) {
  return request({
    url: '/trends/report',
    method: 'put',
    data: data
  })
}

// 删除举报动态
export function delReport(reportId) {
  return request({
    url: '/trends/report/' + reportId,
    method: 'delete'
  })
}
