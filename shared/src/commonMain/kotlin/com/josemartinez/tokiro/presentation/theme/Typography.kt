package com.josemartinez.tokiro.presentation.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font
import tokiro.shared.generated.resources.Res
import tokiro.shared.generated.resources.Manrope_Regular
import tokiro.shared.generated.resources.Manrope_Medium
import tokiro.shared.generated.resources.Manrope_SemiBold
import tokiro.shared.generated.resources.Manrope_Bold

@Composable
fun TokiroTypography(): Typography {

    val manrope = FontFamily(
        Font(Res.font.Manrope_Regular, FontWeight.Normal),
        Font(Res.font.Manrope_Medium, FontWeight.Medium),
        Font(Res.font.Manrope_SemiBold, FontWeight.SemiBold),
        Font(Res.font.Manrope_Bold, FontWeight.Bold)
    )

    val defaultTypography = Typography()

    return with(defaultTypography) {
        copy(
            displayLarge = displayLarge.copy(fontFamily = manrope),
            displayMedium = displayMedium.copy(fontFamily = manrope),
            displaySmall = displaySmall.copy(fontFamily = manrope),

            headlineLarge = headlineLarge.copy(fontFamily = manrope, fontWeight = FontWeight.Bold),
            headlineMedium = headlineMedium.copy(fontFamily = manrope, fontWeight = FontWeight.Bold),
            headlineSmall = headlineSmall.copy(fontFamily = manrope, fontWeight = FontWeight.SemiBold),

            titleLarge = titleLarge.copy(fontFamily = manrope, fontWeight = FontWeight.SemiBold),
            titleMedium = titleMedium.copy(fontFamily = manrope, fontWeight = FontWeight.SemiBold),
            titleSmall = titleSmall.copy(fontFamily = manrope, fontWeight = FontWeight.Medium),

            bodyLarge = bodyLarge.copy(fontFamily = manrope),
            bodyMedium = bodyMedium.copy(fontFamily = manrope),
            bodySmall = bodySmall.copy(fontFamily = manrope),

            labelLarge = labelLarge.copy(fontFamily = manrope),
            labelMedium = labelMedium.copy(fontFamily = manrope),
            labelSmall = labelSmall.copy(fontFamily = manrope)
        )
    }
}