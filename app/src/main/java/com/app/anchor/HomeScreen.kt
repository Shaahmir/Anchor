package com.app.anchor

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import com.app.anchor.data.DummyData
import com.app.anchor.data.Holdings

@Composable
fun HomeScreen (navController: NavController, viewModel: AnchorViewModel){

    val context = LocalContext.current
    val holdings = viewModel.getHoldings.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            AppBar(
                title = "Anchor",
                onBack = {
                    Toast.makeText(
                        context,
                        "Back button clicked!",
                        Toast.LENGTH_LONG
                    ).show()
                },
                isHome = true
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Screen.AddEditScreen.route)
                }
            ){
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = "Add"
                )
            }
        }
    ){
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ){
            items(
                holdings.value,
                key = { it.id }
            ){ item ->

                val dismissState = rememberSwipeToDismissBoxState()

                LaunchedEffect (dismissState.currentValue){
                    if (dismissState.currentValue == SwipeToDismissBoxValue.EndToStart || dismissState.currentValue == SwipeToDismissBoxValue.StartToEnd){
                        viewModel.deleteHolding(item)
                    }
                }

                SwipeToDismissBox(
                    state = dismissState,
                    backgroundContent = {
                        Box(modifier = Modifier.fillMaxSize().background(Color.Red)){
                            Row (
                                modifier = Modifier.fillMaxSize(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ){
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Delete",
                                    tint = Color.White
                                )
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Delete",
                                    tint = Color.White
                                )
                            }
                        }
                    },
                    content = {
                        HoldingsItem(item = item){
                            navController.navigate(Screen.AddEditScreen.route + "?id=${item.id}")
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun HoldingsItem(item: Holdings, onClick: () -> Unit){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable{ onClick() }
    ){
        Column {
            Text(text = item.ticker, fontWeight = FontWeight.Bold)
            Text(text = item.quantity.toString())
            Text(text = item.category)
            Text(text = item.buyPrice)
        }
    }
}
