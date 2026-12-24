import { apiClient } from './collection'

export const favoriteApi = {
  // 切换文物收藏状态
  toggleCollectionFavorite: (id) => {
    console.log('📡 FavoriteAPI: 准备发送 POST /favorites/collections/' + id + ' 请求')
    const request = apiClient.post(`/favorites/collections/${id}`)
    request
      .then(response => {
        console.log('📡 FavoriteAPI: POST /favorites/collections/' + id + ' 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 FavoriteAPI: POST /favorites/collections/' + id + ' 请求失败:', error)
      })
    return request
  },

  // 切换展览收藏状态
  toggleExhibitionFavorite: (id) => {
    console.log('📡 FavoriteAPI: 准备发送 POST /favorites/exhibitions/' + id + ' 请求')
    const request = apiClient.post(`/favorites/exhibitions/${id}`)
    request
      .then(response => {
        console.log('📡 FavoriteAPI: POST /favorites/exhibitions/' + id + ' 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 FavoriteAPI: POST /favorites/exhibitions/' + id + ' 请求失败:', error)
      })
    return request
  },

  // 获取用户收藏的文物列表
  getCollectionFavorites: () => {
    console.log('📡 FavoriteAPI: 准备发送 GET /favorites/collections 请求')
    const request = apiClient.get('/favorites/collections')
    request
      .then(response => {
        console.log('📡 FavoriteAPI: GET /favorites/collections 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 FavoriteAPI: GET /favorites/collections 请求失败:', error)
      })
    return request
  },

  // 获取用户收藏的展览列表
  getExhibitionFavorites: () => {
    console.log('📡 FavoriteAPI: 准备发送 GET /favorites/exhibitions 请求')
    const request = apiClient.get('/favorites/exhibitions')
    request
      .then(response => {
        console.log('📡 FavoriteAPI: GET /favorites/exhibitions 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 FavoriteAPI: GET /favorites/exhibitions 请求失败:', error)
      })
    return request
  },

  // 检查文物收藏状态
  checkCollectionFavorite: (id) => {
    console.log('📡 FavoriteAPI: 准备发送 GET /favorites/collections/' + id + '/check 请求')
    const request = apiClient.get(`/favorites/collections/${id}/check`)
    request
      .then(response => {
        console.log('📡 FavoriteAPI: GET /favorites/collections/' + id + '/check 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 FavoriteAPI: GET /favorites/collections/' + id + '/check 请求失败:', error)
      })
    return request
  },

  // 检查展览收藏状态
  checkExhibitionFavorite: (id) => {
    console.log('📡 FavoriteAPI: 准备发送 GET /favorites/exhibitions/' + id + '/check 请求')
    const request = apiClient.get(`/favorites/exhibitions/${id}/check`)
    request
      .then(response => {
        console.log('📡 FavoriteAPI: GET /favorites/exhibitions/' + id + '/check 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 FavoriteAPI: GET /favorites/exhibitions/' + id + '/check 请求失败:', error)
      })
    return request
  }
} 