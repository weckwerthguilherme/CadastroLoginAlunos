package br.guilherme.cadastrologinalunos.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.guilherme.cadastrologinalunos.R
import br.guilherme.cadastrologinalunos.model.Produto
import com.bumptech.glide.Glide

class ProdutoAdapter(private val produtos: MutableList<Produto>) :
    RecyclerView.Adapter<ProdutoAdapter.ViewHolder>(){

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txvNomeProduto: TextView = itemView.findViewById(R.id.txv_nome_produto)
        val txvValorProduto: TextView = itemView.findViewById(R.id.txv_valor_produto)
        val txvLinkImagemProduto: TextView = itemView.findViewById(R.id.txv_link_imagem)
        val btnEditarProduto: Button = itemView.findViewById(R.id.btn_editar_produto)
        val btnExcluirProduto: Button = itemView.findViewById(R.id.btn_excluir_produto)
        val imgProduto: ImageView = itemView.findViewById(R.id.img_produto)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_produto, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return produtos.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val produto = produtos[position]
        holder.txvNomeProduto.text = produto.nomeProduto
        holder.txvValorProduto.text = produto.valorProduto
        holder.txvLinkImagemProduto.text = produto.linkImagemProduto

        Glide.with(holder.itemView.context)
            .load(produto.linkImagemProduto)
            //.placeholder(R.drawable.placeholder) // imagem que aparece enquanto carrega (opcional)
            //.error(R.drawable.error_image) // imagem em caso de erro (opcional)
            .into(holder.imgProduto)
        holder.btnExcluirProduto.setOnClickListener(){
            removerProduto(position)

        }
    }
    private fun removerProduto(position: Int) {
        produtos.removeAt(position)
        notifyItemRemoved(position)
    }


}