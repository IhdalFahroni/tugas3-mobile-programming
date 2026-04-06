package com.dall.tugas3

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UserProfile(
    val fullName: String,
    val nim: String,
    val studyProgram: String,
    val gender: String,
    val hobbies: List<String>
) : Parcelable