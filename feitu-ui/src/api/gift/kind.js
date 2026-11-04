import request from '@/utils/request'

// 查询礼物类型列表
export function listKind(query) {
  return request({
    url: '/gift/kind/list',
    method: 'get',
    params: query
  })
}

// 查询礼物类型详细
export function getKind(id) {
  return request({
    url: '/gift/kind/' + id,
    method: 'get'
  })
}

// 新增礼物类型
export function addKind(data) {
  return request({
    url: '/gift/kind',
    method: 'post',
    data: data
  })
}

// 修改礼物类型
export function updateKind(data) {
  return request({
    url: '/gift/kind',
    method: 'put',
    data: data
  })
}

// 删除礼物类型
export function delKind(id,delFlag) {
  return request({
    url: '/gift/kind/' + id+'/'+delFlag,
    method: 'delete'
  })
}
