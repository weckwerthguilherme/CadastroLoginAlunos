package br.guilherme.cadastrologinalunos.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.guilherme.cadastrologinalunos.R
import br.guilherme.cadastrologinalunos.adapter.ProdutoAdapter
import br.guilherme.cadastrologinalunos.model.ProdutoDao
import br.guilherme.cadastrologinalunos.model.ProdutoDaoImpl

class ListaProdutosActivity : AppCompatActivity(R.layout.activity_lista_produtos) {
    private val ProdutoDao = ProdutoDaoImpl()

    override fun onCreate(savedInstanceState: Bundle?) {


        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rvListaProdutos = findViewById<RecyclerView>(R.id.rv_lista_produtos)
        val produtos = ProdutoDao.listarProdutos()
        rvListaProdutos.layoutManager = LinearLayoutManager(this)
        rvListaProdutos.adapter = ProdutoAdapter(produtos)
    }
}