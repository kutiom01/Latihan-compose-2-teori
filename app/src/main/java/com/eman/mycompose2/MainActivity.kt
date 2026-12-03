package com.eman.mycompose2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.eman.mycompose2.ui.theme.MyCompose2Theme

data class Menu(
    val id: Int,
    val name: String,
    val jumlah: Int,
    val deskripsi: String
)

fun dataContoh(): List<Menu> = listOf(
    Menu(1, "Soto Banjar", 20, "Soto khas Banjar dengan kuah rempah"),
    Menu(2, "Sate", 15, "Sate dengan bumbu kacang"),
    Menu(3, "Rendang", 10, "Daging sapi dengan bumbu rempah khas Padang"),
    Menu(4, "Rawon", 12, "Sup daging sapi dengan kuah kluwek"),
    Menu(5, "Nasi Goreng", 25, "Nasi goreng dengan telur dan sayuran"),
    Menu(6, "Gudeg", 18, "Makanan khas Yogyakarta dari nangka muda"),
    Menu(7, "Gado-Gado", 14, "Sayuran dengan saus kacang"),
    Menu(8, "Ayam Betutu", 9, "Ayam dengan bumbu khas Bali")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyCompose2Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    MenuApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MenuApp(modifier: Modifier = Modifier) {
    val data = remember { dataContoh() }

    var selectedMenuId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    val selectedMenu = data.find {
        it.id == selectedMenuId
    }

    if (selectedMenuId == null) {
        DemoLazyColumn(
            data = data,
            onMenuClick = { id ->
                selectedMenuId = id
            },
            modifier = modifier
        )
    } else {
        MenuDetailScreen(
            menu = selectedMenu,
            onBack = {
                selectedMenuId = null
            }
        )
    }
}

@Composable
fun DemoLazyColumn(
    data: List<Menu>,
    onMenuClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var keyword by rememberSaveable {
        mutableStateOf("")
    }

    val filteredMenu = data.filter {
        it.name.contains(keyword, ignoreCase = true) ||
                it.deskripsi.contains(keyword, ignoreCase = true)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Menu Makanan",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = keyword,
            onValueChange = { keyword = it },
            label = {
                Text("Cari nama atau deskripsi menu")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text("${filteredMenu.size} menu ditemukan")

        if (filteredMenu.isEmpty()) {
            Text("Menu tidak ditemukan")
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(
                    items = filteredMenu,
                    key = { it.id }
                ) { menu ->
                    Card(
                        onClick = {
                            onMenuClick(menu.id)
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = menu.name,
                                fontWeight = FontWeight.SemiBold
                            )

                            Text("Stok: ${menu.jumlah}")

                            Text("Deskripsi: ${menu.deskripsi}")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MenuDetailScreen(
    menu: Menu?,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(
            onClick = {
                onBack()
            }
        ) {
            Text("Kembali ke daftar menu")
        }

        if (menu == null) {
            Text("Menu tidak ditemukan")
        } else {
            Text(
                text = "Detail Menu",
                style = MaterialTheme.typography.headlineSmall
            )

            Text("ID: ${menu.id}")
            Text("Nama: ${menu.name}")
            Text("Stok: ${menu.jumlah}")
            Text("Deskripsi: ${menu.deskripsi}")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyCompose2Theme {
        MenuApp()
    }
}
