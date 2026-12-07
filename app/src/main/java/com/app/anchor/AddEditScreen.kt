package com.app.anchor

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.outlined.AddCircle
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.app.anchor.data.Holdings
import kotlinx.coroutines.launch

@Composable
fun AddEditScreen(
    id: String,
    viewModel: AnchorViewModel,
    navController: NavController
){
    val isEditing = id.isNotEmpty()
    var shouldNavigate = true
    var categoryExpanded by remember { mutableStateOf(false) }
    val categories = listOf(
        "Stock",
        "Government Bond",
        "Corporate Bond",
        "Mutual Fund",
        "Index Fund",
        "Exchange Traded Fund (ETF)",
        "Hedge Fund",
        "Private Equity Fund",
        "Real Estate Investment Trust (REIT)",
        "Gold",
        "Silver",
        "Crude Oil",
        "Natural Gas",
        "Copper",
        "Agricultural Commodity",
        "Cryptocurrency",
        "Stablecoin",
        "Foreign Currency"
    )

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val message = remember { mutableStateOf("") }
    var totalValue = 0.0

    if(isEditing){
        val holding = viewModel.getHolding(id).collectAsState(
            initial = Holdings(
                "",
                "",
                0,
                "",
                0.0,
                ""
            )
        )
        viewModel.tickerState = holding.value.ticker
        viewModel.quantityState = holding.value.quantity
        viewModel.categoryState = holding.value.category
        viewModel.buyPriceState = holding.value.buyPrice
        viewModel.currencyState = holding.value.currency
    } else {
        viewModel.tickerState = ""
        viewModel.quantityState = null
        viewModel.categoryState = ""
        viewModel.buyPriceState = null
        viewModel.currencyState = ""
    }

    Scaffold(
        containerColor = Color.Black,
        contentColor = Color.White,
        modifier = Modifier.imePadding(),
        topBar = {
            AppBar(
                title = if (!isEditing) "Add Holding" else "Update Holding",
                onBack = { navController.navigateUp() }
            )
        },
        bottomBar = {
            Column(modifier = Modifier.fillMaxWidth().padding(16.dp)){

                if (viewModel.quantityState != null && viewModel.buyPriceState != null){
                    totalValue = viewModel.quantityState!! * viewModel.buyPriceState!!
                }

                HorizontalDivider(color = Color(0xFF262626))

                Row (
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp, 15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Total Value",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${viewModel.currencyState.uppercase()} ${"%,.2f".format(totalValue)}",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {
                        if (
                            viewModel.tickerState.trim().isNotEmpty() &&
                            viewModel.quantityState != null &&
                            viewModel.categoryState.trim().isNotEmpty() &&
                            viewModel.buyPriceState != null &&
                            viewModel.currencyState.trim().isNotEmpty()
                        ){
                            if (isEditing){
                                viewModel.updateHolding(
                                    Holdings(
                                        id = id,
                                        ticker = viewModel.tickerState.trim(),
                                        quantity = viewModel.quantityState.toString().trim().toIntOrNull() ?: 0,
                                        category = viewModel.categoryState.trim(),
                                        buyPrice = viewModel.buyPriceState.toString().trim().toDoubleOrNull() ?: 0.0,
                                        currency = viewModel.currencyState.trim()
                                    )
                                )
                                message.value = "Holding is updated successfully!"
                            } else {
                                viewModel.insertHolding(
                                    Holdings(
                                        ticker = viewModel.tickerState.trim(),
                                        quantity = viewModel.quantityState.toString().trim().toIntOrNull() ?: 0,
                                        category = viewModel.categoryState.trim(),
                                        buyPrice = viewModel.buyPriceState.toString().trim().toDoubleOrNull() ?: 0.0,
                                        currency = viewModel.currencyState.trim()
                                    )
                                )
                                message.value = "Holding is created successfully!"
                            }
                        } else {
                            message.value = "All fields are required to add a holding!"
                            shouldNavigate = false
                        }

                        scope.launch {
                            Toast.makeText(context, message.value, Toast.LENGTH_LONG).show()
                            if (shouldNavigate) navController.navigateUp()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFD4F26A),
                        contentColor = Color.Black
                    )
                ){
                    Text(
                        text = if (isEditing) "Update" else "Add to portfolio",
                        fontWeight = FontWeight.Bold
                    )
                }

                Row (modifier = Modifier.fillMaxWidth()){
                    Text (
                        text = "You can edit or remove this holding anytime.",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Light,
                        color = Color.LightGray,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    ){
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 10.dp)
        ){
            AssistChip (
                label = {
                    Column {
                        Text(
                            text = "Manage Your Investments",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Keep track of your holdings allocations and return.",
                            color = Color.LightGray,
                            fontWeight = FontWeight.Light
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth().height(100.dp).padding(top = 10.dp),
                onClick = {},
                leadingIcon = {
                    Icon (
                        imageVector = Icons.Filled.AccountCircle,
                        contentDescription = "Icon",
                        tint = Color(0xFFECECEC),
                        modifier = Modifier.padding(start = 15.dp, end = 5.dp).size(50.dp)
                    )
                },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = Color(0xFF0A0A0A)
                )
            )

            Text(
                text = "Stock Information",
                modifier = Modifier.padding(start = 3.dp, top = 20.dp, bottom = 5.dp),
                fontWeight = FontWeight.Bold
            )

            AddEditTextField(
                label = "Ticker",
                placeholder = "AAPL",
                value = viewModel.tickerState,
                onValueChange = { viewModel.onTickerUpdate(it) }
            )

            Spacer(modifier = Modifier.height(10.dp))

            ExposedDropdownMenuBox(
                expanded = categoryExpanded,
                onExpandedChange = { categoryExpanded = it },
                modifier = Modifier.fillMaxWidth()
            ){
                OutlinedTextField(
                    label = { Text("Asset Category") },
                    placeholder = { Text("Stock") },
                    value = viewModel.categoryState,
                    onValueChange = { viewModel.onCategoryUpdate(it) },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded)
                    },
                    modifier = Modifier.fillMaxWidth().menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Black,
                        unfocusedContainerColor = Color(0xFF0A0A0A),
                        focusedLabelColor = Color(0xFFD4F26A),
                        focusedIndicatorColor = Color(0xFFD4F26A),
                        focusedTrailingIconColor = Color(0xFFD4F26A),
                    ),
                    shape = RoundedCornerShape(15.dp)
                )
                ExposedDropdownMenu(
                    expanded = categoryExpanded,
                    onDismissRequest = { categoryExpanded = false },
                    modifier = Modifier.background(Color(0xFF000000))
                ){
                    categories.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(category) },
                            onClick = {
                                viewModel.categoryState = category
                                categoryExpanded = false
                            },
                            contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                            modifier = Modifier.background(Color(0xFF0A0A0A))
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Investment Details",
                modifier = Modifier.padding(start = 3.dp, top = 20.dp, bottom = 5.dp),
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row (modifier = Modifier.fillMaxWidth()) {
                AddEditTextField(
                    label = "Quantity",
                    placeholder = "20",
                    value = viewModel.quantityState?.toString() ?: "",
                    onValueChange = { viewModel.onQuantityUpdate(it.toIntOrNull() ?: 0) },
                    isInt = true,
                    width = 0.4f
                )

                Spacer(modifier = Modifier.width(5.dp))

                AddEditTextField(
                    label = "Buy Price",
                    placeholder = "345.21",
                    value = viewModel.buyPriceState?.toString() ?: "",
                    onValueChange = { if (it.isEmpty() || it.toDoubleOrNull() != null) viewModel.onBuyPriceUpdate(it.toDoubleOrNull() ?: 0.0) } ,
                    isInt = true
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            AddEditTextField(
                label = "Currency",
                placeholder = "$",
                value = viewModel.currencyState,
                onValueChange = { viewModel.onCurrencyUpdate(it) }
            )

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun AddEditTextField(
    label: String,
    placeholder: String,
    value: String,
    onValueChange: (String) -> Unit,
    isInt: Boolean = false,
    width: Float = 1f
){
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        keyboardOptions = KeyboardOptions(
            keyboardType = if (isInt) KeyboardType.Number else KeyboardType.Text
        ),
        modifier = Modifier.fillMaxWidth(width),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Black,
            unfocusedContainerColor = Color(0xFF0A0A0A),
            focusedLabelColor = Color(0xFFD4F26A),
            focusedIndicatorColor = Color(0xFFD4F26A),
            focusedTrailingIconColor = Color(0xFFD4F26A),
        ),
        shape = RoundedCornerShape(15.dp)
    )
}
