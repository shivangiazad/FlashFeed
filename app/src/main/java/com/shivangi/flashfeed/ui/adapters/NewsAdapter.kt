package com.shivangi.flashfeed.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.shivangi.flashfeed.data.model.Article
import com.shivangi.flashfeed.databinding.ItemArticleBinding

class NewsAdapter(private val onClick: (Article) -> Unit) :
    RecyclerView.Adapter<NewsAdapter.ArticleVH>() {

    private val items = mutableListOf<Article>()

    fun setArticles(list: List<Article>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    inner class ArticleVH(val binding: ItemArticleBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArticleVH {
        val binding = ItemArticleBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ArticleVH(binding)
    }

    override fun onBindViewHolder(holder: ArticleVH, position: Int) {
        val article = items[position]
        with(holder.binding) {
            tvTitle.text = article.title
            tvDesc.text = article.description
            Glide.with(ivThumb).load(article.urlToImage).into(ivThumb)
            root.setOnClickListener { onClick(article) }
        }
    }

    override fun getItemCount(): Int = items.size
}
