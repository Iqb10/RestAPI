package com.iqb.prak7_313

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.google.gson.Gson
import com.iqb.prak7_313.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val bookJson = intent.getStringExtra("book")
        val book = Gson().fromJson(bookJson, Book::class.java)

        showDetail(book)
    }

    private fun showDetail(book: Book) {
        Glide.with(this)
            .load(book.cover)
            .into(binding.imgCoverDetail)

        binding.txtTitleDetail.text = book.title
        binding.txtReleaseDetail.text = book.releaseDate
        binding.txtDesc.text = book.description
        binding.txtPages.text = "Pages: ${book.pages}"
    }
}