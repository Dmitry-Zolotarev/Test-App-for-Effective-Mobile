package com.example.testtask.feature.courses.presentation

import coil.load
import com.example.testtask.domain.model.Course
import com.example.testtask.feature.courses.databinding.ItemCourseBinding
import com.hannesdorfmann.adapterdelegates4.dsl.adapterDelegateViewBinding
import java.text.SimpleDateFormat
import java.util.Locale

fun courseAdapterDelegate(
    onFavoriteClick: (Course) -> Unit,
    onCourseClick: (Course) -> Unit
) = adapterDelegateViewBinding<Course, Course, ItemCourseBinding>(
    { layoutInflater, parent -> ItemCourseBinding.inflate(layoutInflater, parent, false) }
) {
    val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    val outputFormat = SimpleDateFormat("d MMMM yyyy", Locale("ru"))

    bind {
        binding.tvCourseTitle.text = item.title
        binding.tvCourseDescription.text = item.text
        binding.tvPrice.text = "${item.price} ₽"
        binding.tvRating.text = "★ ${item.rate}"
        
        val date = try {
            inputFormat.parse(item.startDate)?.let { outputFormat.format(it) } ?: item.startDate
        } catch (e: Exception) {
            item.startDate
        }
        binding.tvDate.text = date
        
        binding.ivCourseImage.load(android.R.drawable.ic_menu_gallery)
        
        val favoriteIcon = if (item.hasLike) {
            com.example.testtask.core.R.drawable.ic_bookmark_filled
        } else {
            com.example.testtask.core.R.drawable.ic_bookmark
        }
        binding.btnFavorite.setImageResource(favoriteIcon)
        
        binding.btnFavorite.setOnClickListener {
            onFavoriteClick(item)
        }
        
        binding.root.setOnClickListener {
            onCourseClick(item)
        }
        
        binding.btnDetails.setOnClickListener {
            onCourseClick(item)
        }
    }
}
