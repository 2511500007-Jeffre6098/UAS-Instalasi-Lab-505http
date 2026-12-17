package com.uas505http.instalasilab

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.uas505http.instalasilab.api.ApiConfig
import com.uas505http.instalasilab.databinding.ActivityTambahInstalasiBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import java.net.SocketTimeoutException

class TambahInstalasiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTambahInstalasiBinding

    private fun parseErrorMessage(response: Response<*>): String {
        return try {
            val raw = response.errorBody()?.string()
            if (raw.isNullOrEmpty()) return response.message()
            JSONObject(raw).optString("message", response.message())
        } catch (_: Exception) {
            response.message()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTambahInstalasiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Tambah Instalasi"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.btnSimpan.setOnClickListener {
            simpan()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun simpan() {
        val idMahasiswa = binding.etIdMahasiswa.text.toString().trim()
        val idSoftware = binding.etIdSoftware.text.toString().trim()
        val status = binding.etStatus.text.toString().trim()

        // 1. Validasi client-side (sebelum request)
        if (idMahasiswa.isEmpty() || idSoftware.isEmpty() || status.isEmpty()) {
            Toast.makeText(
                this,
                "Lengkapi ID Mahasiswa, ID Software, dan Status",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        if (idMahasiswa.toIntOrNull() == null) {
            binding.etIdMahasiswa.error = "ID Mahasiswa harus angka"
            return
        }
        if (idSoftware.toIntOrNull() == null) {
            binding.etIdSoftware.error = "ID Software harus angka"
            return
        }

        // Kunci tombol agar tidak double-click
        binding.btnSimpan.isEnabled = false
        binding.btnSimpan.text = "Menyimpan..."
        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val body = mapOf(
                    "id_mahasiswa" to idMahasiswa,
                    "id_software" to idSoftware,
                    "status" to status
                )

                val response = withContext(Dispatchers.IO) {
                    ApiConfig.getApiService().addInstalasi(body)
                }

                if (response.isSuccessful && response.body()?.status == true) {
                    Toast.makeText(
                        this@TambahInstalasiActivity,
                        "Tersimpan",
                        Toast.LENGTH_SHORT
                    ).show()
                    setResult(RESULT_OK) // pemicu refresh di MainActivity
                    finish()
                } else {
                    val code = response.code()
                    val msg = if (response.body() != null) {
                        response.body()?.message ?: response.message()
                    } else {
                        parseErrorMessage(response)
                    }
                    Toast.makeText(
                        this@TambahInstalasiActivity,
                        "Gagal ($code): $msg",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: SocketTimeoutException) {
                Toast.makeText(
                    this@TambahInstalasiActivity,
                    "Timeout, periksa IP & port server",
                    Toast.LENGTH_LONG
                ).show()
            } catch (e: IOException) {
                Toast.makeText(
                    this@TambahInstalasiActivity,
                    "Gagal terhubung (${e.localizedMessage})",
                    Toast.LENGTH_LONG
                ).show()
            } catch (e: HttpException) {
                Toast.makeText(
                    this@TambahInstalasiActivity,
                    "Kesalahan HTTP (${e.code()})",
                    Toast.LENGTH_LONG
                ).show()
            } catch (e: Exception) {
                Toast.makeText(
                    this@TambahInstalasiActivity,
                    "Terjadi kesalahan (${e.localizedMessage})",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                binding.btnSimpan.isEnabled = true
                binding.btnSimpan.text = "SIMPAN"
                binding.progressBar.visibility = View.GONE
            }
        }
    }
}