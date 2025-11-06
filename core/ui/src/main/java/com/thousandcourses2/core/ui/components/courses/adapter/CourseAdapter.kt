package com.thousandcourses2.core.ui.components.courses.adapter

import com.hannesdorfmann.adapterdelegates4.AdapterDelegatesManager
import com.hannesdorfmann.adapterdelegates4.ListDelegationAdapter
import com.hannesdorfmann.adapterdelegates4.dsl.adapterDelegateViewBinding
import com.thousandcourses2.core.model.Course
import com.thousandcourses2.core.ui.databinding.CourseListItemBinding
import com.thousandcourses2.core.ui.utils.DimenConverter
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.thousandcourses2.core.ui.R

class CourseAdapter(
    private val onItemClicked: (Course) -> Unit
) : ListDelegationAdapter<List<Course>>() {

    init {
        delegatesManager = AdapterDelegatesManager<List<Course>>().apply {
            addDelegate(courseAdapterDelegate())
            addDelegate(emptyDelegate())
        }
    }

    fun setData(newCourses: List<Course>) {
        items = newCourses
        notifyDataSetChanged()
    }

    fun clearData() {
        items = emptyList()
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int {
        return items?.size ?: 0
    }

    private fun emptyDelegate() =
        adapterDelegateViewBinding<Course, Course, CourseListItemBinding>(
            { layoutInflater, parent ->
                CourseListItemBinding.inflate(layoutInflater, parent, false)
            }
        ) {
            bind { }
        }

    private fun courseAdapterDelegate() =
        adapterDelegateViewBinding<Course, Course, CourseListItemBinding>(
            { layoutInflater, parent -> CourseListItemBinding.inflate(layoutInflater, parent, false) }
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
                            DimenConverter.dpToPx(RADIUS_OF_COURSE_TITLE_IN_DP, binding.root.context)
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
                binding.tvPrice.text = "${item.price} ₽"
            }
        }

    companion object {
        private const val RADIUS_OF_COURSE_TITLE_IN_DP = 16f
    }
}