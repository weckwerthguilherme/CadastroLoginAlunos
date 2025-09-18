package br.guilherme.cadastrologinalunos.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.guilherme.cadastrologinalunos.R
import br.guilherme.cadastrologinalunos.adapter.UsuarioAdapter
import br.guilherme.cadastrologinalunos.model.Produto
import br.guilherme.cadastrologinalunos.model.ProdutoDaoImpl
import br.guilherme.cadastrologinalunos.model.UsuarioDaoImpl

class ListaUsuariosActivity : AppCompatActivity(R.layout.activity_lista_usuarios) {
    //private val usuarioDao = UsuarioDaoImpl()
    private val produtoDao = ProdutoDaoImpl()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }



//        val rvUsuario = findViewById<RecyclerView>(R.id.rv_usuarios) //codigo antigo nao vai usar pro desafio
//        val usuarios = usuarioDao.obterUsuarios() //isso aqui exibe a lista de usuarios
//        rvUsuario.layoutManager = LinearLayoutManager(this)
//        rvUsuario.adapter = UsuarioAdapter(usuarios)

        val txvVerProdutos = findViewById<TextView>(R.id.txv_ver_produtos)
        val edtNomeProduto = findViewById<EditText>(R.id.edt_nome_produto)
        val edtValorProduto = findViewById<EditText>(R.id.edt_valor_produto)
        val edtLinkImagemProduto = findViewById<EditText>(R.id.edt_link_imagem_produto)
        val btnCadastrarProduto = findViewById<Button>(R.id.btn_cadastrar_produto)

        btnCadastrarProduto.setOnClickListener() {
            val nome_produto = edtNomeProduto.text.toString()
            val valor_produto = edtValorProduto.text.toString()
            val link_imagem_produto = edtLinkImagemProduto.text.toString()
            val produto = Produto(nome_produto, valor_produto, link_imagem_produto)
            produtoDao.adicionarProduto(produto)


        }


        txvVerProdutos.setOnClickListener() {
            val intent = Intent(this, ListaProdutosActivity::class.java)
            startActivity(intent)
        }



    }
}