package com.app.anchor.data

data class Holdings(
    val id: String,
    val ticker: String,
    val quantity: Int,
    val category: String,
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
