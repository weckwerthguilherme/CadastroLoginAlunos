package br.guilherme.cadastrologinalunos.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.guilherme.cadastrologinalunos.R
import br.guilherme.cadastrologinalunos.model.Usuario
import br.guilherme.cadastrologinalunos.model.UsuarioDaoImpl

class MainActivity : AppCompatActivity(R.layout.activity_main) {

    private val usuarioDao = UsuarioDaoImpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtLogin = findViewById<EditText>(R.id.edt_login)
        val edtSenha = findViewById<EditText>(R.id.edt_senha)
        val btnLogin = findViewById<Button>(R.id.btn_login)
        val btnCadastrar = findViewById<Button>(R.id.btn_cadastrar)
        val btnEsqueci = findViewById<Button>(R.id.btn_esqueci)

        btnEsqueci.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Erro")
            builder.setMessage("Contate o administrador")
            val alert = builder.create()
            alert.show()
        }

        btnCadastrar.setOnClickListener {

            val intent = Intent(this, CadastroActivity::class.java)
            startActivity(intent)
            edtLogin.text.clear()
            edtSenha.text.clear()


        //            val email = edtLogin.text.toString()
//            val senha = edtSenha.text.toString()
//            if (email.isBlank() || senha.isBlank()) { //Validação pra impedir campos vazios
//                Toast.makeText(this, "Por favor, preencha todos os campos", Toast.LENGTH_SHORT).show()
//                return@setOnClickListener // Interrompe a execução do clique aqui
//            }
//
//            val usuario = Usuario(email, senha)
//            usuarioDao.adiccionarUsuario(usuario)
//            edtLogin.text.clear()
//            edtSenha.text.clear()
//
        }

        btnLogin.setOnClickListener {

            val email = edtLogin.text.toString()
            val senha = edtSenha.text.toString()
            if (email.isBlank() || senha.isBlank()) { //Validação pra impedir campos vazios
                Toast.makeText(this, "Por favor, preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener // Interrompe a execução do clique aqui
            }
            //Obem os usuarios da lista
            val usuariosCadastrados = usuarioDao.obterUsuarios()

            // Verificar se ALGUM usuário na lista corresponde ao e-mail E senha digitados.
            //A função 'any' percorre a lista e retorna 'true' assim que encontra o primeiro
            //item que satisfaz a condição. É mais eficiente que um 'for' manual.
            //'it' se refere a cada objeto 'Usuario' dentro da lista durante a iteração.

            val loginSucesso = usuariosCadastrados.any{it.emailUsuario == email && it.senhaUsuario == senha}

            if (loginSucesso) {
                val intent = Intent(this, ListaUsuariosActivity::class.java)
                startActivity(intent)
                edtLogin.text.clear()
                edtSenha.text.clear()
            } else {
                Toast.makeText(this, "E-mail ou senha incorretos", Toast.LENGTH_SHORT).show()
            }

        }

    }
}