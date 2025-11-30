package com.example.managerapp.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.managerapp.data.local.item
import com.example.managerapp.data.repository.itemRepository
import kotlinx.coroutines.launch


class MainViewModel(private val repo: itemRepository) : ViewModel() {

        val items = repo.items

        fun delete(item: item) = viewModelScope.launch {
            repo.delete(item)
        }
    }
