package com.jussanarte.modelo

import com.jussanarte.dominio.Orcamento
import com.jussanarte.seguranca.Seguranca
import java.time.LocalDateTime
import java.util.UUID

class Utilizador(val email: String, private val passwordHash: String) {
    val orcamento = Orcamento()
    private val sessoes = ArrayList<Sessao>()

    fun passwordCorresponde(password: String): Boolean {
        return Seguranca.hash(password) == passwordHash
    }

    fun abrirSessao(): Sessao {
        val token = Seguranca.hash(UUID.randomUUID().toString())
        val sessao = Sessao(token, LocalDateTime.now())
        sessoes.add(sessao)
        return sessao
    }

    fun getSessoes(): List<Sessao> {
        return sessoes.toList()
    }
}