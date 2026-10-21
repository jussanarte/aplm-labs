package com.jussanarte

import kotlin.system.exitProcess

data class Movimento(
    val montante: Long,
    val data: Int,
    val periodicidade: Int,
    val tipo: Char,
    val descricao: String,
)

val movimentos: List<MutableList<Movimento>> = List(1000) { mutableListOf() }
var valorMinimo: Long = 0

fun saldosPorData(): LongArray {
    val saldos = LongArray(1000)
    var acumulado = 0L
    for (d in 0..999) {
        for (m in movimentos[d]) {
            acumulado += if (m.tipo == 'r') m.montante else -m.montante
        }
        saldos[d] = acumulado
    }
    return saldos
}

fun main() {
    while (true){
        val cmd = readlnOrNull() ?: break
        val comando = cmd.substringBefore(' ').lowercase()
        val argumentos = cmd.substringAfter(' ', "")

        val saida: String? = when (comando) {
            "i" -> inserir(argumentos)
            "l" -> listar(argumentos)
            "r" -> remover(argumentos)
            "b" -> balanco(argumentos)
            "m" -> definirMinimo(argumentos)
            "v" -> verificar()
            "w" -> comportavel(argumentos)
            "quit" -> exitProcess(0)
            else -> "[ERRO] comando desconhecido '$comando'"
        }
        if (saida != null) println(saida)
    }
}

fun inserir(argumentos: String): String? {
    val p = argumentos.trim().split(Regex("\\s+"), limit = 5)
    if (p.size != 5) return "[ERRO]: uso 'i montante data periodicidade r|d descricao'"
    val montante = p[0].toLongOrNull() ?: return "[ERRO]: montante invalido"
    val data = p[1].toIntOrNull()  ?: return "[ERRO]: data invalida"
    val periodicidade = p[2].toIntOrNull() ?: return "[ERRO]: periodicidade invalida"
    val tipo = p[3]
    val descricao = p[4]
    if (data !in 0..999) return "[ERRO]: data fora de 0..999"
    if (periodicidade < 0)  return "[ERRO]: periodicidade negativa"
    if (tipo != "r" && tipo != "d")  return "[ERRO]: tipo deve ser r ou d"
    if (descricao.length > 60)  return "[ERRO]: descricao com mais de 60 caracteres"
    val datas = mutableListOf<Int>()
    var d = data
    while (true) {
        datas.add(d)
        if (periodicidade == 0 || d + periodicidade > 999)
            break

        d += periodicidade
    }

    for (x in datas) {
        if (movimentos[x].size >= 100) return "[ERRO]: maximo de 100 movimentos por data"
    }

    for (x in datas) {
        movimentos[x].add(
            Movimento(montante, x, periodicidade, tipo[0], descricao)
        )
    }
    return null
}

fun listar(argumentos: String): String? {
    val data = argumentos.trim().toIntOrNull() ?: return "[ERRO]: data invalida"

    if (data !in 0..999) return "[ERRO]: data fora de 0..999"

    val linhas = movimentos[data].mapIndexed { indice, m ->
        "$indice ${m.montante} ${m.tipo} ${m.descricao}"
    }

    return if (linhas.isEmpty()) null else linhas.joinToString("\n")
}

fun remover(argumentos: String): String? {
    val p = argumentos.trim().split(Regex("\\s+"))
    if (p.size != 2) return "[ERRO]: uso 'r data indice'"
    val data = p[0].toIntOrNull() ?: return "[ERRO]: data invalida"
    val indice = p[1].toIntOrNull()
    if (data !in 0..999) return "[ERRO]: data fora de 0..999"
    if (indice == null || indice !in movimentos[data].indices) return "[ERRO]: indice inexistente"
    movimentos[data].removeAt(indice)
    return null
}

fun balanco(argumentos: String): String? {
    val data = argumentos.trim().toIntOrNull() ?: return "[ERRO]: data invalida"
    if (data !in 0..999) return "[ERRO]: data fora de 0..999"
    return saldosPorData()[data].toString()
}

fun definirMinimo(argumentos: String): String? {
    valorMinimo = argumentos.trim().toLongOrNull() ?: return "[ERRO]: valor invalido"
    return null
}

fun verificar(): String = if (saldosPorData().all { it >= valorMinimo }) "Valido" else "Invalido"

fun comportavel(argumentos: String): String? {
    val p = argumentos.trim().split(Regex("\\s+"))
    if (p.size != 2) return "[ERRO]: uso 'w data valor'"
    val inicio = p[0].toIntOrNull() ?: return "[ERRO]: data invalida"
    val despesa = p[1].toLongOrNull() ?: return "[ERRO]: valor invalido"
    if (inicio !in 0..999) return "[ERRO]: data fora de 0..999"

    val saldos = saldosPorData()
    for (d in inicio..999) {
        // se alguma data antes de d já está abaixo do mínimo, nenhuma data serve
        if ((0 until d).any { saldos[it] < valorMinimo }) break

        // o menor saldo de d até 999, depois de gastar 'despesa', ainda cumpre o mínimo?
        val menorSaldo = saldos.slice(d..999).min()
        if (menorSaldo - despesa >= valorMinimo) return d.toString()
    }
    return "Incomportavel"
}

fun main() {
    while (true) {
        val cmd = readlnOrNull() ?: break

        val comando = cmd.substringBefore(' ')
        val argumentos = cmd.substringAfter(' ', "")

        val saida: String? = when (comando) {
            "i" -> inserir(argumentos)
            "l" -> listar(argumentos)
            "r" -> remover(argumentos)
            "b" -> balanco(argumentos)
            "m" -> definirMinimo(argumentos)
            "v" -> verificar()
            "w" -> comportavel(argumentos)
            else -> "Erro: comando desconhecido '$comando'"
        }
        if (saida != null) println(saida)
    }
}

fun inserir(argumentos: String): String? {
    println("Comando: i")
    return null
}

fun listar(argumentos: String): String? {
    println("Comando: l")
    return null
}

fun remover(argumentos: String): String? {
    println("Comando: r")
    return null
}

fun balanco(argumentos: String): String? {
    println("Comando: b")
    return null
}
fun definirMinimo(argumentos: String): String? {
    println("Comando: m")
    return null
}
fun verificar(): String? {
    println("Comando: v")
    return null
}
fun comportavel(argumentos: String): String? {
    println("Comando: w")
    return null
}