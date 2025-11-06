package com.thousandcourses2.core.ui.components.courses.adapter

import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.thousandcourses2.core.model.Course
import com.thousandcourses2.core.ui.R
import com.thousandcourses2.core.ui.databinding.CourseListItemBinding
import com.thousandcourses2.core.ui.utils.DimenConverter

class CourseViewHolder(
    private val binding: CourseListItemBinding,
    onItemClicked: (Int) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    init {
        binding.mbFavorite.setOnClickListener {
            onItemClicked(adapterPosition)
        }
    }

    fun bind(model: Course) {
        Glide.with(binding.root)
            .load(R.drawable.course_title_placeholder)
            .centerCrop()
            .transform(
                RoundedCorners(
                    DimenConverter.dpToPx(
                        RADIUS_OF_COURSE_TITLE_IN_DP,
                        binding.root.context
                    )
                )
            )
            .into(binding.ivCourseCover)

        binding.mbFavorite.setIconResource(
            if (model.hasLike) {
                R.drawable.bookmark_fill
            } else {
                R.drawable.bookmark
            }
        )

        binding.tvCourseRating.text = model.rate.toString()
        binding.tvStartDate.text = model.startDate
        binding.tvCourseTitle.text = model.title
        binding.tvCourseDescription.text = model.text
        binding.tvPrice.text = String.format("%s ₽", model.price)
    }

    companion object {
        private const val RADIUS_OF_COURSE_TITLE_IN_DP = 16f
    }

}