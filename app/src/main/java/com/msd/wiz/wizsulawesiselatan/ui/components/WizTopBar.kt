package com.msd.wiz.wizsulawesiselatan.ui.components

import android.app.Activity
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizGoldAccent
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizOrangeAccent
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizPrimaryGreen
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizPrimaryGreenDark

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WizTopBar(
    title: String,
    subtitle: String = "WIZ Sulawesi Selatan",
    scrollBehavior: TopAppBarScrollBehavior? = null,
    onNotificationClick: () -> Unit = {}
) {
    val rawFraction = (scrollBehavior?.state?.collapsedFraction ?: 0f).coerceIn(0f, 1f)
    val smoothFraction = FastOutSlowInEasing.transform(rawFraction)

    val bgColor = MaterialTheme.colorScheme.background
    val onBgColor = MaterialTheme.colorScheme.onBackground
    val bgLuminance = bgColor.red * 0.299f + bgColor.green * 0.587f + bgColor.blue * 0.114f
    val targetEmerald = if (bgLuminance < 0.5f) WizPrimaryGreenDark else WizPrimaryGreen

    // Smooth continuous color transitions between canvas background and WIZ Emerald
    val animatedBarColor = lerp(bgColor, targetEmerald, smoothFraction)
    val animatedTitleColor = lerp(onBgColor, Color.White, smoothFraction)
    val animatedActionBg = lerp(
        MaterialTheme.colorScheme.surfaceContainerHigh,
        Color.White.copy(alpha = 0.18f),
        smoothFraction
    )
    val animatedActionIcon = lerp(MaterialTheme.colorScheme.onSurface, Color.White, smoothFraction)
    val animatedActionBorder = lerp(
        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f),
        Color.White.copy(alpha = 0.28f),
        smoothFraction
    )

    // Accurate status bar icon contrast driven purely by the ACTUAL top bar luminance
    // (fixes white-on-white when system is dark mode but app is set to Light Mode)
    val barLuminance = animatedBarColor.red * 0.299f +
            animatedBarColor.green * 0.587f +
            animatedBarColor.blue * 0.114f
    val useDarkStatusBarIcons = barLuminance >= 0.5f
    val view = LocalView.current
    if (!view.isInEditMode) {
        LaunchedEffect(useDarkStatusBarIcons) {
            val window = (view.context as? Activity)?.window ?: return@LaunchedEffect
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars =
                useDarkStatusBarIcons
        }
    }

    // Continuous smooth title size & subtitle collapse (zero abrupt jumps at 0.5f)
    val animatedTitleSize = lerp(26.sp, 19.sp, rawFraction)
    val animatedLetterSpacing = lerp((-0.4).sp, (-0.1).sp, rawFraction)
    val subtitleAlpha = (1f - rawFraction * 2.1f).coerceIn(0f, 1f)
    val subtitleHeight = lerp(24.dp, 0.dp, (rawFraction * 1.6f).coerceIn(0f, 1f))
    val subtitleTopPad = lerp(4.dp, 0.dp, (rawFraction * 1.6f).coerceIn(0f, 1f))

    Column(modifier = Modifier.fillMaxWidth()) {
        LargeTopAppBar(
            scrollBehavior = scrollBehavior,
            expandedHeight = 132.dp,
            collapsedHeight = 60.dp,
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = animatedBarColor,
                scrolledContainerColor = animatedBarColor,
                titleContentColor = animatedTitleColor,
                actionIconContentColor = animatedActionIcon
            ),
            title = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 12.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    AnimatedContent(
                        targetState = title,
                        transitionSpec = {
                            (slideInVertically(animationSpec = tween(240, easing = FastOutSlowInEasing)) { it / 3 } +
                                    fadeIn(animationSpec = tween(240))) togetherWith
                                    (slideOutVertically(animationSpec = tween(160, easing = FastOutSlowInEasing)) { -it / 3 } +
                                            fadeOut(animationSpec = tween(160)))
                        },
                        label = "OneUiTopBarTitle"
                    ) { targetTitle ->
                        Text(
                            text = targetTitle,
                            fontWeight = FontWeight.Bold,
                            fontSize = animatedTitleSize,
                            letterSpacing = animatedLetterSpacing,
                            color = animatedTitleColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    // Subtitle fades & folds smoothly instead of popping out at 0.5f
                    Row(
                        modifier = Modifier
                            .padding(top = subtitleTopPad)
                            .height(subtitleHeight)
                            .graphicsLayer {
                                alpha = subtitleAlpha
                                translationY = -rawFraction * 14f
                            },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = lerp(MaterialTheme.colorScheme.primary, WizOrangeAccent, smoothFraction),
                            modifier = Modifier.size(20.dp)
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "W",
                                    style = TextStyle(
                                        fontWeight = FontWeight.Black,
                                        fontSize = 11.sp,
                                        lineHeight = 11.sp,
                                        textAlign = TextAlign.Center,
                                        color = Color.White,
                                        platformStyle = PlatformTextStyle(includeFontPadding = false)
                                    )
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontSize = 12.sp,
                                lineHeight = 14.sp,
                                platformStyle = PlatformTextStyle(includeFontPadding = false)
                            ),
                            color = lerp(
                                MaterialTheme.colorScheme.onSurfaceVariant,
                                Color.White.copy(alpha = 0.85f),
                                smoothFraction
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = lerp(
                                MaterialTheme.colorScheme.primaryContainer,
                                Color.White.copy(alpha = 0.16f),
                                smoothFraction
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Verified,
                                    contentDescription = "Amil Verified",
                                    tint = lerp(MaterialTheme.colorScheme.primary, WizGoldAccent, smoothFraction),
                                    modifier = Modifier.size(12.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "Sulsel",
                                    style = TextStyle(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp,
                                        lineHeight = 10.sp,
                                        color = lerp(
                                            MaterialTheme.colorScheme.onPrimaryContainer,
                                            Color.White,
                                            smoothFraction
                                        ),
                                        platformStyle = PlatformTextStyle(includeFontPadding = false)
                                    )
                                )
                            }
                        }
                    }
                }
            },
            actions = {
                Surface(
                    shape = CircleShape,
                    color = animatedActionBg,
                    border = BorderStroke(width = 0.5.dp, color = animatedActionBorder),
                    modifier = Modifier
                        .padding(end = 12.dp)
                        .size(40.dp)
                ) {
                    IconButton(onClick = onNotificationClick) {
                        BadgedBox(
                            badge = {
                                Badge(
                                    containerColor = WizOrangeAccent,
                                    contentColor = Color.White
                                ) {
                                    Text("3", fontWeight = FontWeight.Bold, fontSize = 9.sp)
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Notifications,
                                contentDescription = "Notifikasi",
                                tint = animatedActionIcon,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        )

        // Subtle divider fades in cleanly when bar finishes turning emerald
        HorizontalDivider(
            modifier = Modifier.alpha(((rawFraction - 0.7f) / 0.3f).coerceIn(0f, 1f)),
            thickness = 0.6.dp,
            color = Color.White.copy(alpha = 0.16f)
        )
    }
}
