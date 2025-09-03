package com.shivangi.flashfeed.viewmodel

import android.util.Log   // this fixes the error
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shivangi.flashfeed.data.model.Article
import com.shivangi.flashfeed.data.repository.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel(private val repository: NewsRepository) : ViewModel() {

    private val _articles = MutableLiveData<List<Article>>()
    val articles: LiveData<List<Article>> get() = _articles

    fun fetchNews() {
        viewModelScope.launch {
            val response = repository.getTopHeadlines()
            if (response.isSuccessful) {
                _articles.postValue(response.body()?.articles ?: emptyList())
            } else {
                // Now Log works
                Log.e("NewsViewModel", "Error: ${response.code()} ${response.message()}")
                _articles.postValue(emptyList())
            }
        }
    }
}
