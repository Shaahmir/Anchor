package com.app.anchor

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.text.isDigitsOnly
import androidx.navigation.NavController
import com.app.anchor.data.Holdings
import kotlinx.coroutines.launch

@Composable
fun AddEditScreen(id: String, viewModel: AnchorViewModel, navController: NavController){

    val isEditing = id.isNotEmpty()
    var shouldNavigate = true
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val message = remember { mutableStateOf("") }

    if(isEditing){
        val holding = viewModel.getHolding(id).collectAsState(
            initial = Holdings(
                "",
                "",
                0,
                "",
                ""
            )
        )
        viewModel.tickerState = holding.value.ticker
        viewModel.quantityState = holding.value.quantity.toString()
        viewModel.categoryState = holding.value.category
        viewModel.buyPriceState = holding.value.buyPrice
    } else {
        viewModel.tickerState = ""
        viewModel.quantityState = ""
        viewModel.categoryState = ""
        viewModel.buyPriceState = ""
    }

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

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {

                    if (viewModel.tickerState.isNotEmpty() && viewModel.quantityState.isNotEmpty() && viewModel.categoryState.isNotEmpty() && viewModel.buyPriceState.isNotEmpty()){
                        if (viewModel.quantityState.isDigitsOnly()){
                            if (isEditing){
                                viewModel.updateHolding(
                                    Holdings(
                                        id = id,
                                        ticker = viewModel.tickerState.trim(),
                                        quantity = viewModel.quantityState.trim().toInt(),
                                        category = viewModel.categoryState.trim(),
                                        buyPrice = viewModel.buyPriceState.trim()
                                    )
                                )
                                message.value = "Holding is updated successfully!"
                            } else {
                                viewModel.insertHolding(
                                    Holdings(
                                        ticker = viewModel.tickerState.trim(),
                                        quantity = viewModel.quantityState.trim().toInt(),
                                        category = viewModel.categoryState.trim(),
                                        buyPrice = viewModel.buyPriceState.trim()
                                    )
                                )
                                message.value = "Holding is created successfully!"
                            }
                        } else {
                            message.value = "Quantity must be a number!"
                            shouldNavigate = false
                        }
                    } else {
                        message.value = "All fields are required to add a holding!"
                        shouldNavigate = false
                    }

                    scope.launch {
                        Toast.makeText(context, message.value, Toast.LENGTH_LONG).show()
                        if (shouldNavigate) navController.navigateUp()
                    }
                }
            ){
                Text(text = if (isEditing) "Update" else "Add")
            }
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
