package com.thousandcourses2.feature.favorites.ui.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.thousandcourses2.core.model.Course
import com.thousandcourses2.core.model.state.favorites.FavoritesScreenState
import com.thousandcourses2.core.ui.components.courses.adapter.CourseAdapter
import com.thousandcourses2.core.ui.components.courses.decoration.VerticalSpaceItemDecoration
import com.thousandcourses2.core.ui.utils.DimenConverter
import com.thousandcourses2.feature.favorites.databinding.FragmentFavoritesBinding
import org.koin.androidx.viewmodel.ext.android.viewModel

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!
    private val viewModel: FavoritesViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return _binding?.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerViewFavoriteCourses = binding.rvFavoriteCourses

        val onFavoriteButtonClicked: (Course) -> Unit = { clickedCourse ->
            viewModel.deleteCourseFromFavorite(clickedCourse)
            viewModel.getFavoriteCourses()
        }
        val courseAdapter = CourseAdapter(onItemClicked = onFavoriteButtonClicked)
        recyclerViewFavoriteCourses.layoutManager = LinearLayoutManager(requireContext())
        recyclerViewFavoriteCourses.adapter = courseAdapter
        recyclerViewFavoriteCourses.addItemDecoration(
            VerticalSpaceItemDecoration(
                DimenConverter.dpToPx(
                    16f,
                    requireContext()
                )
            )
        )

        viewModel.getFavoritesScreenStateLiveData()
            .observe(viewLifecycleOwner) { favoritesScreenState ->
                if (favoritesScreenState is FavoritesScreenState.Content) {
                    courseAdapter.setData(favoritesScreenState.favoriteCourses)
                }
            }

        viewModel.getFavoriteCourses()
    }

    override fun onResume() {
        super.onResume()
        viewModel.getFavoriteCourses()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}