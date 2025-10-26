package br.guilherme.cadastrologinalunos.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.guilherme.cadastrologinalunos.R
import br.guilherme.cadastrologinalunos.model.Usuario
import br.guilherme.cadastrologinalunos.model.UsuarioDao
import br.guilherme.cadastrologinalunos.model.UsuarioDaoImpl

class CadastroActivity : AppCompatActivity() {

    private val usuarioDao = UsuarioDaoImpl()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cadastro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val EdtNomeCad = findViewById<EditText>(R.id.edtNomeCad)
        val EdtEmailCad = findViewById<EditText>(R.id.edtEmailCad)
        val EdtSenhaCad = findViewById<EditText>(R.id.edtSenhaCad)
        val EdtCelCad = findViewById<EditText>(R.id.edtCelCad)
        val EdtIdadeCad = findViewById<EditText>(R.id.edtIdadeCad)

        val BtnCadastrarCad = findViewById<Button>(R.id.btnCadastrarCad)

        BtnCadastrarCad.setOnClickListener {

            val nome = EdtNomeCad.text.toString()
            val email = EdtEmailCad.text.toString()
            val senha = EdtSenhaCad.text.toString()
            val cel = EdtCelCad.text.toString()
            val idade = EdtIdadeCad.text.toString().toInt()
            if (email.isBlank() || senha.isBlank()) { //Validação pra impedir campos vazios
                Toast.makeText(this, "Por favor, preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener // Interrompe a execução do clique aqui
            }


            val usuario = Usuario(email, senha, nome, cel, idade)
            usuarioDao.adiccionarUsuario(usuario)

            Toast.makeText(this, "Cadastro feito.", Toast.LENGTH_SHORT).show()

        }






    }
}