package com.thousandcourses2.core.database.extensions

import com.thousandcourses2.core.database.entity.RoomFavoriteCourseEntity
import com.thousandcourses2.core.model.entity.FavoriteCourseEntity

fun FavoriteCourseEntity.toRoomEntity(): RoomFavoriteCourseEntity {
    return RoomFavoriteCourseEntity(
        id = this.id,
        title = this.title,
        text = this.text,
        price = this.price,
        rate = this.rate,
        startDate = this.startDate,
        hasLike = this.hasLike,
        publishDate = this.publishDate
    )
}

fun RoomFavoriteCourseEntity.toDomainEntity(): FavoriteCourseEntity {
    return FavoriteCourseEntity(
        id = this.id,
        title = this.title,
        text = this.text,
        price = this.price,
        rate = this.rate,
        startDate = this.startDate,
        hasLike = this.hasLike,
        publishDate = this.publishDate
    )
}