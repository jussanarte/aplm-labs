package ao.co.isptec.aplm.navigationapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import ao.co.isptec.aplm.navigationapp.R

val CourierPrime = FontFamily(
    Font(R.font.courier_prime_regular, FontWeight.Normal),
    Font(R.font.courier_prime_bold, FontWeight.Bold)
)

private val base = Typography()

val Typography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = CourierPrime),
    displayMedium = base.displayMedium.copy(fontFamily = CourierPrime),
    displaySmall = base.displaySmall.copy(fontFamily = CourierPrime),
    headlineLarge = base.headlineLarge.copy(fontFamily = CourierPrime),
    headlineMedium = base.headlineMedium.copy(fontFamily = CourierPrime),
    headlineSmall = base.headlineSmall.copy(fontFamily = CourierPrime),
    titleLarge = base.titleLarge.copy(fontFamily = CourierPrime),
    titleMedium = base.titleMedium.copy(fontFamily = CourierPrime),
    titleSmall = base.titleSmall.copy(fontFamily = CourierPrime),
    bodyLarge = base.bodyLarge.copy(fontFamily = CourierPrime),
    bodyMedium = base.bodyMedium.copy(fontFamily = CourierPrime),
    bodySmall = base.bodySmall.copy(fontFamily = CourierPrime),
    labelLarge = base.labelLarge.copy(fontFamily = CourierPrime),
    labelMedium = base.labelMedium.copy(fontFamily = CourierPrime),
    labelSmall = base.labelSmall.copy(fontFamily = CourierPrime)
)