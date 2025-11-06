package com.thousandcourses2.core.di

import com.thousandcourses2.core.model.mapper.CourseMapper
import org.koin.dsl.module

val mappersModule = module {

    factory { CourseMapper() }

}