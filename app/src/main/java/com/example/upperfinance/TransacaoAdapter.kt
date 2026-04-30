package com.example.upperfinance

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TransacaoAdapter(private val lista: List<Transacao>) :
    RecyclerView.Adapter<TransacaoAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtDescricao: TextView = view.findViewById(R.id.item_titulo)
        val txtCategoria: TextView = view.findViewById(R.id.item_categoria)
        val txtValor: TextView = view.findViewById(R.id.item_valor)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Puxando o seu layout item_transacao.xml
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transacao, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]
        holder.txtDescricao.text = item.descricao
        holder.txtCategoria.text = item.categoria
        // Formata o valor para ter duas casas decimais e o R$
        holder.txtValor.text = "R$ ${String.format("%.2f", item.valor)}"
    }

    override fun getItemCount() = lista.size
}