package com.example

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.singleWindowApplication

fun main() = singleWindowApplication(
    title = "Draggable Circle - Kotlin Multiplatform"
) {
    DraggableCircleApp()
}

@Composable
fun DraggableCircleApp() {
    var position by remember { mutableStateOf(Offset(160f, 200f)) }
    var isDragging by remember { mutableStateOf(false) }

    val shadowElevation by animateDpAsState(
        targetValue = if (isDragging) 20.dp else 8.dp,
        label = "shadow"
    )

    val circleColor = if (isDragging) Color(0xFFFF5722) else Color(0xFFFF9800)

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text(
            text = "Kotlin Multiplatform - Draggable Circle",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = "Drag the circle with your mouse",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
            modifier = Modifier.fillMaxWidth().weight(1f),
            shape = MaterialTheme.shapes.medium,
            color = Color(0xFFF5F5F5),
            tonalElevation = 1.dp
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .offset(
                            x = (position.x - 40).dp,
                            y = (position.y - 40).dp
                        )
                        .size(80.dp)
                        .shadow(shadowElevation, CircleShape)
                        .background(circleColor, CircleShape)
                        .pointerInput(Unit) {
                            detectDragGestures(
                                onDragStart = { isDragging = true },
                                onDragEnd = { isDragging = false },
                                onDragCancel = { isDragging = false },
                                onDrag = { change, dragAmount ->
                                    change.consume()
                                    position = Offset(
                                        position.x + dragAmount.x,
                                        position.y + dragAmount.y
                                    )
                                }
                            )
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (isDragging) "..." else "Drag",
                        color = Color.White
                    )
                }
            }
        }
    }
}