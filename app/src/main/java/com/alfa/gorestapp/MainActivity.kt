package com.alfa.gorestapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.util.Log
import android.view.View
import android.widget.*
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.alfa.gorestapp.adapter.UserAdapter
import com.alfa.gorestapp.model.User
import com.alfa.gorestapp.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    private val TAG = "MainActivity"
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var etSearch: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        progressBar = findViewById(R.id.progressBar)
        etSearch = findViewById(R.id.etSearch)

        // LinearLayoutManager = tampilkan item secara vertikal
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Tombol Load -> panggil GET users halaman terakhir
        findViewById<Button>(R.id.btnLoad).setOnClickListener {
            loadUsers(page = 1)
        }

        // Tombol Search -> panggil GET search berdasarkan nama
        findViewById<Button>(R.id.btnSearch).setOnClickListener {
            val query = etSearch.text.toString().trim()
            if (query.isNotEmpty()) searchUsers(query)
            else Toast.makeText(this, "Masukkan nama!", Toast.LENGTH_SHORT).show()
        }

        // Tombol ke halaman POST
        findViewById<Button>(R.id.btnGoToPost).setOnClickListener {
            startActivity(Intent(this, PostUserActivity::class.java))
        }

        loadUsers(page = 1) // load otomatis saat buka app
    }

    // ── GET LIST USER (halaman terakhir) ──────────────────────────
    private fun loadUsers(page: Int) {
        showLoading(true)
        RetrofitClient.instance.getUsers(page).enqueue(object : Callback<List<User>> {
            // onResponse dipanggil jika server memberikan respons (apapun kode-nya)
            override fun onResponse(call: Call<List<User>>, response: Response<List<User>>) {
                showLoading(false)
                if (response.isSuccessful) { // HTTP 200-299
                    val users = response.body() ?: emptyList()
                    Log.d(TAG, "Jumlah user: ${users.size}")
                    recyclerView.adapter = UserAdapter(users)

                } else {
                    Log.e(TAG, "Error: ${response.code()} ${response.message()}")
                    Toast.makeText(
                        this@MainActivity,
                        "Gagal: ${response.code()}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            // onFailure dipanggil jika tidak ada koneksi / timeout
            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                showLoading(false)
                Log.e(TAG, "onFailure: ${t.message}")
                Toast.makeText(
                    this@MainActivity,
                    "Koneksi gagal: ${t.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        })
    }

    // ── GET SEARCH USER ───────────────────────────────────────────
    private fun searchUsers(name: String) {
        showLoading(true)
        RetrofitClient.instance.searchUsers(name).enqueue(object : Callback<List<User>> {
            override fun onResponse(call: Call<List<User>>, response: Response<List<User>>) {
                showLoading(false)
                if (response.isSuccessful) {
                    val users = response.body() ?: emptyList()

                    if (users.isEmpty()) {
                        Toast.makeText(
                            this@MainActivity,
                            "User tidak ditemukan",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    recyclerView.adapter = UserAdapter(users)
                }
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                showLoading(false)
                Toast.makeText(
                    this@MainActivity,
                    "Error: ${t.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        })
    }

    private fun showLoading(show: Boolean) {
        progressBar.visibility = if (show) View.VISIBLE else View.GONE
    }
}