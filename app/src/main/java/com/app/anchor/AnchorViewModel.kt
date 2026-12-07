package com.app.anchor

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.anchor.data.AnchorRepository
import com.app.anchor.data.Holdings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class AnchorViewModel(
    private val anchorRepository : AnchorRepository = AppGraph.anchorRepository
) : ViewModel() {
    var tickerState by mutableStateOf("")
    var quantityState by mutableStateOf<Int?>(null)
    var categoryState by mutableStateOf("")
    var buyPriceState by mutableStateOf<Double?>(null)
    var currencyState by mutableStateOf("")

    fun onTickerUpdate(value: String){
        tickerState = value
    }

    fun onQuantityUpdate(value: Int?){
        quantityState = value
    }

    fun onCategoryUpdate(value: String){
        categoryState = value
    }

    fun onBuyPriceUpdate(value: Double?){
        buyPriceState = value
    }

    fun onCurrencyUpdate(value: String){
        currencyState = value
    }

    lateinit var getHoldings: Flow<List<Holdings>>

    init {
        viewModelScope.launch {
            getHoldings = anchorRepository.getHoldings()
        }
    }

    fun insertHolding(holding: Holdings){
        viewModelScope.launch {
            anchorRepository.insertHolding(holding = holding)
        }
    }

    fun getHolding(id: String) = anchorRepository.getHolding(id)

    fun updateHolding(holding: Holdings){
        viewModelScope.launch {
            anchorRepository.updateHolding(holding = holding)
        }
    }

    fun deleteHolding(holding: Holdings){
        viewModelScope.launch {
            anchorRepository.deleteHolding(holding = holding)
            getHoldings = anchorRepository.getHoldings()
        }
    }
}
