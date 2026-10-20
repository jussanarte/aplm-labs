package com.jussanarte.cli

import com.jussanarte.dominio.Orcamento
import com.jussanarte.modelo.TipoMovimento
import com.jussanarte.modelo.Utilizador
import com.jussanarte.servico.ServicoAutenticacao

class Consola(private val autenticacao: ServicoAutenticacao) {
    private var utilizador: Utilizador? = null

    fun executar() {
        while (true) {
            val linha = readlnOrNull()
            if (linha == null) {
                break
            }
            val texto = linha.trim()
            if (texto.isEmpty()) {
                continue
            }
            if (texto == "quit") {
                break
            }
            val saida = processar(texto)
            if (saida != null) {
                println(saida)
            }
        }
    }

    fun processar(linha: String): String? {
        val partes = linha.split(Regex("\\s+"))
        val comando = partes[0].lowercase()
        val args = partes.drop(1)
        try {
            if (comando == "u") {
                return iniciarSessao(args)
            }
            return executarComSessao(comando, args)
        } catch (e: IllegalArgumentException) {
            return "[ERRO] ${e.message}"
        }
    }

    private fun iniciarSessao(args: List<String>): String {
        if (args.size != 2) {
            throw IllegalArgumentException("uso 'u email password'")
        }
        val email = args[0]
        val password = args[1]
        val novo = !autenticacao.existe(email)
        utilizador = autenticacao.iniciarSessao(email, password)
        if (novo) {
            return "Sessao iniciada ($email, novo utilizador criado)"
        }
        return "Sessao iniciada ($email)"
    }

    private fun executarComSessao(comando: String, args: List<String>): String? {
        val atual = utilizador
        if (atual == null) {
            return "[ERRO] inicie sessao com 'u email password'"
        }
        val orcamento = atual.orcamento
        return when (comando) {
            "i" -> inserir(orcamento, args)
            "l" -> listar(orcamento, args)
            "r" -> remover(orcamento, args)
            "b" -> balanco(orcamento, args)
            "m" -> definirMinimo(orcamento, args)
            "v" -> verificar(orcamento)
            "w" -> comportavel(orcamento, args)
            "exit" -> terminarSessao(atual)
            else -> "[ERRO] comando desconhecido '$comando'"
        }
    }

    private fun inserir(orcamento: Orcamento, args: List<String>): String? {
        if (args.size < 5) {
            throw IllegalArgumentException("uso 'i montante data periodicidade r|d descricao'")
        }
        val montante = lerLong(args[0], "montante invalido")
        val data = lerInt(args[1], "data invalida")
        val periodicidade = lerInt(args[2], "periodicidade invalida")
        val tipo = lerTipo(args[3])
        val descricao = args.drop(4).joinToString(" ")
        orcamento.inserir(montante, data, periodicidade, tipo, descricao)
        return null
    }

    private fun listar(orcamento: Orcamento, args: List<String>): String? {
        if (args.size != 1) {
            throw IllegalArgumentException("uso 'l data'")
        }
        val movimentos = orcamento.listar(lerInt(args[0], "data invalida"))
        if (movimentos.isEmpty()) {
            return null
        }
        val linhas = ArrayList<String>()
        for (i in movimentos.indices) {
            val m = movimentos[i]
            linhas.add("$i ${m.montante} ${m.tipo.simbolo} ${m.descricao}")
        }
        return linhas.joinToString("\n")
    }

    private fun remover(orcamento: Orcamento, args: List<String>): String? {
        if (args.size != 2) {
            throw IllegalArgumentException("uso 'r data indice'")
        }
        orcamento.remover(lerInt(args[0], "data invalida"), lerInt(args[1], "indice invalido"))
        return null
    }

    private fun balanco(orcamento: Orcamento, args: List<String>): String {
        if (args.size != 1) {
            throw IllegalArgumentException("uso 'b data'")
        }
        return orcamento.balanco(lerInt(args[0], "data invalida")).toString()
    }

    private fun definirMinimo(orcamento: Orcamento, args: List<String>): String? {
        if (args.size != 1) {
            throw IllegalArgumentException("uso 'm valor'")
        }
        orcamento.valorMinimo = lerLong(args[0], "valor invalido")
        return null
    }

    private fun verificar(orcamento: Orcamento): String {
        if (orcamento.isValido()) {
            return "Valido"
        }
        return "Invalido"
    }

    private fun comportavel(orcamento: Orcamento, args: List<String>): String {
        if (args.size != 2) {
            throw IllegalArgumentException("uso 'w data valor'")
        }
        val data = orcamento.primeiraDataComportavel(lerInt(args[0], "data invalida"), lerLong(args[1], "valor invalido"))
        if (data == null) {
            return "Incomportavel"
        }
        return data.toString()
    }

    private fun terminarSessao(atual: Utilizador): String {
        utilizador = null
        return "Sessao terminada (${atual.email})"
    }

    private fun lerInt(texto: String, erro: String): Int {
        val valor = texto.toIntOrNull()
        if (valor == null) {
            throw IllegalArgumentException(erro)
        }
        return valor
    }

    private fun lerLong(texto: String, erro: String): Long {
        val valor = texto.toLongOrNull()
        if (valor == null) {
            throw IllegalArgumentException(erro)
        }
        return valor
    }

    private fun lerTipo(texto: String): TipoMovimento {
        for (tipo in TipoMovimento.values()) {
            if (tipo.simbolo.toString() == texto) {
                return tipo
            }
        }
        throw IllegalArgumentException("tipo deve ser r ou d")
    }
}