package com.example.managerapp.utils

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.managerapp.data.repository.itemRepository
import com.example.managerapp.ui.add.AdditemViewModel
import com.example.managerapp.ui.main.MainViewModel

class ViewModelFactory {

    class MainViewModelFactory(private val repo: itemRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(repo) as T
        }
    }

    class AddItemViewModelFactory(private val repo: itemRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AdditemViewModel(repo) as T
        }
    }

}