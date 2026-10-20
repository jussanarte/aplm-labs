package com.jussanarte.servico

import com.jussanarte.modelo.Utilizador
import com.jussanarte.seguranca.Seguranca

interface RepositorioUtilizadores {
    fun procurar(email: String): Utilizador?
    fun guardar(utilizador: Utilizador)
}

class RepositorioEmMemoria : RepositorioUtilizadores {
    private val utilizadores = HashMap<String, Utilizador>()

    override fun procurar(email: String): Utilizador? {
        return utilizadores[email]
    }

    override fun guardar(utilizador: Utilizador) {
        utilizadores[utilizador.email] = utilizador
    }
}

class ServicoAutenticacao(private val repositorio: RepositorioUtilizadores) {

    fun existe(email: String): Boolean {
        return repositorio.procurar(email) != null
    }

    fun iniciarSessao(email: String, password: String): Utilizador {
        var utilizador = repositorio.procurar(email)
        if (utilizador == null) {
            utilizador = Utilizador(email, Seguranca.hash(password))
            repositorio.guardar(utilizador)
        } else if (!utilizador.passwordCorresponde(password)) {
            throw IllegalArgumentException("password incorreta")
        }
        utilizador.abrirSessao()
        return utilizador
    }
}