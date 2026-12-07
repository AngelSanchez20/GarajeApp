package com.example.garajeapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : ComponentActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        val etEmail = findViewById<EditText>(R.id.etEmailLogin)
        val etPassword = findViewById<EditText>(R.id.etPasswordLogin)
        val btnIniciarSesion = findViewById<Button>(R.id.btnIniciarSesion)
        val btnIrARegistro = findViewById<Button>(R.id.btnIrARegistro)
        val pbLogin = findViewById<ProgressBar>(R.id.pbLogin)

        btnIniciarSesion.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (email.isEmpty()) {
                Toast.makeText(this, "Introduce tu correo electrónico", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                Toast.makeText(this, "Introduce tu contraseña", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            pbLogin.visibility = View.VISIBLE
            btnIniciarSesion.isEnabled = false

            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->
                    pbLogin.visibility = View.GONE
                    btnIniciarSesion.isEnabled = true

                    if (task.isSuccessful) {
                        Toast.makeText(this, "Sesión iniciada correctamente", Toast.LENGTH_SHORT).show()
                        val intent = Intent(this, MainActivity::class.java).apply {
                            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        }
                        startActivity(intent)
                        finish()
                    } else {
                        val error = task.exception?.localizedMessage ?: "Credenciales incorrectas o error de conexión"
                        Toast.makeText(this, "Error al iniciar sesión: $error", Toast.LENGTH_LONG).show()
                    }
                }
        }

        btnIrARegistro.setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
        }
    }
}
