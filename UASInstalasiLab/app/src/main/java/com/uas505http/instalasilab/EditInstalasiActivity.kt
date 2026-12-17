package com.uas505http.instalasilab

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.uas505http.instalasilab.api.ApiConfig
import com.uas505http.instalasilab.databinding.ActivityEditInstalasiBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import retrofit2.Response
import org.json.JSONObject
import java.io.IOException
import java.net.SocketTimeoutException

class EditInstalasiActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ID = "EXTRA_ID"
        const val EXTRA_DATE = "EXTRA_DATE"
        const val EXTRA_MAHASISWA = "EXTRA_MAHASISWA"
        const val EXTRA_SOFTWARE = "EXTRA_SOFTWARE"
        const val EXTRA_STATUS = "EXTRA_STATUS"
    }

    private lateinit var binding: ActivityEditInstalasiBinding
    private var FormId: String = ""
    private var Created_At: String = ""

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
        binding = ActivityEditInstalasiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Edit Form Instalasi"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Pre-fill dari Intent
        FormId = intent.getStringExtra(EXTRA_ID).orEmpty()
        Created_At = intent.getStringExtra(EXTRA_DATE).orEmpty()


        binding.tvIdInfo.text = "ID: $FormId"
        binding.tvIdDate.text   ="Dibuat: $Created_At"
        binding.etIdMhs.setText(intent.getStringExtra(EXTRA_MAHASISWA).orEmpty())
        binding.etSoftware.setText(intent.getStringExtra(EXTRA_SOFTWARE).orEmpty())
        binding.etStatus.setText(intent.getStringExtra(EXTRA_STATUS).orEmpty())

        // Jurusan ID tidak dikembalikan server (hanya nama).
        // User mengisi manual sesuai tabel jurusan.

        if (FormId.isEmpty()) {
            Toast.makeText(
                this,
                "ID tidak valid",
                Toast.LENGTH_SHORT
            ).show()

            finish()
            return
        }

        binding.btnSimpan.setOnClickListener {
            update()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun update() {
        val mhs_id = binding.etIdMhs.text.toString().trim()
        val sfr_id = binding.etSoftware.text.toString().trim()
        val status = binding.etStatus.text.toString().trim()

        if (mhs_id.isEmpty() || sfr_id.isEmpty() || status.isEmpty()) {
            Toast.makeText(
                this,
                "Lengkapi ID Mahasiswa, ID Software, dan Status Form",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        if (mhs_id.toIntOrNull() == null) {
            binding.etIdMhs.error = "ID Mahasiswa harus merupakan angka"
            return
        }

        if (sfr_id.toIntOrNull() == null) {
            binding.etSoftware.error = "ID Software harus merupakan angka"
            return
        }

        binding.btnSimpan.isEnabled = false
        binding.btnSimpan.text = "Sedang Mengupdate..."
        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val body = mapOf(
                    "id_mahasiswa" to mhs_id,
                    "id_software" to sfr_id,
                    "status" to status
                )

                val response = withContext(Dispatchers.IO) {
                    ApiConfig.getApiService().updateInstalasi(
                        FormId,
                        body
                    )
                }

                if (response.isSuccessful && response.body()?.status == true) {
                    Toast.makeText(
                        this@EditInstalasiActivity,
                        "Berhasil Diupdate",
                        Toast.LENGTH_SHORT
                    ).show()

                    setResult(RESULT_OK)
                    finish()
                } else {
                    val code = response.code()

                    val msg = if (response.body() != null) {
                        response.body()?.message ?: response.message()
                    } else {
                        parseErrorMessage(response)
                    }

                    Toast.makeText(
                        this@EditInstalasiActivity,
                        "Gagal ($code): $msg",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: SocketTimeoutException) {
                Toast.makeText(
                    this@EditInstalasiActivity,
                    "Timeout — periksa IP & port",
                    Toast.LENGTH_LONG
                ).show()

            } catch (e: IOException) {
                Toast.makeText(
                    this@EditInstalasiActivity,
                    "Gagal terhubung (${e.localizedMessage})",
                    Toast.LENGTH_LONG
                ).show()

            } catch (e: HttpException) {
                Toast.makeText(
                    this@EditInstalasiActivity,
                    "Kesalahan HTTP (${e.code()})",
                    Toast.LENGTH_LONG
                ).show()

            } catch (e: Exception) {
                Toast.makeText(
                    this@EditInstalasiActivity,
                    "Terjadi kesalahan (${e.localizedMessage})",
                    Toast.LENGTH_LONG
                ).show()

            } finally {
                binding.btnSimpan.isEnabled = true
                binding.btnSimpan.text = "UPDATE"
                binding.progressBar.visibility = View.GONE
            }
        }
    }
}

