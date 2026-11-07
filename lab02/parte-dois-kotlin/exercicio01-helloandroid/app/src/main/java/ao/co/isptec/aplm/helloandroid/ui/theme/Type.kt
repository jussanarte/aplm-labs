package ao.co.isptec.aplm.helloandroid.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import ao.co.isptec.aplm.helloandroid.R

val CourierPrime = FontFamily(
    Font(R.font.courier_prime_regular, FontWeight.Normal),
    Font(R.font.courier_prime_bold, FontWeight.Bold)
)

private val Base = Typography()

val Typography = Typography(
    bodyLarge = Base.bodyLarge.copy(fontFamily = CourierPrime),
    bodyMedium = Base.bodyMedium.copy(fontFamily = CourierPrime),
    bodySmall = Base.bodySmall.copy(fontFamily = CourierPrime),
    labelLarge = Base.labelLarge.copy(fontFamily = CourierPrime, fontWeight = FontWeight.Bold)
)