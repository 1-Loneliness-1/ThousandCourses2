package com.thousandcourses2.core.ui.components.courses.adapter.delegates

import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.thousandcourses2.core.model.Course
import com.thousandcourses2.core.ui.R
import com.thousandcourses2.core.ui.databinding.CourseListItemBinding
import com.thousandcourses2.core.ui.utils.DimenConverter
import com.hannesdorfmann.adapterdelegates4.dsl.adapterDelegateViewBinding

fun courseDelegate(
    onItemClicked: (Course) -> Unit
) = adapterDelegateViewBinding<Course, Course, CourseListItemBinding>(
    { layoutInflater, parent ->
        CourseListItemBinding.inflate(layoutInflater, parent, false)
    }
) {
    binding.mbFavorite.setOnClickListener {
        onItemClicked(item)
    }

    bind {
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
            if (item.hasLike) R.drawable.bookmark_fill else R.drawable.bookmark
        )

        binding.tvCourseRating.text = item.rate.toString()
        binding.tvStartDate.text = item.startDate
        binding.tvCourseTitle.text = item.title
        binding.tvCourseDescription.text = item.text
        binding.tvPrice.text = String.format("%s ₽", item.price)
    }
}

private const val RADIUS_OF_COURSE_TITLE_IN_DP = 16f