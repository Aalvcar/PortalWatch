package dam.pmdm.portalwatch

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.auth.FirebaseAuth

class RegisterActivity : BaseActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        auth = FirebaseAuth.getInstance()

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnRegister = findViewById<MaterialButton>(R.id.btnRegister)

        btnRegister.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val confirmPassword = etConfirmPassword.text.toString().trim()

            // Validación básica
            if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                showErrorDialog(
                    getString(R.string.title_error),
                    getString(R.string.campos_obligatorios)
                )
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.error = getString(R.string.validation_email)
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                etConfirmPassword.error = getString(R.string.validation_password_repeat)
                return@setOnClickListener
            }

            if (password.length < 6) {
                etPassword.error = getString(R.string.validation_password)
                return@setOnClickListener
            }

            // Crear usuario en Firebase
            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {

                        // Cerrar sesión para que no quede logueado y obligarlo a loguear la primera vez
                        FirebaseAuth.getInstance().signOut()

                        // Mostrar Toast
                        Toast.makeText(
                            this,
                            getString(R.string.message_ok),
                            Toast.LENGTH_SHORT
                        ).show()

                        // Esperar que desaparezca antes de ir a Login
                        val duration = 2000L // Toast.LENGTH_SHORT ≈ 2 segundos
                        window.decorView.postDelayed({
                            goToLogin()
                        }, duration)
                    } else {
                        showErrorDialog(
                            getString(R.string.title_error),
                            getString(R.string.error_BBDD)
                        )
                    }
                }
        }
    }

    private fun goToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }

    private fun showErrorDialog(title: String, message: String) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message).setIcon(R.drawable.icon_error)
            .setPositiveButton("OK", null)
            .show()
    }
}
