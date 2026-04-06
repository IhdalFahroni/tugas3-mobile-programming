package com.dall.tugas3

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val tvName = findViewById<TextView>(R.id.tvProfileName)
        val tvNim = findViewById<TextView>(R.id.tvProfileNim)
        val tvProdi = findViewById<TextView>(R.id.tvProfileProdi)
        val tvGender = findViewById<TextView>(R.id.tvProfileGender)
        val tvHobbies = findViewById<TextView>(R.id.tvProfileHobbies)

        @Suppress("DEPRECATION")
        val userProfile = intent.getParcelableExtra<UserProfile>("USER_DATA")

        if (userProfile != null) {
            tvName.text = userProfile.fullName
            tvNim.text = userProfile.nim
            tvProdi.text = "Program Studi:\n${userProfile.studyProgram}"
            tvGender.text = "Jenis Kelamin:\n${userProfile.gender}"

            val hobiText = if (userProfile.hobbies.isEmpty()) {
                "Tidak ada"
            } else {
                userProfile.hobbies.joinToString(", ")
            }

            tvHobbies.text = "Hobi:\n$hobiText"
        }
    }
}