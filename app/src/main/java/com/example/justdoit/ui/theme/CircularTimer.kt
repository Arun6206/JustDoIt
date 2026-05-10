package com.example.justdoit.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.justdoit.ui.theme.FreshGreen

@Composable
fun CircularTimer(
    totalSeconds: Int,
    remainingSeconds: Int
) {

    val progress = remainingSeconds.toFloat() / totalSeconds.toFloat()

    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(500)
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(220.dp)
    ) {

        Canvas(modifier = Modifier.fillMaxSize()) {

            drawArc(
                color = Color.DarkGray,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(18f, cap = StrokeCap.Round)
            )

            drawArc(
                color = FreshGreen,
                startAngle = -90f,
                sweepAngle = 360 * animatedProgress,
                useCenter = false,
                style = Stroke(18f, cap = StrokeCap.Round)
            )
        }

        Text(
            text = formatTime(remainingSeconds),
            style = MaterialTheme.typography.headlineMedium
        )
    }
}