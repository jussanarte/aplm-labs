package com.jussanarte.dominio

import com.jussanarte.modelo.Movimento
import com.jussanarte.modelo.TipoMovimento

private const val DATA_MAXIMA = 999
private const val MAX_MOVIMENTOS_POR_DATA = 100
private const val MAX_DESCRICAO = 60

class Orcamento {
    var valorMinimo: Long = 0

    private val movimentosPorData = ArrayList<MutableList<Movimento>>()

    init {
        for (d in 0..DATA_MAXIMA) {
            movimentosPorData.add(ArrayList())
        }
    }

    fun inserir(montante: Long, data: Int, periodicidade: Int, tipo: TipoMovimento, descricao: String) {
        validarData(data)
        if (periodicidade < 0) {
            throw IllegalArgumentException("periodicidade negativa")
        }
        if (descricao.length > MAX_DESCRICAO) {
            throw IllegalArgumentException("descricao com mais de $MAX_DESCRICAO caracteres")
        }

        // 1.º calcular todas as datas
        val datas = ArrayList<Int>()
        var d = data
        datas.add(d)
        if (periodicidade > 0) {
            while (periodicidade <= DATA_MAXIMA - d) {
                d += periodicidade
                datas.add(d)
            }
        }

        // 2.º verificar o limite antes de inserir
        for (x in datas) {
            if (movimentosPorData[x].size >= MAX_MOVIMENTOS_POR_DATA) {
                throw IllegalArgumentException("maximo de $MAX_MOVIMENTOS_POR_DATA movimentos por data")
            }
        }

        // 3.º inserir
        for (x in datas) {
            movimentosPorData[x].add(Movimento(montante, x, periodicidade, tipo, descricao))
        }
    }

    fun listar(data: Int): List<Movimento> {
        validarData(data)
        return movimentosPorData[data].toList()
    }

    fun remover(data: Int, indice: Int) {
        validarData(data)
        if (indice < 0 || indice >= movimentosPorData[data].size) {
            throw IllegalArgumentException("indice inexistente")
        }
        movimentosPorData[data].removeAt(indice)
    }

    fun balanco(data: Int): Long {
        validarData(data)
        return saldosPorData()[data]
    }

    fun isValido(): Boolean {
        val saldos = saldosPorData()
        for (saldo in saldos) {
            if (saldo < valorMinimo) {
                return false
            }
        }
        return true
    }

    // devolve a primeira data em que a despesa cabe, ou null se nenhuma servir
    fun primeiraDataComportavel(inicio: Int, despesa: Long): Int? {
        validarData(inicio)
        val saldos = saldosPorData()

        for (d in inicio..DATA_MAXIMA) {
            // se alguma data antes de d já está abaixo do mínimo, nenhuma data serve
            for (anterior in 0 until d) {
                if (saldos[anterior] < valorMinimo) {
                    return null
                }
            }
            // o menor saldo de d até 999
            var menorSaldo = saldos[d]
            for (x in d..DATA_MAXIMA) {
                if (saldos[x] < menorSaldo) {
                    menorSaldo = saldos[x]
                }
            }
            if (menorSaldo - despesa >= valorMinimo) {
                return d
            }
        }
        return null
    }

    private fun saldosPorData(): LongArray {
        val saldos = LongArray(DATA_MAXIMA + 1)
        var acumulado = 0L
        for (d in 0..DATA_MAXIMA) {
            for (m in movimentosPorData[d]) {
                acumulado += m.valorComSinal()
            }
            saldos[d] = acumulado
        }
        return saldos
    }

    private fun validarData(data: Int) {
        if (data < 0 || data > DATA_MAXIMA) {
            throw IllegalArgumentException("data fora de 0..$DATA_MAXIMA")
        }
    }
}