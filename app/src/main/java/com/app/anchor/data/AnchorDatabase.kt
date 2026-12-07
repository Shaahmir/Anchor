package com.app.anchor.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Holdings::class],
    version = 1,
    exportSchema = false
)
abstract class AnchorDatabase : RoomDatabase() {
    abstract fun anchorDao(): AnchorDao
}
