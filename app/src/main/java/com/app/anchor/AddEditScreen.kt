package com.app.anchor

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun AddEditScreen(id: String, viewModel: AnchorViewModel, navController: NavController){
    val isEditing = id.isNotEmpty()

    Scaffold(
        topBar = {
            AppBar(
                title = if (!isEditing) "Add" else "Update",
                onBack = { navController.navigateUp() }
            )
        }
    ){
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
                .padding(horizontal = 10.dp)
        ){

            AddEditTextField(
                label = "Ticker",
                placeholder = "AAPL",
                value = viewModel.tickerState,
                onValueChange = { viewModel.onTickerUpdate(it) }
            )

            Spacer(modifier = Modifier.height(10.dp))

            AddEditTextField(
                label = "Quantity",
                placeholder = "20",
                value = viewModel.quantityState,
                onValueChange = { viewModel.onQuantityUpdate(it) },
                isInt = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            AddEditTextField(
                label = "Category",
                placeholder = "Stock",
                value = viewModel.categoryState,
                onValueChange = { viewModel.onCategoryUpdate(it) }
            )

            Spacer(modifier = Modifier.height(10.dp))

            AddEditTextField(
                label = "Buy Price",
                placeholder = "$345.21",
                value = viewModel.buyPriceState,
                onValueChange = { viewModel.onBuyPriceUpdate(it) }
            )
        }
    }
}

@Composable
fun AddEditTextField(
    label: String,
    placeholder: String,
    value: String,
    onValueChange: (String) -> Unit,
    isInt: Boolean = false
){
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        keyboardOptions = KeyboardOptions(
            keyboardType = if (isInt) KeyboardType.Number else KeyboardType.Text
        ),
        modifier = Modifier.fillMaxWidth()
    )
}
