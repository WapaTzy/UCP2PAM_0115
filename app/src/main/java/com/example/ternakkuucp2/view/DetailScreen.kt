package com.example.ternakkuucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ternakkuucp2.viewmodel.TernakViewModel
import com.example.ternakkuucp2.utility.ikonHewan

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    id: Int,
    viewModel: TernakViewModel,
    navigateBack: () -> Unit,
    navigateToEdit: (Int) -> Unit
) {

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(id) {
        viewModel.getDetailHewan(id)
    }

    Scaffold(

        topBar = {

            TopAppBar(
                title = { Text("Detail Hewan") },

                navigationIcon = {

                    IconButton(
                        enabled = !viewModel.isLoading,
                        onClick = navigateBack
                    ) {

                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                }
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            val hewan = viewModel.detailHewan

            if (viewModel.isLoading) {

                CircularProgressIndicator()

            } else if (hewan != null && hewan.id == id) {

                Text(
                    text = ikonHewan(hewan.jenis),
                    fontSize = 90.sp
                )

                Text(
                    hewan.nama,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(24.dp))

                ElevatedCard(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement =
                            Arrangement.spacedBy(16.dp)
                    ) {

                        DetailItem("ID Hewan", hewan.id.toString())

                        DetailItem("Jenis", hewan.jenis)

                        DetailItem(
                            "Tanggal Lahir",
                            hewan.tanggalLahir ?: "-"
                        )

                        DetailItem(
                            "Harga",
                            formatRupiah(hewan.harga)
                        )

                        DetailItem("Status", hewan.status)
                    }
                }

                Spacer(Modifier.height(24.dp))

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        navigateToEdit(id)
                    }
                ) {

                    Icon(
                        Icons.Default.Edit,
                        contentDescription = null
                    )

                    Spacer(Modifier.width(8.dp))

                    Text("Edit Hewan")
                }

                OutlinedButton(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        showDeleteDialog = true
                    }
                ) {

                    Icon(
                        Icons.Default.Delete,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error
                    )

                    Spacer(Modifier.width(8.dp))

                    Text(
                        "Hapus Hewan",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            if (viewModel.errorMessage.isNotEmpty()) {

                Text(
                    viewModel.errorMessage,
                    color = MaterialTheme.colorScheme.error
                )

                TextButton(
                    onClick = {
                        viewModel.getDetailHewan(id)
                    }
                ) {
                    Text("Coba Lagi")
                }
            }
        }
    }

    if (showDeleteDialog) {

        AlertDialog(

            onDismissRequest = {
                showDeleteDialog = false
            },

            title = { Text("Hapus Hewan") },

            text = {
                Text("Apakah kamu yakin ingin menghapus data ini?")
            },

            confirmButton = {

                TextButton(
                    onClick = {

                        showDeleteDialog = false

                        viewModel.hapusHewan(
                            id,
                            navigateBack
                        )
                    }
                ) {

                    Text(
                        "Hapus",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showDeleteDialog = false
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
fun DetailItem(
    label: String,
    value: String
) {

    Column {

        Text(
            label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )
    }
}