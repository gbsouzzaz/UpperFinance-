package com.example.upperfinance

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.Fragment

class Home : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Botões Principais
        val btnExtrato = view.findViewById<LinearLayout>(R.id.btnExtrato)
        val btnDeposito = view.findViewById<LinearLayout>(R.id.btnDeposito)
        val btnRetirada = view.findViewById<LinearLayout>(R.id.btnRetirada)
        val btnTransferir = view.findViewById<LinearLayout>(R.id.btnTransferir)

        // Botões de Investimento
        val btnInvestirAcoes = view.findViewById<View>(R.id.btnInvestirAcoes)
        val btnInvestirCripto = view.findViewById<View>(R.id.btnInvestirCripto)


        btnExtrato.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.container, ExtratoFragment()) // O ID do container fica na sua MainActivity
                .addToBackStack(null)
                .commit()
        }

        // CLIQUES DE AÇÕES
        btnDeposito.setOnClickListener { abrirTelaAcao("Depósito") }
        btnRetirada.setOnClickListener { abrirTelaAcao("Retirada") }
        btnTransferir.setOnClickListener { abrirTelaAcao("Transferência") }

        // TOASTS DOS INVESTIMENTOS
        btnInvestirAcoes.setOnClickListener {
            Toast.makeText(context, "Abrindo Home Broker...", Toast.LENGTH_SHORT).show()
        }
        btnInvestirCripto.setOnClickListener {
            Toast.makeText(context, "Abrindo Exchange Cripto...", Toast.LENGTH_SHORT).show()
        }
    }

    // Função auxiliar para abrir a tela de ação sem repetir código
    private fun abrirTelaAcao(tipo: String) {
        val fragment = AcaoFragment()
        val bundle = Bundle()
        bundle.putString("TIPO_ACAO", tipo)
        fragment.arguments = bundle

        parentFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .addToBackStack(null)
            .commit()
    }
}
}