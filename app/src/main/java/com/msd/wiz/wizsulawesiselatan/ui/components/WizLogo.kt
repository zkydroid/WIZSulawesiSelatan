package com.msd.wiz.wizsulawesiselatan.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.msd.wiz.wizsulawesiselatan.R

@Composable
fun WizLogo(
    modifier: Modifier = Modifier,
    size: Dp = 80.dp,
    showSubtitle: Boolean = true,
    subtitleColor: Color = MaterialTheme.colorScheme.onBackground
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.wiz_logo),
            contentDescription = "Logo WIZ Resmi",
            contentScale = ContentScale.Fit,
            modifier = Modifier.height(size)
        )
    }
}
