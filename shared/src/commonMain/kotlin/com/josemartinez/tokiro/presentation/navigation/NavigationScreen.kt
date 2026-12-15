package com.josemartinez.tokiro.presentation.navigation

import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import tokiro.shared.generated.resources.*

enum class NavigationScreen(
    val route: String,
    val titleRes: StringResource,
    val iconRes: DrawableResource
) {
    SCHEDULE(
        "schedule",
        Res.string.nav_schedule,
        Res.drawable.ic_schedule
    ),
    CALENDAR(
        "calendar",
        Res.string.nav_calendar,
        Res.drawable.ic_calendar
    ),
    CATEGORIES(
        "categories",
        Res.string.nav_categories,
        Res.drawable.ic_categories
    ),
    SETTINGS(
        "settings",
        Res.string.nav_settings,
        Res.drawable.ic_settings
    )
}