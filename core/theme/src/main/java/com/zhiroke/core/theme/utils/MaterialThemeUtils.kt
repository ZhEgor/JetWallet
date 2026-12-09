package com.zhiroke.core.theme.utils

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable

val MaterialColor: ColorScheme
    @Composable get() = MaterialTheme.colorScheme
val MaterialTypography: Typography
    @Composable get() = MaterialTheme.typography
val MaterialShapes: Shapes
    @Composable get() = MaterialTheme.shapes
