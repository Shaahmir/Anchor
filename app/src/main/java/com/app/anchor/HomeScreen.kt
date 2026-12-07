package com.app.anchor

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.app.anchor.data.Holdings
import kotlinx.coroutines.launch

@Composable
fun HomeScreen (navController: NavController, viewModel: AnchorViewModel){

    val context = LocalContext.current
    val holdings = viewModel.getHoldings.collectAsState(initial = emptyList())

    val categories = holdings.value.map { it.category }
    val frequency = categories.groupingBy { it }.eachCount()

    val ratios = frequency.values.map { it * 100f / categories.size }
    val colors = generateColors(categories.size)

    val totalInvested = holdings.value.sumOf { it.buyPrice * it.quantity }

    Scaffold(
        containerColor = Color.Black,
        contentColor = Color.White,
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
                onClick = { navController.navigate(Screen.AddEditScreen.route)},
                    containerColor = Color(0xFFD4F26A),
                shape = RoundedCornerShape(16.dp)
            ){
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = "Add",
                    tint = Color.Black
                )
            }
        }
    ){
        if (holdings.value.isEmpty()){
            NoHolding()
        } else {
            LazyColumn(
                modifier = Modifier.padding(it),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ){
                item {
                    Card (
                        modifier = Modifier.padding(15.dp).clip(RoundedCornerShape(20.dp)),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFD4F26A),
                            contentColor = Color.Black
                        )
                    ){
                        Column (modifier = Modifier.padding(25.dp, 20.dp)) {

                            Spacer(modifier = Modifier.height(5.dp))

                            Row (modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {

                                Text(
                                    text = "Total Invested",
                                    fontSize = 14.sp,
                                    color = Color(0xFF3F3F3F),
                                    fontWeight = FontWeight.Bold
                                )

                                Surface(
                                    shape = CircleShape,
                                    color = Color.Black,
                                    modifier = Modifier.widthIn(80.dp)
                                ){
                                    Text(
                                        text = "${holdings.value.size} Holdings",
                                        fontSize = 12.sp,
                                        color = Color(0xFFEAEAEA),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "%,.2f".format(totalInvested),
                                fontSize = 36.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            HoldingsBar(
                                ratios = ratios,
                                colors = colors,
                                categories = categories
                            )
                        }
                    }

                    Text(
                        text = "Holdings",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        modifier = Modifier.padding(15.dp, 10.dp)
                    )
                }

                items(
                    holdings.value,
                    key = { it.id }
                ){ item ->

                    val scope = rememberCoroutineScope()
                    var showDialog by remember { mutableStateOf(false) }
                    val dismissState = rememberSwipeToDismissBoxState()

                    LaunchedEffect(dismissState.currentValue) {
                        if(dismissState.currentValue != SwipeToDismissBoxValue.Settled){
                            showDialog = true
                        }
                    }

                    if(showDialog){
                        AlertDialog(
                            onDismissRequest = {
                                showDialog = false
                                scope.launch { dismissState.reset() }
                            },
                            title = {
                                Text("Delete Item?")
                            },
                            confirmButton = {
                                TextButton(
                                    onClick = {
                                        showDialog = false
                                        viewModel.deleteHolding(item)
                                    }
                                ) {
                                    Text("Delete", color = Color(0xFFF12B2B))
                                }
                            },
                            dismissButton = {
                                TextButton(
                                    onClick = {
                                        showDialog = false
                                        scope.launch { dismissState.reset() }
                                    }
                                ) {
                                    Text("Cancel", color = Color.White)
                                }
                            },
                            containerColor = Color.Black,
                            titleContentColor = Color.White
                        )
                    }

                    SwipeToDismissBox(
                        modifier = Modifier.padding(horizontal = 15.dp).clip(RoundedCornerShape(20.dp)),
                        state = dismissState,
                        backgroundContent = {
                            if (dismissState.dismissDirection != SwipeToDismissBoxValue.Settled){
                                Box(modifier = Modifier.fillMaxSize().background(Color(0xE8FF2619))){
                                    if (dismissState.dismissDirection == SwipeToDismissBoxValue.StartToEnd) {
                                        Icon(
                                            imageVector = Icons.Default.Delete,
                                            contentDescription = "Delete",
                                            tint = Color.White,
                                            modifier = Modifier.padding(20.dp).align(Alignment.CenterStart)
                                        )
                                    }
                                    if (dismissState.dismissDirection == SwipeToDismissBoxValue.EndToStart){
                                        Icon(
                                            imageVector = Icons.Default.Delete,
                                            contentDescription = "Delete",
                                            tint = Color.White,
                                            modifier = Modifier.padding(20.dp).align(Alignment.CenterEnd)
                                        )
                                    }
                                }
                            }
                        },
                        content = {
                            HoldingsItem(
                                item = item,
                                colors = colors,
                                categories = categories
                            ){
                                navController.navigate(Screen.AddEditScreen.route + "?id=${item.id}")
                            }
                        }
                    )
                }
            }

        }
    }
}

@Composable
fun HoldingsBar(ratios: List<Float>, colors: List<Color>, categories: List<String>) {
    Row (
        modifier = Modifier
            .fillMaxWidth()
            .height(10.dp),
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ){
        ratios.forEachIndexed { index, ratio ->
            Box(
                modifier = Modifier
                    .weight(ratio)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(colors[index])
            )
        }
    }
    Row {
        ratios.forEachIndexed { index, ratio ->
            Text(
                text = "${categories.distinct()[index]} ${"%.2f".format(ratio)}%",
                modifier = Modifier.weight(ratio),
                textAlign = TextAlign.Center,
                fontSize = 10.sp,
                color = Color.DarkGray,
                maxLines = 1
            )
        }
    }
}

@Composable
fun NoHolding() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Column (horizontalAlignment = Alignment.CenterHorizontally) {

            Image(
                painter = painterResource(R.drawable.no_holding),
                contentDescription = "No Holding",
                modifier = Modifier.size(130.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "No Holding Yet!",
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun HoldingsItem(
    item: Holdings,
    colors: List<Color>,
    categories: List<String>,
    onClick: () -> Unit
){
    val index = categories.distinct().indexOf(item.category)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RectangleShape,
        colors = CardDefaults.cardColors(containerColor = Color(0xFF090C09)
        )
    ){
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(125.dp)
                .height(IntrinsicSize.Min),
            verticalAlignment = Alignment.CenterVertically
        ){
            Box (
                modifier = Modifier
                    .padding(start = 12.dp)
                    .size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(colors[index]),
                contentAlignment = Alignment.Center
            ){
                Text(
                    text = item.ticker.take(1).uppercase(),
                    color = invertColor(colors[index]),
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Column (
                modifier = Modifier
                    .padding(20.dp, 10.dp)
                    .weight(0.95f),
                verticalArrangement = Arrangement.spacedBy(1.dp)
            ){
                Row (
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    Column {
                        Text(
                            text = item.ticker.uppercase(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 28.sp
                        )

                        Spacer(modifier =Modifier.height(6.dp))

                        Text(
                            text = "${item.quantity} Shares",
                            fontSize = 14.sp,
                            color = Color.LightGray
                        )

                        Text(
                            text = "${item.currency.uppercase()} ${"%,.2f".format(item.buyPrice)} per share",
                            fontSize = 14.sp,
                            color = Color.LightGray
                        )
                    }
                }
            }
        }

        HorizontalDivider(color = Color(0xFF262626))

        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp, 15.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                text = "${item.currency.uppercase()} ${"%,.2f".format(item.quantity * item.buyPrice)}",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

fun generateColors (count: Int): List<Color>{
    return List(count){ index ->
        val step = (index.toFloat() / (count - 1).coerceAtLeast(1))
        val shade = if (step <= 0.5f) step * 0.4f else 0.8f + (step * 0.5f) * 0.4f
        Color(shade, shade, shade)
    }
}

fun invertColor (color: Color): Color{
    return Color(
        1f - color.red,
        1f - color.green,
        1f - color.blue,
    )
}
