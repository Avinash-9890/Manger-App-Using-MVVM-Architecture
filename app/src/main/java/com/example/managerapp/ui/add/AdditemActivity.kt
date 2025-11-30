package com.example.managerapp.ui.add

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.example.managerapp.R
import com.example.managerapp.data.local.itemDatabase
import com.example.managerapp.data.repository.itemRepository
import com.example.managerapp.utils.ViewModelFactory

class AdditemActivity : AppCompatActivity() {

    private lateinit var viewModel: AdditemViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.add_item)

        // DB + Repository + ViewModel
        val dao = itemDatabase.getDatabase(this).itemDao()
        val repo = itemRepository(dao)
        viewModel = ViewModelFactory.AddItemViewModelFactory(repo).create(AdditemViewModel::class.java)

        val etName = findViewById<EditText>(R.id.etName)
        val etQty = findViewById<EditText>(R.id.etQuantity)
        val spinner = findViewById<Spinner>(R.id.spCategory)

        // Category spinner
        val categories = listOf("Food", "Clothes", "Electronics", "Other")

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            categories
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        // SAVE button click
        findViewById<Button>(R.id.btnSave).setOnClickListener {
            val name = etName.text.toString().trim()
            val qty = etQty.text.toString().toIntOrNull()
            val category = spinner.selectedItem.toString()

            // Validation
            if (name.isEmpty()) {
                etName.error = "Required"
                return@setOnClickListener
            }
            if (qty == null || qty <= 0) {
                etQty.error = "Quantity > 0"
                return@setOnClickListener
            }

            // Save item
            viewModel.saveItem(name, qty, category)
            finish()
        }

        // Cancel button
        findViewById<Button>(R.id.btnCancel).setOnClickListener {
            finish()
        }
    }
}
