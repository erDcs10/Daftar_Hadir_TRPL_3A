package id.ac.pnm.daftarhadirtrpl3a

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editTextEmail: EditText = findViewById<EditText>(R.id.editTextEmailAddress)
        val editTextPassword: EditText = findViewById<EditText>(R.id.editTextPassword)
        val buttonLogin: Button = findViewById<Button>(R.id.buttonLogin)

        //1. Pakai Interface
/*        buttonLogin.setOnClickListener(){

        }*/


        //2. Pakai Lambda


        //LISTEN ON CLICK

        buttonLogin.setOnClickListener {
            val email: String = editTextEmail.text.toString()
            val intentLoginToMain = Intent(this, MainActivity::class.java)

            intentLoginToMain.putExtra(KEY_USERNAME, email)
            startActivity(intentLoginToMain)

            Toast.makeText(this, "User Login: $email", Toast.LENGTH_SHORT).show()
        }

        editTextEmail.setOnClickListener {

        }

        editTextPassword.setOnClickListener {


        }

    }

/*    override fun onClick(v: View?) {
        Toast.makeText(this, "Button Clicked via Interface", Toast.LENGTH_SHORT).show()
    }*/
    companion object {
        const val KEY_USERNAME : String = "username"
    }

}