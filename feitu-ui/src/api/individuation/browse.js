import request from '@/utils/request'

// 查询浏览痕迹记录列表
export function listBrowse(query) {
  return request({
    url: '/individuation/browse/list',
    method: 'get',
    params: query
  })
}

// 查询浏览痕迹记录详细
export function getBrowse(browseId) {
  return request({
    url: '/individuation/browse/' + browseId,
    method: 'get'
  })
}

// 新增浏览痕迹记录
export function addBrowse(data) {
  return request({
    url: '/individuation/browse',
    method: 'post',
    data: data
  })
}

// 修改浏览痕迹记录
export function updateBrowse(data) {
  return request({
    url: '/individuation/browse',
    method: 'put',
    data: data
  })
}

// 删除浏览痕迹记录
export function delBrowse(browseId) {
  return request({
    url: '/individuation/browse/' + browseId,
    method: 'delete'
  })
}
