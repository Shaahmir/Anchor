package com.app.anchor

import android.content.Context
import androidx.room.Room
import com.app.anchor.data.AnchorDatabase
import com.app.anchor.data.AnchorRepository

object AppGraph {
    lateinit var database: AnchorDatabase

    val anchorRepository by lazy {
        AnchorRepository(anchorDao = database.anchorDao())
    }

    fun provide (context: Context){
        database = Room.databaseBuilder(
            context,
            AnchorDatabase::class.java,
            "anchor.db"
        ).build()
    }
}
