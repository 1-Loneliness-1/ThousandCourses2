package com.thousandcourses2.core.model.api.response

import com.thousandcourses2.core.model.api.Response
import com.thousandcourses2.core.model.dto.CourseDto

data class CoursesResponse(
    val courses: List<CourseDto>
) : Response()