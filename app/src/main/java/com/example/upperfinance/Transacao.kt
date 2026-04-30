package com.example.upperfinance

// Entidade representando os dados de uma transação
data class Transacao(
    val id: Int,
    val descricao: String,
    val valor: Double,
    val categoria: String
)