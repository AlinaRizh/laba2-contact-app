package com.example.laba2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ContactViewModel : ViewModel() {

    private val _contactData = MutableLiveData<Contact>()

    val contactData: LiveData<Contact> = _contactData


    init {
        _contactData.value = Contact(
            firstName = "Иванов",
            lastName = "Иван",
            middleName = "Иванович",
            phone = "+7 (999) 123-45-67"

        )
    }

    fun updateContact(contact: Contact) {
        _contactData.value = contact
    }
}