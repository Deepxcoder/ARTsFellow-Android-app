package com.artsfellow.app.domain.models

enum class UserRole {
    CUSTOMER,
    ARTIST,
    ADMIN;

    companion object {
        fun fromString(value: String?): UserRole {
            return when (value?.uppercase()) {
                "ADMIN" -> ADMIN
                "ARTIST" -> ARTIST
                "COLLECTOR", "CUSTOMER" -> CUSTOMER
                else -> CUSTOMER
            }
        }
    }
}
