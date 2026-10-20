package com.jussanarte

import com.jussanarte.cli.Consola
import com.jussanarte.servico.RepositorioEmMemoria
import com.jussanarte.servico.ServicoAutenticacao

fun main() {
    val repositorio = RepositorioEmMemoria()
    val autenticacao = ServicoAutenticacao(repositorio)
    val consola = Consola(autenticacao)
    consola.executar()
}