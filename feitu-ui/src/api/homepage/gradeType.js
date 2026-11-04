import request from '@/utils/request'

// 查询等级类型列表
export function listGradeType(query) {
  return request({
    url: '/homepage/gradeType/list',
    method: 'get',
    params: query
  })
}

// 查询等级类型详细
export function getGradeType(id) {
  return request({
    url: '/homepage/gradeType/' + id,
    method: 'get'
  })
}

// 新增等级类型
export function addGradeType(data) {
  return request({
    url: '/homepage/gradeType',
    method: 'post',
    data: data
  })
}

// 修改等级类型
export function updateGradeType(data) {
  return request({
    url: '/homepage/gradeType',
    method: 'put',
    data: data
  })
}

// 删除等级类型
export function delGradeType(id) {
  return request({
    url: '/homepage/gradeType/' + id,
    method: 'delete'
  })
}
