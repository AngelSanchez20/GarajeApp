package com.example.garajeapp

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore

class RegistroActivity : ComponentActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        val etNombre = findViewById<EditText>(R.id.etNombreRegistro)
        val etEmail = findViewById<EditText>(R.id.etEmailRegistro)
        val etPassword = findViewById<EditText>(R.id.etPasswordRegistro)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPasswordRegistro)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)
        val btnVolverALogin = findViewById<Button>(R.id.btnVolverALogin)
        val pbRegistro = findViewById<ProgressBar>(R.id.pbRegistro)

        btnRegistrar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()

            if (nombre.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Formato de correo electrónico no válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password.length < 6) {
                Toast.makeText(this, "La contraseña debe tener al menos 6 caracteres", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            pbRegistro.visibility = View.VISIBLE
            btnRegistrar.isEnabled = false

            // 1. Crear usuario en Firebase Authentication
            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        val uid = auth.currentUser?.uid
                        if (uid != null) {
                            val usuarioMap = hashMapOf(
                                "nombre" to nombre,
                                "email" to email,
                                "fechaRegistro" to FieldValue.serverTimestamp()
                            )

                            // 2. Guardar perfil de usuario en Cloud Firestore (documento usuarios/{uid})
                            db.collection("usuarios").document(uid)
                                .set(usuarioMap)
                                .addOnSuccessListener {
                                    pbRegistro.visibility = View.GONE
                                    btnRegistrar.isEnabled = true
                                    Toast.makeText(this, "Registro completado con éxito", Toast.LENGTH_SHORT).show()

                                    val intent = Intent(this, MainActivity::class.java).apply {
                                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                                    }
                                    startActivity(intent)
                                    finish()
                                }
                                .addOnFailureListener { e ->
                                    // Se cierra la sesión en Auth al fallar el guardado del perfil en Firestore
                                    auth.signOut()
                                    pbRegistro.visibility = View.GONE
                                    btnRegistrar.isEnabled = true
                                    Toast.makeText(
                                        this,
                                        "Error al guardar el perfil del usuario en Firestore: ${e.localizedMessage}",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                        } else {
                            auth.signOut()
                            pbRegistro.visibility = View.GONE
                            btnRegistrar.isEnabled = true
                            Toast.makeText(this, "Error: no se pudo obtener el identificador del usuario", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        pbRegistro.visibility = View.GONE
                        btnRegistrar.isEnabled = true
                        val error = task.exception?.localizedMessage ?: "Error al registrar la cuenta"
                        Toast.makeText(this, "Error de registro: $error", Toast.LENGTH_LONG).show()
                    }
                }
        }

        btnVolverALogin.setOnClickListener {
            finish()
        }
    }
}
