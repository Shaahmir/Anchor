package com.app.anchor.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "holdings_table")
data class Holdings(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    @ColumnInfo(name = "ticker")
    val ticker: String,
    @ColumnInfo(name = "quantity")
    val quantity: Int,
    @ColumnInfo(name = "category")
    val category: String,
    @ColumnInfo(name = "buy_price")
    val buyPrice: String
)

object DummyData {
    val items = listOf (
        Holdings(
            id = "1",
            ticker = "NVDA",
            quantity = 20,
            category = "Stock",
            buyPrice = "$156"
        ),
        Holdings(
            id = "2",
            ticker = "AAPL",
            quantity = 15,
            category = "Stock",
            buyPrice = "$389"
        ),
        Holdings(
            id = "3",
            ticker = "VOO",
            quantity = 30,
            category = "ETF",
            buyPrice = "$534"
        ),
        Holdings(
            id = "4",
            ticker = "ANT",
            quantity = 120,
            category = "Stock",
            buyPrice = "$78"
        )
    )
}
