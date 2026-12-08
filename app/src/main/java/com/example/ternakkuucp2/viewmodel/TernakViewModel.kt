package com.example.ternakkuucp2.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakkuucp2.modeldata.*
import com.example.ternakkuucp2.repositori.RepositoryTernak
import com.example.ternakkuucp2.utility.TokenManager
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import retrofit2.HttpException
import org.json.JSONObject

class TernakViewModel(
    private val repository: RepositoryTernak,
    private val tokenManager: TokenManager
) : ViewModel() {

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf("")
        private set

    var isLoggedIn by mutableStateOf(
        tokenManager.isLoggedIn()
    )
        private set

    var username by mutableStateOf(
        tokenManager.getUsername()
    )
        private set

    var daftarHewan by mutableStateOf(
        emptyList<Hewan>()
    )
        private set

    var detailHewan by mutableStateOf<Hewan?>(null)
        private set

    var searchQuery by mutableStateOf("")
        private set

    val hasilPencarian: List<Hewan>
        get() = daftarHewan.filter {
            it.nama.contains(
                searchQuery,
                ignoreCase = true
            ) ||
                    it.jenis.contains(
                        searchQuery,
                        ignoreCase = true
                    )
        }

    fun updateSearch(query: String) {
        searchQuery = query
    }

    fun clearError() {
        errorMessage = ""
    }

    private fun jalankan(
        protectedRequest: Boolean = false,
        action: suspend () -> Unit
    ) {
        if (isLoading) return

        isLoading = true
        errorMessage = ""

        viewModelScope.launch {

            try {
                action()

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {

                if (
                    protectedRequest &&
                    e is HttpException &&
                    e.code() in listOf(401, 403)
                ) {
                    logout()
                    errorMessage =
                        "Sesi berakhir. Silakan login kembali."
                } else {
                    errorMessage = ambilPesanError(e)
                }

            } finally {
                isLoading = false
            }
        }
    }

    private fun ambilPesanError(e: Exception): String {

        if (e is HttpException) {

            val responseBody =
                e.response()?.errorBody()?.string()

            if (!responseBody.isNullOrBlank()) {

                try {

                    val json = JSONObject(responseBody)

                    val message = json.optString("message")

                    if (message.isNotBlank()) {
                        return message
                    }

                    val errors = json.optJSONArray("errors")

                    if (errors != null && errors.length() > 0) {

                        return errors.getJSONObject(0)
                            .optString("msg", "Data tidak valid")
                    }

                } catch (_: Exception) {
                    // Gunakan pesan HTTP jika bukan JSON
                }
            }

            return "Kesalahan server: ${e.code()}"
        }

        return e.localizedMessage
            ?: "Terjadi kesalahan koneksi"
    }

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {

        if (email.isBlank() || password.isBlank()) {
            errorMessage = "Email dan password wajib diisi"
            return
        }

        jalankan {

            val response = repository.login(
                LoginRequest(
                    email.trim(),
                    password
                )
            )

            tokenManager.saveToken(response.token)

            tokenManager.saveUsername(
                response.user.username
            )

            username = response.user.username
            isLoggedIn = true

            onSuccess()
        }
    }

    fun register(
        username: String,
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {

        if (
            username.trim().length < 3 ||
            username.trim().any { it.isWhitespace() }
        ) {
            errorMessage =
                "Username minimal 3 karakter tanpa spasi"
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS
                .matcher(email.trim()).matches()
        ) {
            errorMessage = "Format email salah"
            return
        }

        if (password.length < 8) {
            errorMessage = "Password minimal 8 karakter"
            return
        }

        jalankan {

            repository.register(
                RegisterRequest(
                    username.trim(),
                    email.trim(),
                    password
                )
            )

            onSuccess()
        }
    }

    fun getHewan() {

        jalankan(protectedRequest = true) {
            daftarHewan = repository.getHewan()
        }
    }

    fun getDetailHewan(id: Int) {

        detailHewan = null

        jalankan(protectedRequest = true) {
            detailHewan =
                repository.getDetailHewan(id)
        }
    }

    fun tambahHewan(
        hewan: HewanRequest,
        onSuccess: () -> Unit
    ) {

        jalankan(protectedRequest = true) {

            repository.tambahHewan(hewan)

            daftarHewan =
                repository.getHewan()

            onSuccess()
        }
    }

    fun editHewan(
        id: Int,
        hewan: HewanRequest,
        onSuccess: () -> Unit
    ) {

        jalankan(protectedRequest = true) {

            val response =
                repository.editHewan(id, hewan)

            detailHewan = response.data

            daftarHewan =
                repository.getHewan()

            onSuccess()
        }
    }

    fun hapusHewan(
        id: Int,
        onSuccess: () -> Unit
    ) {

        jalankan(protectedRequest = true) {

            repository.hapusHewan(id)

            daftarHewan =
                daftarHewan.filter { it.id != id }

            detailHewan = null

            onSuccess()
        }
    }

    fun logout() {

        tokenManager.clearToken()

        isLoggedIn = false
        username = ""
        daftarHewan = emptyList()
        detailHewan = null
        searchQuery = ""
        errorMessage = ""
    }
}