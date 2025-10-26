package br.guilherme.cadastrologinalunos.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.guilherme.cadastrologinalunos.R
import br.guilherme.cadastrologinalunos.model.Usuario

class UsuarioAdapter(private val usuarios: List<Usuario>):
    RecyclerView.Adapter<UsuarioAdapter.ViewHolder>(){
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txvUsuario: TextView = itemView.findViewById(R.id.txv_usuario)
        val txvNome: TextView = itemView.findViewById(R.id.txv_nome)
        val txvCel: TextView = itemView.findViewById(R.id.txv_cel)
        val txvIdade: TextView = itemView.findViewById(R.id.txv_idadde)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UsuarioAdapter.ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_usuario, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: UsuarioAdapter.ViewHolder, position: Int) {
        val usuario = usuarios[position]
        holder.txvUsuario.text = usuario.emailUsuario
        holder.txvNome.text = usuario.nomeUsuario
        holder.txvCel.text = usuario.celUsuario
        holder.txvIdade.text = usuario.idadeUsuario.toString()
    }

    override fun getItemCount(): Int {
        return usuarios.size
    }

}