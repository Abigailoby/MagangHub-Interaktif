package com.interaktif.maganghub.view.login

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar
import com.interaktif.maganghub.R
import com.interaktif.maganghub.databinding.ActivityLoginBinding
import com.interaktif.maganghub.utils.SessionManager
import com.interaktif.maganghub.view.home.MainActivity

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var session: SessionManager
    private val validEmail = "test@example.com"
    private val validPassword = "12345678"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        session = SessionManager(this)
        if (session.isLoggedIn()) {
            goToMain()
            return
        }

        binding.btnLogin.setOnClickListener {
            hideKeyboard()

            val email = binding.etEmail.text.toString().trim()
            val pass = binding.etPassword.text.toString()

            if (email == validEmail && pass == validPassword) {
                showLoading(true)
                Snackbar.make(binding.root, "Login berhasil...", Snackbar.LENGTH_SHORT).show()
                session.setLogin(true)
                binding.root.postDelayed({
                    goToMain()
                }, 1500)
            } else {
                showLoading(false)
                Snackbar.make(binding.root, "Login gagal: email/password salah", Snackbar.LENGTH_SHORT).show()
            }
        }
    }

    private fun goToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private fun hideKeyboard() {
        val view = this.currentFocus
        if (view != null) {
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }

    private fun showLoading(isLoading: Boolean) {
        if (isLoading) {
            binding.progressBar.visibility = View.VISIBLE
            binding.btnLogin.visibility = View.INVISIBLE // Tombol disembunyikan sementara
        } else {
            binding.progressBar.visibility = View.GONE
            binding.btnLogin.visibility = View.VISIBLE // Tombol dimunculkan kembali
        }
    }
}