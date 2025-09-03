package com.shivangi.flashfeed.data.repository

import com.shivangi.flashfeed.data.api.RetrofitInstance
import com.shivangi.flashfeed.data.model.NewsResponse
import retrofit2.Response

class NewsRepository {

    suspend fun getTopHeadlines(): Response<NewsResponse> {
        val response = RetrofitInstance.api.getTopHeadlines(
            country = "us",
            apiKey = RetrofitInstance.apiKey
        )
        android.util.Log.d("NewsRepository", "API response: ${response.code()} ${response.message()}")
        return response
    }

}
