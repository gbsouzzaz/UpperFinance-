package com.example.upperfinance

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class Extrato : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.extrato, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.rvTransacoes)

        // Usando a Data Class "Transacao" que já criamos antes
        val listaTransacoes = listOf(
            Transacao(1, "Mercado", -150.50, "Alimentação"),
            Transacao(2, "Salário", 5000.00, "Entrada"),
            Transacao(3, "Conta de Luz", -120.00, "Moradia"),
            Transacao(4, "Compra Bitcoin", -500.00, "Investimento")
        )

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = TransacaoAdapter(listaTransacoes)
    }
}