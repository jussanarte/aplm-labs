package ao.co.isptec.aplm.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ao.co.isptec.aplm.calculator.ui.theme.CalculatorTheme
import ao.co.isptec.aplm.calculator.ui.theme.labFieldColors

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CalculatorScreen()
                }
            }
        }
    }
}

fun calculate(a: String, b: String, op: String?): String {
    if (op == null) return ""
    val x = a.replace(',', '.').toDoubleOrNull()
    val y = b.replace(',', '.').toDoubleOrNull()
    if (x == null || y == null) return "Enter both values"
    if (op == "÷" && y == 0.0) return "Cannot divide by zero"
    val r = when (op) {
        "+" -> x + y
        "-" -> x - y
        "×" -> x * y
        else -> x / y
    }
    return if (r % 1.0 == 0.0 && kotlin.math.abs(r) < 1e15) r.toLong().toString() else r.toString()
}

@Composable
fun CalculatorScreen() {
    var a by rememberSaveable() { mutableStateOf("") }
    var b by rememberSaveable() { mutableStateOf("") }
    var operation by rememberSaveable() { mutableStateOf<String?>(null) }
    val result = calculate(a, b, operation)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(24.dp))
        Text("Simple Calculator", fontSize = 28.sp)
        Spacer(Modifier.height(24.dp))

        TextField(
            value = a,
            onValueChange = { a = it },
            label = { Text("Value A") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            shape = RoundedCornerShape(8.dp),
            colors = labFieldColors(),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        TextField(
            value = b,
            onValueChange = { b = it },
            label = { Text("Value B") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            shape = RoundedCornerShape(8.dp),
            colors = labFieldColors(),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listOf("+", "-", "×", "÷").forEach { op ->
                Button(
                    onClick = { operation = op },
                    shape = CircleShape,
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier.size(72.dp)
                ) {
                    Text(op, fontSize = 24.sp)
                }
            }
        }
        Spacer(Modifier.height(16.dp))

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Result: $result", modifier = Modifier.padding(16.dp))
        }
    }
}