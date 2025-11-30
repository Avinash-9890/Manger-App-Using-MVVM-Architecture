package com.example.managerapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase


@Database(entities = [item::class], version = 1)
    abstract class itemDatabase : RoomDatabase() {

        abstract fun itemDao(): itemDao

        companion object {
            @Volatile private var INSTANCE: itemDatabase? = null

            fun getDatabase(context: Context): itemDatabase {
                return INSTANCE ?: synchronized(this) {
                    Room.databaseBuilder(
                        context.applicationContext,
                        itemDatabase::class.java,
                        "item_db"
                    ).build().also { INSTANCE = it }
                }
            }
        }
    }

