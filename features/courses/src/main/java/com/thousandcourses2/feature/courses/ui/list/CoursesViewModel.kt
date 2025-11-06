package com.thousandcourses2.feature.courses.ui.list

import android.net.http.HttpException
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thousandcourses2.core.model.Course
import com.thousandcourses2.core.model.dto.CourseDto
import com.thousandcourses2.core.model.state.main.MainScreenState
import com.thousandcourses2.core.utils.DateConverter
import com.thousandcourses2.feature.courses.domain.interactor.CoursesInteractor
import java.io.IOException
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.launch

class CoursesViewModel(
    private val mainInteractor: CoursesInteractor
) : ViewModel() {

    private var coursesByServer = emptyList<Course>()
    private val mainScreenStateLiveData = MutableLiveData<MainScreenState>()
    fun getMainScreenStateLiveData(): LiveData<MainScreenState> = mainScreenStateLiveData

    fun getCourses() {
        viewModelScope.launch {
            try {
                val response = mainInteractor.getCourses()
                response.collect { resp ->
                    coursesByServer = getListOfOriginalObjectsByDto(resp.courses)
                    mainScreenStateLiveData.postValue(MainScreenState.Content(coursesByServer))
                }
            } catch (_: IOException) {
                mainScreenStateLiveData.postValue(MainScreenState.Content(emptyList()))
            } catch (_: HttpException) {
                mainScreenStateLiveData.postValue(MainScreenState.Content(emptyList()))
            }
        }
    }

    fun onFavoriteClicked(course: Course) {
        viewModelScope.launch {
            if (course.hasLike) {
                mainInteractor.deleteCourseFromFavorites(course)
            } else {
                mainInteractor.insertCourseToFavorites(course.copy(hasLike = true))
            }
        }
    }

    fun sortCoursesByPublishDate() {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
        val sortedCourses =
            coursesByServer.sortedByDescending { LocalDate.parse(it.publishDate, formatter) }
        mainScreenStateLiveData.postValue(MainScreenState.Content(sortedCourses))
    }

    private fun getListOfOriginalObjectsByDto(listOfDto: List<CourseDto>): List<Course> {
        return if (listOfDto.isEmpty()) {
            emptyList()
        } else {
            listOfDto.map { courseDto ->
                Course(
                    courseDto.id,
                    courseDto.title,
                    courseDto.text,
                    courseDto.price,
                    courseDto.rate,
                    DateConverter().getDateInDisplayFormat(courseDto.startDate),
                    courseDto.hasLike,
                    courseDto.publishDate
                )
            }
        }
    }

}