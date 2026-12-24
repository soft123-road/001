import { apiClient } from './collection'

export const reservationApi = {
  // 创建展览预约
  createReservation: (data) => {
    console.log('📡 ReservationAPI: 准备发送 POST /reservations 请求, data:', data)
    const request = apiClient.post('/reservations', data)
    request
      .then(response => {
        console.log('📡 ReservationAPI: POST /reservations 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 ReservationAPI: POST /reservations 请求失败:', error)
      })
    return request
  },

  // 获取用户预约记录
  getUserReservations: () => {
    console.log('📡 ReservationAPI: 准备发送 GET /reservations 请求')
    const request = apiClient.get('/reservations')
    request
      .then(response => {
        console.log('📡 ReservationAPI: GET /reservations 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 ReservationAPI: GET /reservations 请求失败:', error)
      })
    return request
  },

  // 取消预约
  cancelReservation: (id) => {
    console.log('📡 ReservationAPI: 准备发送 DELETE /reservations/' + id + ' 请求')
    const request = apiClient.delete(`/reservations/${id}`)
    request
      .then(response => {
        console.log('📡 ReservationAPI: DELETE /reservations/' + id + ' 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 ReservationAPI: DELETE /reservations/' + id + ' 请求失败:', error)
      })
    return request
  },

  // 检查预约状态
  checkReservation: (exhibitionId, date) => {
    console.log('📡 ReservationAPI: 准备发送 GET /reservations/check 请求, exhibitionId:', exhibitionId, 'date:', date)
    const request = apiClient.get('/reservations/check', {
      params: { exhibitionId, date }
    })
    request
      .then(response => {
        console.log('📡 ReservationAPI: GET /reservations/check 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 ReservationAPI: GET /reservations/check 请求失败:', error)
      })
    return request
  },

  // ================== 管理员端API ==================

  // 获取所有预约记录（管理员端）
  getAllReservations: (params) => apiClient.get('/reservations/admin', { params }),

  // 获取预约详情（管理员端）
  getReservationById: (id) => apiClient.get(`/reservations/admin/${id}`),

  // 更新预约状态（管理员端）
  updateReservationStatus: (id, status) => apiClient.put(`/reservations/admin/${id}/status`, null, { params: { status } }),

  // 删除预约记录（管理员端）
  deleteReservation: (id) => apiClient.delete(`/reservations/admin/${id}`),

  // 获取预约统计信息（管理员端）
  getReservationStats: () => apiClient.get('/reservations/admin/stats')
} 