package ao.co.isptec.aplm.helloandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ao.co.isptec.aplm.helloandroid.ui.theme.HelloAndroidTheme
import ao.co.isptec.aplm.helloandroid.ui.theme.TextPink

class DisplayMessageActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val mensagem = intent.getStringExtra("EXTRA_MESSAGE") ?: ""

        // 2.1: val (imutável), var (mutável), split e when
        val palavras = mensagem.split(" ").filter { it.isNotBlank() }
        var limite = 4
        val total = palavras.size

        val situacao = when {
            total == 0 -> "Nenhuma palavra encontrada!"
            total == 1 -> "Apenas uma palavra!"
            else -> "Foram digitadas $total palavras."
        }

        // 2.4: usar a classe e a função
        val bundle = PalavraBundle(palavras)
        val resumo = situacao + "\n\n" + gerarResumo(bundle, limite)

        setContent {
            HelloAndroidTheme {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize().padding(24.dp)
                ) {
                    Text(
                        text = resumo,
                        fontSize = 20.sp,
                        color = TextPink,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}