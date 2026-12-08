package com.example.ternakkuucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ternakkuucp2.modeldata.Hewan
import com.example.ternakkuucp2.modeldata.HewanRequest
import java.time.LocalDate

@Composable
fun FormHewan(
    dataAwal: Hewan = Hewan(),
    isLoading: Boolean,
    errorMessage: String,
    onSimpan: (HewanRequest) -> Unit,
    modifier: Modifier = Modifier
) {

    var nama by rememberSaveable(dataAwal.id) {
        mutableStateOf(dataAwal.nama)
    }

    var jenis by rememberSaveable(dataAwal.id) {
        mutableStateOf(dataAwal.jenis)
    }

    var tanggalLahir by rememberSaveable(dataAwal.id) {
        mutableStateOf(dataAwal.tanggalLahir ?: "")
    }

    var harga by rememberSaveable(dataAwal.id) {
        mutableStateOf(
            if (dataAwal.harga == 0)
                ""
            else
                dataAwal.harga.toString()
        )
    }

    var status by rememberSaveable(dataAwal.id) {
        mutableStateOf(dataAwal.status)
    }

    var errorForm by remember {
        mutableStateOf("")
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),

        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama Hewan") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = jenis,
            onValueChange = { jenis = it },
            label = { Text("Jenis Hewan") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = tanggalLahir,
            onValueChange = { tanggalLahir = it },
            label = { Text("Tanggal Lahir") },
            placeholder = { Text("YYYY-MM-DD") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = harga,
            onValueChange = { harga = it },
            label = { Text("Harga (Rp)") },
            modifier = Modifier.fillMaxWidth(),

            singleLine = true,

            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        Text("Status Hewan")

        Row {

            RadioButton(
                selected = status == "tersedia",
                onClick = { status = "tersedia" }
            )

            Text(
                "Tersedia",
                modifier = Modifier.padding(top = 14.dp)
            )

            Spacer(Modifier.width(12.dp))

            RadioButton(
                selected = status == "terjual",
                onClick = { status = "terjual" }
            )

            Text(
                "Terjual",
                modifier = Modifier.padding(top = 14.dp)
            )
        }

        if (errorForm.isNotEmpty()) {

            Text(
                errorForm,
                color = MaterialTheme.colorScheme.error
            )
        }

        if (errorMessage.isNotEmpty()) {

            Text(
                errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),

            enabled = !isLoading,

            onClick = {

                val nilaiHarga = harga.toIntOrNull()

                val tanggalValid =
                    tanggalLahir.isBlank() ||
                            runCatching {
                                LocalDate.parse(tanggalLahir)
                            }.isSuccess

                if (
                    nama.isBlank() ||
                    jenis.isBlank() ||
                    nilaiHarga == null ||
                    nilaiHarga <= 0
                ) {

                    errorForm =
                        "Isi nama, jenis, dan harga dengan benar"

                } else if (!tanggalValid) {

                    errorForm =
                        "Gunakan format tanggal YYYY-MM-DD"

                } else {

                    errorForm = ""

                    onSimpan(
                        HewanRequest(
                            nama = nama.trim(),
                            jenis = jenis.trim(),

                            tanggalLahir =
                                tanggalLahir.ifBlank { null },

                            harga = nilaiHarga,
                            status = status
                        )
                    )
                }
            }
        ) {

            Text(
                if (isLoading)
                    "Menyimpan..."
                else
                    "Simpan Data"
            )
        }
    }
}