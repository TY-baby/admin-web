import request from '@/utils/request'

// 查询青少年监护模式列表
export function listGuardianship(query) {
  return request({
    url: '/individuation/guardianship/list',
    method: 'get',
    params: query
  })
}

// 查询青少年监护模式详细
export function getGuardianship(guardianshipId) {
  return request({
    url: '/individuation/guardianship/' + guardianshipId,
    method: 'get'
  })
}

// 新增青少年监护模式
export function addGuardianship(data) {
  return request({
    url: '/individuation/guardianship',
    method: 'post',
    data: data
  })
}

// 修改青少年监护模式
export function updateGuardianship(data) {
  return request({
    url: '/individuation/guardianship',
    method: 'put',
    data: data
  })
}

// 删除青少年监护模式
export function delGuardianship(guardianshipId) {
  return request({
    url: '/individuation/guardianship/' + guardianshipId,
    method: 'delete'
  })
}
