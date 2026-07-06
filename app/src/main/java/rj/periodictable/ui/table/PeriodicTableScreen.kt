package rj.periodictable.ui.table

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material3.*
import rj.periodictable.data.Element
import rj.periodictable.data.elementsList
import rj.periodictable.ui.theme.categoryColor

@Composable
fun PeriodicTableScreen(
    onElementClick: (Int) -> Unit,
    onBack: () -> Unit,
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }
    val textMeasurer = rememberTextMeasurer()

    ScreenScaffold(timeText = { TimeText() }) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            BoxWithConstraints {
                val cellDp = (maxWidth - 1.dp * 17) / 18
                val cellPx = with(LocalDensity.current) { cellDp.toPx() }
                val gapPx = with(LocalDensity.current) { 1.dp.toPx() }
                val gridW = cellDp * 18 + 1.dp * 17
                val gridH = cellDp * 10 + 1.dp * 9

                Canvas(
                    modifier = Modifier
                        .size(gridW, gridH)
                        .graphicsLayer(
                            scaleX = scale,
                            scaleY = scale,
                            translationX = offsetX,
                            translationY = offsetY,
                        )
                        .pointerInput(Unit) {
                            detectTransformGestures { _, pan, zoom, _ ->
                                scale = (scale * zoom).coerceIn(0.8f, 4f)
                                offsetX += pan.x
                                offsetY += pan.y
                            }
                        },
                ) {
                    val step = cellPx + gapPx
                    elementsList.forEach { el ->
                        if (el.gridRow > 0 && el.gridCol > 0) {
                            val x = (el.gridCol - 1) * step
                            val y = (el.gridRow - 1) * step
                            drawRoundRect(
                                color = categoryColor(el.category),
                                topLeft = Offset(x, y),
                                size = Size(cellPx, cellPx),
                                cornerRadius = CornerRadius(2.dp.toPx()),
                            )
                            val result = textMeasurer.measure(
                                text = el.symbol,
                                style = TextStyle(
                                    fontSize = (cellPx * 0.5f).sp,
                                    fontWeight = FontWeight.Bold,
                                    color = androidx.compose.ui.graphics.Color.Black,
                                ),
                            )
                            drawText(
                                result,
                                topLeft = Offset(
                                    x + (cellPx - result.size.width) / 2,
                                    y + (cellPx - result.size.height) / 2,
                                ),
                            )
                        }
                    }
                }
            }
        }
    }
}
