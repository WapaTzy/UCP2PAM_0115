package com.example.ternakkuucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.ternakkuucp2.viewmodel.TernakViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(
    id: Int,
    viewModel: TernakViewModel,
    navigateBack: () -> Unit
) {

    LaunchedEffect(id) {

        if (viewModel.detailHewan?.id != id) {
            viewModel.getDetailHewan(id)
        }
    }

    Scaffold(

        topBar = {

            TopAppBar(
                title = { Text("Edit Hewan") },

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

        val hewan = viewModel.detailHewan

        if (hewan != null && hewan.id == id) {

            FormHewan(
                modifier = Modifier.padding(padding),
                dataAwal = hewan,
                isLoading = viewModel.isLoading,
                errorMessage = viewModel.errorMessage,

                onSimpan = { dataBaru ->

                    viewModel.editHewan(
                        id,
                        dataBaru,
                        navigateBack
                    )
                }
            )

        } else {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),

                contentAlignment = Alignment.Center
            ) {

                if (viewModel.isLoading) {

                    CircularProgressIndicator()

                } else {

                    Column(
                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {

                        Text(
                            viewModel.errorMessage.ifBlank {
                                "Data hewan tidak ditemukan"
                            }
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
        }
    }
}