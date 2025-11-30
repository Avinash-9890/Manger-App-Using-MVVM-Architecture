package com.example.managerapp.data.repository

import com.example.managerapp.data.local.item
import com.example.managerapp.data.local.itemDao


class itemRepository(private val dao: itemDao) {

        val items = dao.getAllItems()

        suspend fun insert(item: item) = dao.insertItem(item)

        suspend fun update(item: item) = dao.updateItem(item)

        suspend fun delete(item: item) = dao.deleteItem(item)
    }

