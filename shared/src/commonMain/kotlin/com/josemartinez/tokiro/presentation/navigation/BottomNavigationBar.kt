
package com.josemartinez.tokiro.presentation.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.josemartinez.tokiro.presentation.theme.Dimensions
import com.josemartinez.tokiro.presentation.theme.TokiroRed
import com.josemartinez.tokiro.presentation.theme.TokiroWhite
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import androidx.compose.foundation.layout.padding

@Composable
fun BottomNavigationBar(
    currentRoute: String,
    onNavigate: (NavigationScreen) -> Unit
) {
    NavigationBar(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surface)
            .padding(
                top = Dimensions.navigationBarTopPadding,
                bottom = Dimensions.navigationBarBottomPadding
            ),
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = Dimensions.navigationBarElevation
    ) {
        NavigationScreen.entries.forEach { screen ->

            val selected = currentRoute == screen.route

            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (!selected) {
                        onNavigate(screen)
                    }
                },
                icon = {
                    Box(
                        modifier = Modifier
                            .size(Dimensions.navigationIconContainerSize)
                            .then(
                                if (selected) {
                                    Modifier.offset(
                                        y = -Dimensions.navigationIconLift
                                    )
                                } else {
                                    Modifier
                                }
                            )
                            .background(
                                color = if (selected) {
                                    TokiroRed
                                } else {
                                    Color.Transparent
                                },
                                shape = RoundedCornerShape(
                                    Dimensions.navigationIconCornerRadius
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(screen.iconRes),
                            contentDescription = null,
                            modifier = Modifier.size(
                                Dimensions.navigationIconSize
                            )
                        )
                    }
                },
                label = {
                    Text(
                        text = stringResource(screen.titleRes),
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = TokiroWhite,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}
