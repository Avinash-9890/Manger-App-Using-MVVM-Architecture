package com.example.managerapp.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.managerapp.data.local.item
import com.example.managerapp.data.repository.itemRepository
import kotlinx.coroutines.launch


class AdditemViewModel(private val repo: itemRepository) : ViewModel() {

        fun saveItem(name: String, qty: Int, category: String) =
            viewModelScope.launch {
                val item = item(name = name, quantity = qty, category = category)
                repo.insert(item)
            }
    }

