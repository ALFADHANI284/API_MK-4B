package com.alfa.gorestapp

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.alfa.gorestapp.model.CreateUserRequest
import com.alfa.gorestapp.model.User
import com.alfa.gorestapp.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PostUserActivity : AppCompatActivity() {
    private val TAG = "PostUserActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_post_user)

        val etToken = findViewById<EditText>(R.id.etToken)
        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val rgStatus = findViewById<RadioGroup>(R.id.rgStatus)
        val btnPost = findViewById<Button>(R.id.btnPost)

        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnPost.setOnClickListener {
            // Ambil nilai dari form
            val token = etToken.text.toString().trim()
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val gender = if (rgGender.checkedRadioButtonId == R.id.rbMale) "male" else "female"
            val status = if (rgStatus.checkedRadioButtonId == R.id.rbActive) "active" else "inactive"

            // Validasi form: hentikan eksekusi jika ada field kosong
            if (token.isEmpty() || name.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Semua field wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Buat object request body
            val requestBody = CreateUserRequest(name, email, gender, status)

            // Format token: 'Bearer <token>'
            val authHeader = "Bearer $token"

            // Tampilkan loading
            progressBar.visibility = View.VISIBLE
            btnPost.isEnabled = false

            // Kirim request POST ke server
            RetrofitClient.instance.createUser(authHeader, requestBody)
                .enqueue(object : Callback<User> {
                    override fun onResponse(call: Call<User>, response: Response<User>) {
                        progressBar.visibility = View.GONE
                        btnPost.isEnabled = true

                        if (response.isSuccessful) {
                            // HTTP 201 Created (Sukses)
                            val user = response.body()
                            val msg = "☑ Berhasil! ID baru: ${user?.id}\nNama: ${user?.name}\nEmail: ${user?.email}"
                            tvResult.text = msg
                            tvResult.setTextColor(0xFF2E7D32.toInt())
                            Log.d(TAG, "POST sukses: $user")

                        } else if (response.code() == 401) {
                            // 401 Unauthorized
                            tvResult.text = "X 401 Unauthorized\nToken salah/expired!"
                            tvResult.setTextColor(0xFFC62828.toInt())

                        } else if (response.code() == 422) {
                            // 422 Unprocessable Entity (email sudah terpakai / validasi gagal)
                            val errBody = response.errorBody()?.string()
                            tvResult.text = "X 422 Validation Error:\n$errBody"
                            tvResult.setTextColor(0xFFC62828.toInt())
                            Log.e(TAG, "422 Error: $errBody")

                        } else {
                            // Error kode HTTP lainnya
                            tvResult.text = "X Error ${response.code()}: ${response.message()}"
                            tvResult.setTextColor(0xFFC62828.toInt())
                        }
                    }

                    override fun onFailure(call: Call<User>, t: Throwable) {
                        progressBar.visibility = View.GONE
                        btnPost.isEnabled = true
                        tvResult.text = "X Koneksi gagal: ${t.message}"
                        tvResult.setTextColor(0xFFC62828.toInt())
                        Log.e(TAG, "onFailure: ${t.message}")
                    }
                })
        }
    }
}