package com.zhiroke.jetwallet.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import com.zhiroke.core.theme.demensions.dp_12
import com.zhiroke.core.theme.demensions.dp_16
import com.zhiroke.core.theme.demensions.dp_24
import com.zhiroke.core.theme.demensions.dp_4
import com.zhiroke.core.theme.demensions.dp_8

val replyShapes =
    Shapes(
        extraSmall = RoundedCornerShape(dp_4),
        small = RoundedCornerShape(dp_8),
        medium = RoundedCornerShape(dp_12),
        large = RoundedCornerShape(dp_16),
        extraLarge = RoundedCornerShape(dp_24),
    )
