package ao.co.isptec.aplm.helloandroid

data class PalavraBundle(val palavras: List<String>) {
    val contar: Int = palavras.size
    val comprimentoMedio: Double =
        if (palavras.isEmpty()) 0.0 else palavras.map { it.length }.average()
    val palavraMaisLonga: String =
        palavras.maxByOrNull { it.length } ?: "Não disponível."
}

// 2.3: função de nível superior (fora de qualquer classe)
fun gerarResumo(bundle: PalavraBundle, limite: Int = 4): String {
    val palavrasLongas = bundle.palavras.filter { it.length > limite }
    return "Palavras: ${bundle.contar}\n" +
            "Comprimento médio: ${"%.2f".format(bundle.comprimentoMedio)}\n" +
            "Palavra mais longa: ${bundle.palavraMaisLonga}\n" +
            "Palavras com mais de $limite letras: ${palavrasLongas.joinToString()}"
}