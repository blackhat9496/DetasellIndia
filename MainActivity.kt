package in.datasellindia.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Forest = Color(0xFF176B50)
private val Pale = Color(0xFFEAF5EF)

data class DataOffer(
    val title: String,
    val network: String,
    val amount: String,
    val price: String,
    val method: String,
    val note: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { DataSellApp() }
    }
}

@Composable
fun DataSellApp() {
    var tab by remember { mutableStateOf(0) }
    var showCreate by remember { mutableStateOf(false) }
    var selectedModel by remember { mutableStateOf("Recharge marketplace") }

    val offers = remember {
        listOf(
            DataOffer("Jio data pack", "Jio", "1.5 GB/day pack", "₹99", "Authorized recharge", "Demo listing — availability must be verified"),
            DataOffer("Airtel data pack", "Airtel", "2 GB add-on", "₹58", "Authorized recharge", "Demo listing — not a live offer"),
            DataOffer("Temporary internet access", "Jio", "Up to 1 GB session", "₹20", "Hotspot session", "Requires operator permission and seller confirmation")
        )
    }

    MaterialTheme(
        colorScheme = lightColorScheme(primary = Forest, secondary = Color(0xFF4C806B), background = Color(0xFFF7FAF8))
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("DataSell India", fontWeight = FontWeight.Bold)
                            Text("Buy & sell internet services", fontSize = 11.sp, color = Color.Gray)
                        }
                    },
                    actions = {
                        IconButton(onClick = { tab = 3 }) { Icon(Icons.Default.AccountCircle, "Profile") }
                    }
                )
            },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(selected = tab == 0, onClick = { tab = 0 }, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") })
                    NavigationBarItem(selected = tab == 1, onClick = { tab = 1 }, icon = { Icon(Icons.Default.ShoppingCart, null) }, label = { Text("Buy") })
                    NavigationBarItem(selected = tab == 2, onClick = { tab = 2 }, icon = { Icon(Icons.Default.AddCircle, null) }, label = { Text("Sell") })
                    NavigationBarItem(selected = tab == 3, onClick = { tab = 3 }, icon = { Icon(Icons.Default.Wallet, null) }, label = { Text("Wallet") })
                }
            }
        ) { padding ->
            when (tab) {
                0 -> HomeScreen(offers, padding, onBuy = { tab = 1 }, onSell = { tab = 2 })
                1 -> BuyScreen(offers, padding)
                2 -> SellScreen(padding, selectedModel, onModelChange = { selectedModel = it }, onCreate = { showCreate = true })
                else -> WalletScreen(padding)
            }
            if (showCreate) {
                AlertDialog(
                    onDismissRequest = { showCreate = false },
                    title = { Text("Listing saved as draft") },
                    text = { Text("This starter app stores no real listing yet. Connect a secure backend and verify operator permissions before publishing offers.") },
                    confirmButton = { TextButton(onClick = { showCreate = false }) { Text("OK") } }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(offers: List<DataOffer>, padding: PaddingValues, onBuy: () -> Unit, onSell: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Forest), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Your internet marketplace", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                    Text("Discover operator-authorized data packs and permitted internet-access offers.", color = Color.White.copy(alpha = .9f))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(onClick = onBuy, colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Forest)) { Text("Browse offers") }
                        OutlinedButton(onClick = onSell, colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)) { Text("Create listing") }
                    }
                }
            }
        }
        item { Text("Marketplace preview", fontSize = 18.sp, fontWeight = FontWeight.Bold) }
        items(offers.take(2)) { OfferCard(it) }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Pale)) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.VerifiedUser, contentDescription = null, tint = Forest)
                    Spacer(Modifier.width(10.dp))
                    Text("Safety first: no direct SIM data transfer is assumed. Only publish services that the operator permits.", fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
fun BuyScreen(offers: List<DataOffer>, padding: PaddingValues) {
    LazyColumn(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Available offers", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("Sample listings for UI testing. They are not live, verified offers.", color = Color.Gray, fontSize = 12.sp)
        }
        items(offers) { OfferCard(it, showBuy = true) }
    }
}

@Composable
fun OfferCard(offer: DataOffer, showBuy: Boolean = false) {
    var expanded by remember { mutableStateOf(false) }
    Card(shape = RoundedCornerShape(18.dp), elevation = CardDefaults.cardElevation(2.dp)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(color = Pale, shape = RoundedCornerShape(10.dp)) {
                    Icon(Icons.Default.Wifi, null, tint = Forest, modifier = Modifier.padding(10.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(offer.title, fontWeight = FontWeight.Bold)
                    Text("${offer.network} • ${offer.method}", color = Color.Gray, fontSize = 12.sp)
                }
                Text(offer.price, fontWeight = FontWeight.Bold, color = Forest, fontSize = 19.sp)
            }
            Text(offer.amount)
            Text(offer.note, fontSize = 11.sp, color = Color.Gray)
            if (showBuy) {
                OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) { Text("View purchase requirements") }
                if (expanded) {
                    Text("Checkout is disabled in this prototype. A verified operator/service integration and payment backend are required.", fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun SellScreen(padding: PaddingValues, model: String, onModelChange: (String) -> Unit, onCreate: () -> Unit) {
    var title by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var network by remember { mutableStateOf("Jio") }
    Column(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Create an offer", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text("Choose a permitted service. Do not advertise a direct data-balance transfer unless your operator explicitly supports it.", color = Color.Gray, fontSize = 13.sp)
        Text("Service type", fontWeight = FontWeight.SemiBold)
        listOf("Recharge marketplace", "Hotspot access").forEach {
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = model == it, onClick = { onModelChange(it) })
                Text(it)
            }
        }
        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Offer title") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = quantity, onValueChange = { quantity = it }, label = { Text("Pack / access details") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Price in ₹") }, modifier = Modifier.fillMaxWidth())
        var expanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
            OutlinedTextField(value = network, onValueChange = {}, readOnly = true, label = { Text("Network") }, trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) }, modifier = Modifier.menuAnchor().fillMaxWidth())
            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                listOf("Jio", "Airtel", "Vi", "BSNL", "Other").forEach { item ->
                    DropdownMenuItem(text = { Text(item) }, onClick = { network = item; expanded = false })
                }
            }
        }
        Button(onClick = onCreate, modifier = Modifier.fillMaxWidth(), enabled = title.isNotBlank() && quantity.isNotBlank() && price.isNotBlank()) {
            Text("Save draft")
        }
        Text("Draft only: publishing, payments and delivery are not enabled in this prototype.", color = Color.Gray, fontSize = 11.sp)
    }
}

@Composable
fun WalletScreen(padding: PaddingValues) {
    Column(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("My wallet", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Card(colors = CardDefaults.cardColors(containerColor = Pale), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.fillMaxWidth().padding(20.dp)) {
                Text("Demo balance", color = Color.Gray)
                Text("₹0.00", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Forest)
                Text("Real payments are not connected.", fontSize = 12.sp)
            }
        }
        Text("Recent transactions", fontWeight = FontWeight.Bold)
        Text("No transactions yet.", color = Color.Gray)
    }
}
