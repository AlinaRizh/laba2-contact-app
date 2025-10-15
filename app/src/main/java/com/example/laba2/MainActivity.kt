package com.example.laba2

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {
    private lateinit var contactINFORMATION: TextView
    private lateinit var buttonEDIT: Button
    private lateinit var viewModel: ContactViewModel


    private val editContactLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            val updatedContact = Contact(
                firstName = data?.getStringExtra("firstName") ?: "",
                lastName = data?.getStringExtra("lastName") ?: "",
                middleName = data?.getStringExtra("middleName") ?: "",
                phone = data?.getStringExtra("phone") ?: ""
            )
            viewModel.updateContact(updatedContact)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel = ViewModelProvider(this)[ContactViewModel::class.java]

        findViews()
        setupObservers()
        setupClickListeners()
    }

    private fun findViews() {
        contactINFORMATION = findViewById(R.id.contactINFORMATION)
        buttonEDIT = findViewById(R.id.buttonEDIT)
    }

    private fun setupObservers() {
        viewModel.contactData.observe(this) { contact ->
            updateContactInfo(contact)
        }
    }

    private fun setupClickListeners() {
        buttonEDIT.setOnClickListener {
            val intent = Intent(this, EditActivity::class.java)
            val currentContact = viewModel.contactData.value
            intent.putExtra("firstName", currentContact?.firstName ?: "")
            intent.putExtra("lastName", currentContact?.lastName ?: "")
            intent.putExtra("middleName", currentContact?.middleName ?: "")
            intent.putExtra("phone", currentContact?.phone ?: "")
            editContactLauncher.launch(intent)
        }
    }

    private fun updateContactInfo(contact: Contact) {
        val info = """
            Фамилия: ${contact.firstName}
            Имя: ${contact.lastName}
            Отчество: ${contact.middleName}
            Телефон: ${contact.phone}
        """.trimIndent()
        contactINFORMATION.text = info
    }
}