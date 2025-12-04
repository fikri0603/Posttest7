package com.fikri.posttest7

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.fikri.posttest7.databinding.ActivityBookDetailBinding

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Book Detail"

        val book = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("BOOK_DATA", Book::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Book>("BOOK_DATA")
        }

        book?.let {
            displayBookDetails(it)
        } ?: run {
            binding.txtDetailTitle.text = "Error: No book data found"
            finish()
        }
    }

    private fun displayBookDetails(book: Book) {
        binding.txtDetailTitle.text = book.title ?: "No Title"
        binding.txtDetailSubtitle.text = book.originalTitle ?: book.title ?: ""
        binding.txtDetailRelease.text = book.releaseDate ?: "Unknown"
        binding.txtDetailDescription.text = book.description ?: "No description available"
        binding.txtDetailPages.text = if (book.pages != null) {
            "Pages: ${book.pages}"
        } else {
            "Pages: Unknown"
        }

        Glide.with(this)
            .load(book.cover)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_background)
            .centerCrop()
            .into(binding.imgDetailCover)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}