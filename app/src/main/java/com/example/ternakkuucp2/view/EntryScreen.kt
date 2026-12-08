package com.example.ternakkuucp2.view

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.ternakkuucp2.viewmodel.TernakViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntryScreen(
    viewModel: TernakViewModel,
    navigateBack: () -> Unit
) {

    Scaffold(

        topBar = {

            TopAppBar(
                title = { Text("Tambah Hewan") },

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

        FormHewan(
            modifier = Modifier.padding(padding),
            isLoading = viewModel.isLoading,
            errorMessage = viewModel.errorMessage,

            onSimpan = { hewan ->

                viewModel.tambahHewan(
                    hewan,
                    navigateBack
                )
            }
        )
    }
}