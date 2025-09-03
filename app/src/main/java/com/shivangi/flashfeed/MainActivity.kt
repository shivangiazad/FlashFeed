package com.shivangi.flashfeed

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.shivangi.flashfeed.data.repository.NewsRepository
import com.shivangi.flashfeed.databinding.ActivityMainBinding
import com.shivangi.flashfeed.ui.adapters.NewsAdapter
import com.shivangi.flashfeed.viewmodel.NewsViewModel
import com.shivangi.flashfeed.viewmodel.NewsViewModelFactory

class MainActivity : AppCompatActivity() {   // Changed from ComponentActivity to AppCompatActivity
    private lateinit var binding: ActivityMainBinding
    private val viewModel: NewsViewModel by viewModels {
        NewsViewModelFactory(NewsRepository())
    }
    private lateinit var adapter: NewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Toolbar setup
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = getString(R.string.app_name)

        adapter = NewsAdapter { article ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("url", article.url)
            startActivity(intent)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        viewModel.articles.observe(this) {
            if (it.isEmpty()) {
                binding.tvEmpty.visibility = View.VISIBLE
                binding.recyclerView.visibility = View.GONE
            } else {
                binding.tvEmpty.visibility = View.GONE
                binding.recyclerView.visibility = View.VISIBLE
                adapter.setArticles(it)
            }
        }

        viewModel.fetchNews()
    }
}
