package com.josemartinez.tokiro.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import com.josemartinez.tokiro.presentation.theme.Dimensions
import com.josemartinez.tokiro.presentation.theme.TokiroRed
import com.josemartinez.tokiro.presentation.theme.TokiroWhite
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import tokiro.shared.generated.resources.Res
import tokiro.shared.generated.resources.app_logo
import tokiro.shared.generated.resources.app_logo_dot
import tokiro.shared.generated.resources.tokiro_symbol
import tokiro.shared.generated.resources.tokiro_icon

@Composable
fun TokiroLogo(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(Res.drawable.tokiro_symbol),
            contentDescription = null,
            modifier = Modifier.size(Dimensions.logoSize)
        )

        Spacer(modifier = Modifier.width(Dimensions.logoSpacing))

        Text(
            text = stringResource(Res.string.app_logo),
            color = TokiroWhite,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = stringResource(Res.string.app_logo_dot),
            color = TokiroRed,
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

@Composable
fun TokiroAppIcon(): Painter {
    return painterResource(Res.drawable.tokiro_icon)
}