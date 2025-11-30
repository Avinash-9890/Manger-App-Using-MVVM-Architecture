package com.example.managerapp.data.local

import android.content.ClipData
import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update


@Dao
    interface itemDao {

        @Query("SELECT * FROM items ORDER BY id DESC")
        fun getAllItems(): LiveData<List<item>>

        @Insert(onConflict = OnConflictStrategy.REPLACE)
        suspend fun insertItem(item: item)

        @Update
        suspend fun updateItem(item: item)

        @Delete
        suspend fun deleteItem(item: item)
    }

