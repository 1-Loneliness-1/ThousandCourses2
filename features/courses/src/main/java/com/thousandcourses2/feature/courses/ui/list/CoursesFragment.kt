package com.thousandcourses2.feature.courses.ui.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.thousandcourses2.core.model.state.main.MainScreenState
import com.thousandcourses2.core.model.Course
import com.thousandcourses2.core.ui.components.courses.adapter.CourseAdapter
import com.thousandcourses2.core.ui.components.courses.decoration.VerticalSpaceItemDecoration
import com.thousandcourses2.core.ui.utils.DimenConverter
import com.thousandcourses2.feature.courses.databinding.FragmentCoursesBinding
import org.koin.androidx.viewmodel.ext.android.viewModel

class CoursesFragment : Fragment() {

    private var _binding: FragmentCoursesBinding? = null
    private val binding get() = _binding!!
    private val viewModel: CoursesViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentCoursesBinding.inflate(inflater, container, false)
        return _binding?.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerViewCourses = binding.rvFoundedCourses

        val onFavoriteButtonClickListener: (Course) -> Unit = { currentCourse ->
            viewModel.onFavoriteClicked(currentCourse)
            viewModel.getCourses()
        }
        val courseAdapter = CourseAdapter(onItemClicked = onFavoriteButtonClickListener)
        recyclerViewCourses.layoutManager = LinearLayoutManager(requireContext())
        recyclerViewCourses.adapter = courseAdapter
        recyclerViewCourses.addItemDecoration(
            VerticalSpaceItemDecoration(
                DimenConverter.dpToPx(
                    16f,
                    requireContext()
                )
            )
        )

        viewModel.getMainScreenStateLiveData().observe(viewLifecycleOwner) { mainScreenState ->
            if (mainScreenState is MainScreenState.Content) {
                courseAdapter.setData(mainScreenState.foundedCourses)
            }
        }

        binding.tvFilter.setOnClickListener {
            viewModel.sortCoursesByPublishDate()
        }

        viewModel.getCourses()
    }

    override fun onResume() {
        super.onResume()
        viewModel.getCourses()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}