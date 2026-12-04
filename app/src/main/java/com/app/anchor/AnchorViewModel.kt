package com.app.anchor

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class AnchorViewModel : ViewModel() {
    var tickerState by mutableStateOf("")
    var quantityState by mutableStateOf("0")
    var categoryState by mutableStateOf("")
    var buyPriceState by mutableStateOf("")

    fun onTickerUpdate(value: String){
        tickerState = value
    }

    fun onQuantityUpdate(value: String){
        quantityState = value
    }

    fun onCategoryUpdate(value: String){
        categoryState = value
    }

    fun onBuyPriceUpdate(value: String){
        buyPriceState = value
    }
}
