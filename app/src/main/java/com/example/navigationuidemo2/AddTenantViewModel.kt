package com.example.navigationuidemo2

import android.os.Bundle
import androidx.activity.viewModels
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.navigationuidemo2.databinding.AddtenantActivityBinding

class AddTenantActivity : AppCompatActivity() {

    private lateinit var binding: AddtenantActivityBinding
    private val viewModel: AddTenantViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Use DataBinding to inflate the layout
        binding = DataBindingUtil.setContentView(this, R.layout.addtenant_activity)
        binding.viewModel = viewModel
        binding.lifecycleOwner = this
    }
}

class AddTenantViewModel : ViewModel() {

    // LiveData for input fields
    val fullName = MutableLiveData<String>()
    val unitNumber = MutableLiveData<String>()
    val monthlyRent = MutableLiveData<String>()

    // LiveData for showing status messages
    private val _statusMessage = MutableLiveData<String>()
    val statusMessage: LiveData<String> get() = _statusMessage


    fun saveTenant() {
        val name = fullName.value
        val unit = unitNumber.value
        val rent = monthlyRent.value

        if (name.isNullOrBlank() || unit.isNullOrBlank() || rent.isNullOrBlank()) {
            _statusMessage.value = "Please fill in all fields."
        } else {
            _statusMessage.value = "Tenant added: $name (Unit $unit, Rent $rent)"
            // Here you can insert into your database or repository
            clearFields()
        }
    }

    private fun clearFields() {
        fullName.value = ""
        unitNumber.value = ""
        monthlyRent.value = ""
    }
}
