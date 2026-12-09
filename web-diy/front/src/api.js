// 统一响应体约定：{ code: 0, message: 'ok', data: ... }
async function request (url, options = {}) {
  const res = await fetch(url, {
    headers: { 'Content-Type': 'application/json' },
    ...options
  })
  const body = await res.json()
  if (body.code !== 0) {
    throw new Error(body.message || '请求失败')
  }
  return body.data
}

export const api = {
  health: () => request('/api/health'),
  listWorks: () => request('/api/works'),
  getWork: id => request('/api/works/' + id),
  saveWork: payload => request('/api/works', { method: 'POST', body: JSON.stringify(payload) }),
  deleteWork: id => request('/api/works/' + id, { method: 'DELETE' }),
  submit: payload => request('/api/submit', { method: 'POST', body: JSON.stringify(payload) })
}
