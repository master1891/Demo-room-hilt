package com.nels.master.nav3example.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase


@Database(entities = [User::class], version = 1, exportSchema = true)
abstract class UserDatabase: RoomDatabase() {
    abstract fun getUserDao(): UserDao
}