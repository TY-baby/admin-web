import request from '@/utils/request'

// 查询装扮列列表
export function listShop(query) {
  return request({
    url: '/titivate/shop/list',
    method: 'get',
    params: query
  })
}

// 查询装扮列详细
export function getShop(id) {
  return request({
    url: '/titivate/shop/' + id,
    method: 'get'
  })
}

// 新增装扮列
export function addShop(data) {
  return request({
    url: '/titivate/shop',
    method: 'post',
    data: data
  })
}

// 修改装扮列
export function updateShop(data) {
  return request({
    url: '/titivate/shop',
    method: 'put',
    data: data
  })
}

// 删除装扮列
export function delShop(id) {
  return request({
    url: '/titivate/shop/' + id,
    method: 'delete'
  })
}

// 更新为上架状态
export function grounding(id){
  return request({
    url: '/titivate/shop/grounding/' + id,
    method: 'put'
  })
}

export function offsale(ids){
  return request({
    url: '/titivate/shop/undercarriage/' + ids,
    method: 'put'
  })
}
export function upload(file){
  return request({
    url: '/fastDfs/upload',
    method: 'post',
    data:file
  })
}

export function delImg(path){
  return request({
    url: '/fastDfs?path=' + path,
    method: 'delete'
  })
}
