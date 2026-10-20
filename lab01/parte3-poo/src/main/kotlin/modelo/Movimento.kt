package com.jussanarte.modelo

data class Movimento(
    val montante: Long,
    val data: Int,
    val periodicidade: Int,
    val tipo: TipoMovimento,
    val descricao: String
) {
    fun valorComSinal(): Long {
        if (tipo == TipoMovimento.RECEITA) {
            return montante
        }
        return -montante
    }
}