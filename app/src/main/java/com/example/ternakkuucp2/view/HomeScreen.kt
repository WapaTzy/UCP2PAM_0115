package com.example.ternakkuucp2.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ternakkuucp2.modeldata.Hewan
import com.example.ternakkuucp2.viewmodel.TernakViewModel
import java.text.NumberFormat
import java.util.Locale
import com.example.ternakkuucp2.utility.ikonHewan

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: TernakViewModel,
    navigateToEntry: () -> Unit,
    navigateToDetail: (Int) -> Unit,
    onLogout: () -> Unit
) {

    var showLogoutDialog by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {
        viewModel.getHewan()
    }

    Scaffold(

        topBar = {

            TopAppBar(
                title = { Text("TernakKU") },

                actions = {

                    IconButton(
                        enabled = !viewModel.isLoading,
                        onClick = {
                            showLogoutDialog = true
                        }
                    ) {
                        Icon(
                            Icons.Default.ExitToApp,
                            contentDescription = "Logout"
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor =
                        MaterialTheme.colorScheme.primary,

                    titleContentColor =
                        MaterialTheme.colorScheme.onPrimary,

                    actionIconContentColor =
                        MaterialTheme.colorScheme.onPrimary
                )
            )
        },

        floatingActionButton = {

            if (!viewModel.isLoading) {

                FloatingActionButton(
                    onClick = navigateToEntry
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Tambah Hewan"
                    )
                }
            }
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Halo, ${viewModel.username}!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text("Kelola katalog hewan ternak kamu")

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = viewModel.searchQuery,
                onValueChange = viewModel::updateSearch,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,

                placeholder = {
                    Text("Cari nama atau jenis hewan")
                },

                leadingIcon = {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = "Cari"
                    )
                }
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Katalog Hewan (${viewModel.hasilPencarian.size})",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Spacer(Modifier.height(12.dp))

            when {

                viewModel.isLoading -> {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                viewModel.errorMessage.isNotEmpty() -> {

                    Text(
                        viewModel.errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )

                    Button(
                        onClick = viewModel::getHewan
                    ) {
                        Text("Coba Lagi")
                    }
                }

                viewModel.hasilPencarian.isEmpty() -> {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Data hewan tidak ditemukan")
                    }
                }

                else -> {

                    LazyColumn(
                        verticalArrangement =
                            Arrangement.spacedBy(12.dp),

                        contentPadding =
                            PaddingValues(bottom = 88.dp)
                    ) {

                        items(
                            items = viewModel.hasilPencarian,
                            key = { it.id }
                        ) { hewan ->

                            ItemHewan(
                                hewan = hewan,
                                onClick = {
                                    navigateToDetail(hewan.id)
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showLogoutDialog) {

        AlertDialog(
            onDismissRequest = {
                showLogoutDialog = false
            },

            title = { Text("Keluar Akun") },

            text = {
                Text("Apakah kamu yakin ingin keluar?")
            },

            confirmButton = {

                TextButton(
                    onClick = {

                        showLogoutDialog = false
                        viewModel.logout()
                        onLogout()
                    }
                ) {
                    Text("Keluar")
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showLogoutDialog = false
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}

fun formatRupiah(harga: Int): String {

    return NumberFormat.getCurrencyInstance(
        Locale("id", "ID")
    ).format(harga)
}

@Composable
fun ItemHewan(
    hewan: Hewan,
    onClick: () -> Unit
) {

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = ikonHewan(hewan.jenis),
                fontSize = 40.sp
            )

            Spacer(Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    hewan.nama,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(hewan.jenis)

                Text(
                    formatRupiah(hewan.harga),
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Surface(
                color =
                    if (hewan.status == "tersedia")
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.errorContainer,

                shape = MaterialTheme.shapes.small
            ) {

                Text(
                    text = hewan.status.replaceFirstChar {
                        it.uppercase()
                    },
                    modifier = Modifier.padding(8.dp),
                    fontSize = 12.sp
                )
            }
        }
    }
}