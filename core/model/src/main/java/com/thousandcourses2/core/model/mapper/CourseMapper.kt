package com.thousandcourses2.core.model.mapper

import com.thousandcourses2.core.model.Course
import com.thousandcourses2.core.model.entity.FavoriteCourseEntity

class CourseMapper {

    fun toEntity(course: Course): FavoriteCourseEntity {
        return FavoriteCourseEntity(
            id = course.id,
            title = course.title,
            text = course.text,
            price = course.price,
            rate = course.rate,
            startDate = course.startDate,
            hasLike = course.hasLike,
            publishDate = course.publishDate
        )
    }

    fun toDomain(courseEntity: FavoriteCourseEntity): Course {
        return Course(
            id = courseEntity.id,
            title = courseEntity.title,
            text = courseEntity.text,
            price = courseEntity.price,
            rate = courseEntity.rate,
            startDate = courseEntity.startDate,
            hasLike = courseEntity.hasLike,
            publishDate = courseEntity.publishDate
        )
    }
}