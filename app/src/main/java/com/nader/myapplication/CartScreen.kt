package com.nader.myapplication
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nader.myapplication.R


data class CartItem(
    val id: Int,
    val title: String,
    val quantity: String,
    val weight: String,
    val price: String,
    val imageRes: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(onBack: () -> Unit) {
    val items = remember {
        val images = listOf(
            R.drawable.img_salmon,
            R.drawable.img_broccoli,
            R.drawable.img_corn
        )
        val weights = listOf("5Kg", "5Kg", "14Kg")

        List(6) { index ->
            CartItem(
                id = index + 1,
                title = "Michelin Corn",
                quantity = "2x",
                weight = weights[index % weights.size],
                price = "29.5 SR",
                imageRes = images[index % images.size]
            )
        }
    }

    Scaffold(
        containerColor = Color(0xFFFAFAFA),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Cart", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    Text(
                        "${items.size} items",
                        color = Color.White,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(end = 16.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BrandGreen)
            )
        },
        bottomBar = {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .background(BrandGreen)
                    .clickable { /* checkout action */ },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Check Out  (25 SR)",
                    color = Color.White,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    ) { innerPadding ->

        Card(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            shape = RoundedCornerShape(6.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            LazyColumn(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)) {
                itemsIndexed(items, key = { _, it -> it.id }) { index, item ->
                    CartListItem(item)
                    if (index < items.lastIndex) {
                        HorizontalDivider(color = Color(0xFFEDEEF0), thickness = 1.dp)
                    }
                }
            }
        }
    }
}

@Composable
fun CartListItem(item: CartItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = item.imageRes),
            contentDescription = item.title,
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(width = 86.dp, height = 84.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(item.title, fontSize = 15.sp, color = Color(0xFF262628))
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = BrandGreen)) { append(item.quantity) }
                    append(" items   |   ${item.weight}")
                },
                fontSize = 12.sp,
                color = Color(0xFF9B9B9B)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(item.price, fontSize = 15.sp, color = BrandGreen)
        }
    }
}
