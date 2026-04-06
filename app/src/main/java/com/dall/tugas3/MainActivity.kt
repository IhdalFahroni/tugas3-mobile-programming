package com.dall.tugas3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnShowProfile = findViewById<Button>(R.id.btnShowProfile)

        btnShowProfile.setOnClickListener {
            val etName = findViewById<EditText>(R.id.etName)
            val etNim = findViewById<EditText>(R.id.etNim)
            val spinnerProdi = findViewById<Spinner>(R.id.spinnerProdi)
            val rgGender = findViewById<RadioGroup>(R.id.rgGender)
            val cbReading = findViewById<CheckBox>(R.id.cbReading)
            val cbCoding = findViewById<CheckBox>(R.id.cbCoding)
            val cbGaming = findViewById<CheckBox>(R.id.cbGaming)

            val name = etName.text.toString()
            val nim = etNim.text.toString()

            if (name.isEmpty()) {
                etName.error = "Nama Lengkap tidak boleh kosong!"
                return@setOnClickListener
            }
            if (nim.isEmpty()) {
                etNim.error = "NIM tidak boleh kosong!"
                return@setOnClickListener
            }

            val studyProgram = if (spinnerProdi.selectedItem != null) spinnerProdi.selectedItem.toString() else "Tidak ada"

            val selectedGenderId = rgGender.checkedRadioButtonId
            val rbGender = findViewById<RadioButton>(selectedGenderId)
            val gender = rbGender.text.toString()

            val hobbies = ArrayList<String>()
            if (cbReading.isChecked) hobbies.add("Membaca")
            if (cbCoding.isChecked) hobbies.add("Ngoding")
            if (cbGaming.isChecked) hobbies.add("Bermain Game")

            val userProfile = UserProfile(name, nim, studyProgram, gender, hobbies)

            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("USER_DATA", userProfile)
            startActivity(intent)
        }
    }
}