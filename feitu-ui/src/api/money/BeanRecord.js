import request from '@/utils/request'

// 查询主播收益记录列表
export function listBeanRecord(query) {
  return request({
    url: '/money/BeanRecord/list',
    method: 'get',
    params: query
  })
}

// 查询主播收益记录详细
export function getBeanRecord(id) {
  return request({
    url: '/money/BeanRecord/' + id,
    method: 'get'
  })
}

// 新增主播收益记录
export function addBeanRecord(data) {
  return request({
    url: '/money/BeanRecord',
    method: 'post',
    data: data
  })
}

// 修改主播收益记录
export function updateBeanRecord(data) {
  return request({
    url: '/money/BeanRecord',
    method: 'put',
    data: data
  })
}

// 删除主播收益记录
export function delBeanRecord(id) {
  return request({
    url: '/money/BeanRecord/' + id,
    method: 'delete'
  })
}
