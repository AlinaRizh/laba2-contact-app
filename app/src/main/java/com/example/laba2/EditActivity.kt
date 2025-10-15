package com.example.laba2

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.lifecycle.ViewModelProvider

class EditActivity : AppCompatActivity() {


    private lateinit var editTextFirstName: EditText
    private lateinit var editTextLastName: EditText
    private lateinit var editTextMiddleName: EditText
    private lateinit var editTextPhone: EditText

    private lateinit var buttonSave: Button
    private lateinit var buttonCancel: Button


    //private lateinit var viewModel: ContactViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit)

       // viewModel = ViewModelProvider(this)[ContactViewModel::class.java]

        findViews()

        //loadCurrentData()
        loadIntentData()

        setupClickListeners()
    }

    private fun findViews() {

        editTextFirstName = findViewById(R.id.editTextFirstName)
        editTextLastName = findViewById(R.id.editTextLastName)
        editTextMiddleName = findViewById(R.id.editTextMiddleName)
        editTextPhone = findViewById(R.id.editTextPhone)
        buttonSave = findViewById(R.id.buttonSave)
        buttonCancel = findViewById(R.id.buttonCancel)
    }

//    private fun loadCurrentData() {
//
//        val currentContact = viewModel.contactData.value ?: return
//
//
//        editTextFirstName.setText(currentContact.firstName)
//        editTextLastName.setText(currentContact.lastName)
//        editTextMiddleName.setText(currentContact.middleName)
//        editTextPhone.setText(currentContact.phone)
//    }

    private fun loadIntentData() {
        // Получаем данные из Intent
        val firstName = intent.getStringExtra("firstName") ?: ""
        val lastName = intent.getStringExtra("lastName") ?: ""
        val middleName = intent.getStringExtra("middleName") ?: ""
        val phone = intent.getStringExtra("phone") ?: ""

        editTextFirstName.setText(firstName)
        editTextLastName.setText(lastName)
        editTextMiddleName.setText(middleName)
        editTextPhone.setText(phone)
    }

    private fun setupClickListeners() {

        buttonSave.setOnClickListener {
            saveContactData()
            finish()
        }

        buttonCancel.setOnClickListener {
            finish()
        }
    }

//    private fun saveContactData() {
//        val firstName = editTextFirstName.text.toString()
//        val lastName = editTextLastName.text.toString()
//        val middleName = editTextMiddleName.text.toString()
//        val phone = editTextPhone.text.toString()
//
//        val updatedContact = Contact(firstName, lastName, middleName, phone)
//
//        viewModel.updateContact(updatedContact)
//    }

    private fun saveContactData() {
        val firstName = editTextFirstName.text.toString()
        val lastName = editTextLastName.text.toString()
        val middleName = editTextMiddleName.text.toString()
        val phone = editTextPhone.text.toString()

        // Возвращаем данные через Intent
        val resultIntent = Intent()
        resultIntent.putExtra("firstName", firstName)
        resultIntent.putExtra("lastName", lastName)
        resultIntent.putExtra("middleName", middleName)
        resultIntent.putExtra("phone", phone)
        setResult(RESULT_OK, resultIntent)
        finish()
    }

}