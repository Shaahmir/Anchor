package com.app.anchor.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
abstract class AnchorDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    abstract suspend fun insertHolding(holding: Holdings)

    @Query("SELECT * FROM 'holdings_table'")
    abstract fun getHoldings(): Flow<List<Holdings>>

    @Query("SELECT * FROM 'holdings_table' WHERE id = :id")
    abstract fun getHolding(id: String): Flow<Holdings>

    @Update
    abstract suspend fun updateHolding(holding: Holdings)

    @Delete
    abstract suspend fun deleteHolding(holding: Holdings)
}
