package com.uas505http.instalasilab

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.uas505http.instalasilab.databinding.ActivityMainBinding
import com.uas505http.instalasilab.api.ApiConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import java.net.SocketTimeoutException
import com.uas505http.instalasilab.adapter.InstalasiAdapter

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: InstalasiAdapter

    private val tambahLauncher = registerForActivityResult( ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) loadData()

    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate((layoutInflater))
        setContentView(binding.root)

        setupRecyclerView()
        setupActions()
        loadData()

//        binding.btnTestConnection.setOnClickListener {
//            cekKoneksiApi()
//

    }

    //    private fun cekKoneksiApi() {
//        binding.progressBar.visibility = View.VISIBLE
//        binding.btnTestConnection.isEnabled = false
//        updateStatus("Status: Menghubungkan ke server.", Color.DKGRAY)
//
//        lifecycleScope.launch {
//            try {
//                val response = withContext(Dispatchers.IO) {
//                    ApiConfig.getApiService().getDaftarInstalasi()
//                }
//
//                if (response.isSuccessful) {
//                    val body = response.body()
//                    val jumlahData = body?.data?.size ?: 0
//                    updateStatus(
//                        "Status: Terhubung (HTTP ${response.code()})\n" + "Pesan: ${body?.message  ?:  "OK"} ($jumlahData data ditemukan)", Color.parseColor("#2E7D32")
//                    )
//                } else {
//                    updateStatus(
//                        "Status: Gagal merespons (HTTP ${response.code()} -${response.message()})",
//                        Color.parseColor("#C62828")
//                    )
//                }
//
//            } catch (e: SocketTimeoutException) {
//                updateStatus(
//                    "Status: Timeout — Server terlalu lama merespons. Periksa IP & port server.",
//                    Color.parseColor("#C62828")
//                )
//            } catch (e: IOException) {
//                updateStatus(
//                    "Status: Gagal terhubung ke jaringan(${e.localizedMessage})",
//                    Color.parseColor("#C62828")
//                )
//            } catch (e: HttpException) {
//                updateStatus(
//                    "Status: Kesalahan HTTP (${e.code()})", Color.parseColor("#C62828")
//                )
//            } catch (e: Exception) {
//                updateStatus(
//                    "Status: Terjadi kesalahan (${e.localizedMessage})", Color.parseColor("#C62828")
//                )
//            } finally {
//                binding.progressBar.visibility = View.GONE
//                binding . btnTestConnection . isEnabled = true
//            }
//        }
//    }
    private val editLauncher = registerForActivityResult( ActivityResultContracts.StartActivityForResult() ) {
            result -> if (result.resultCode == Activity.RESULT_OK) loadData()
    }
    private fun setupRecyclerView() {
        adapter = InstalasiAdapter(
            onItemClick = { instalasi -> showDetail(instalasi.id) },
            onEdit = { instalasi -> bukaEdit(instalasi) },
            onHapus = { instalasi -> konfirmasiHapus(instalasi) }
        )
        binding.rvInstalasi.layoutManager = LinearLayoutManager(this)
        binding.rvInstalasi.adapter = adapter
    }

    private fun setupActions() {
        // TAMBAHAN POST: tombol Tambah membuka form
        binding.btnTambah.setOnClickListener {
            tambahLauncher.launch(
                Intent(this, TambahInstalasiActivity::class.java)
            )
        }

        binding.btnCari.setOnClickListener {
            val keyword = binding.etSearch.text.toString().trim()
            loadData(keyword.ifEmpty { null })
        }

        binding.btnReset.setOnClickListener {
            binding.etSearch.text?.clear()
            loadData()
        }
    }
    private fun bukaEdit(i: com.uas505http.instalasilab.model.Instalasi)
    {
        val intent = Intent(this,

            EditInstalasiActivity::class.java).apply {
            putExtra(EditInstalasiActivity.EXTRA_ID, i.id)
            putExtra(EditInstalasiActivity.EXTRA_DATE, i.date)
            putExtra(EditInstalasiActivity.EXTRA_MAHASISWA, i.id_mhs)
            putExtra(EditInstalasiActivity.EXTRA_SOFTWARE, i.id_sfwr)
            putExtra(EditInstalasiActivity.EXTRA_STATUS, i.status)
        }
        editLauncher.launch(intent)
    }
    private fun konfirmasiHapus(i: com.uas505http.instalasilab.model.Instalasi) {
        AlertDialog.Builder(this).setTitle("Hapus?").setMessage("Yakin ingin menghapus?\n" +
                "No Instalasi: ${i.id}\n" +
                "Mahasiswa: ${i.nm_mhs}\n" +
                "Software: (${i.nm_sfwr})?\n\n" +
                "Tindakan tidak bisa dibatalkan.").setPositiveButton("Hapus") { _, _ -> hapus(i.id) }.setNegativeButton("Batal", null).show()
    }

    private fun hapus(id: String) {
        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    ApiConfig.getApiService().deleteInstalasi(id)
                }
                if (response.isSuccessful && response.body()?.status ==

                    true) {

                    Toast.makeText(this@MainActivity, "Berhasil Dihapus",
                        Toast.LENGTH_SHORT).show()
                    loadData()
                } else {
                    val code = response.code()
                    val msg = if (response.body() != null) {
                        response.body()?.message ?: response.message()
                    } else {
                        parseErrorMessage(response)
                    }
                    Toast.makeText(
                        this@MainActivity,
                        "Gagal Menghapus ($code): $msg",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Gagal Menghapus (${e.localizedMessage})", Toast.LENGTH_LONG).show()
            }
        }
    }
    private fun loadData(keyword: String? = null) {
        binding.progressBar.visibility = View.VISIBLE
        binding.tvEmpty.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    if (keyword.isNullOrEmpty()) {
                        ApiConfig.getApiService().getDaftarInstalasi()
                    } else {
                        ApiConfig.getApiService().searchInstalasi(keyword)
                    }
                }

                if (response.isSuccessful) {
                    val list = response.body()?.data.orEmpty()
                    adapter.updateData(list)
                    binding.tvHeader.text = "Data Instalasi (${list.size})"

                    if (list.isEmpty()) {
                        adapter.updateData(emptyList())
                        binding.tvEmpty.visibility = View.VISIBLE
                        binding.tvEmpty.text =
                            if (keyword.isNullOrEmpty()) {
                                "Belum ada data"
                            } else {
                                "Tidak ditemukan untuk \"$keyword\""
                            }
                    } else {
                        binding.tvEmpty.visibility = View.GONE
                    }

                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Gagal memuat (HTTP ${response.code()})",
                        Toast.LENGTH_SHORT
                    ).show()

                    adapter.updateData(emptyList())
                    binding.tvEmpty.visibility = View.VISIBLE
                    binding.tvEmpty.text =
                        "Gagal memuat (HTTP ${response.code()})"
                }

            } catch (e: SocketTimeoutException) {
                binding.tvEmpty.visibility = View.VISIBLE
                binding.tvEmpty.text =
                    "Timeout — periksa IP & port server."

            } catch (e: IOException) {
                binding.tvEmpty.visibility = View.VISIBLE
                binding.tvEmpty.text =
                    "Gagal terhubung (${e.localizedMessage})"

            } catch (e: HttpException) {
                binding.tvEmpty.visibility = View.VISIBLE
                binding.tvEmpty.text =
                    "Kesalahan HTTP (${e.code()})"

            } catch (e: Exception) {
                binding.tvEmpty.visibility = View.VISIBLE
                binding.tvEmpty.text =
                    "Terjadi kesalahan (${e.localizedMessage})"

            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun showDetail(id: String) {
        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    ApiConfig.getApiService().getDetailInstalasi(id)
                }

                if (response.isSuccessful) {
                    val i = response.body()?.data

                    if (i != null) {
                        AlertDialog.Builder(this@MainActivity)
                            .setTitle(i.nm_mhs)
                            .setMessage(
                                "No Instalasi: ${i.id}\n" +
                                        "Software: ${i.nm_sfwr}\n" +
                                        "Status: ${i.status}\n" +
                                        "Created At: ${i.date}"
                            )
                            .setPositiveButton("Tutup", null)
                            .show()
                    } else {
                        Toast.makeText(
                            this@MainActivity,
                            "Data tidak ditemukan",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Detail gagal (HTTP ${response.code()})",
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } catch (e: Exception) {
                Toast.makeText(
                    this@MainActivity,
                    "Gagal memuat detail (${e.localizedMessage})",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun parseErrorMessage(response: Response<*>): String {
        return try {
            val raw = response.errorBody()?.string()

            if (raw.isNullOrEmpty()) return response.message()

            JSONObject(raw).optString("message", response.message())
        } catch (_: Exception) {
            response.message()
        }
    }
}