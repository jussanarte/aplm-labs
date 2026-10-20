package com.jussanarte.seguranca

import java.security.MessageDigest

object Seguranca {

    fun hash(texto: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val bytes = digest.digest(texto.toByteArray())
        var resultado = ""
        for (b in bytes) {
            resultado += "%02x".format(b)
        }
        return resultado
    }
}