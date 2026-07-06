package rj.periodictable.ui.table

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.rotary.onRotaryScrollEvent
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
import kotlin.math.floor

@Composable
fun PeriodicTableScreen(
    onElementClick: (Int) -> Unit,
    onBack: () -> Unit,
    isDualFingerZoom: Boolean = true,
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
                val step = cellPx + gapPx

                Canvas(
                    modifier = Modifier
                        .size(gridW, gridH)
                        .graphicsLayer(
                            scaleX = scale,
                            scaleY = scale,
                            translationX = offsetX,
                            translationY = offsetY,
                        )
                        .onRotaryScrollEvent { event ->
                            scale = (scale * (1f + event.verticalScrollPixels * 0.003f))
                                .coerceIn(0.5f, 5f)
                            true
                        }
                        .then(
                            if (isDualFingerZoom) {
                                Modifier.pointerInput(Unit) {
                                    detectTransformGestures { _, pan, zoom, _ ->
                                        scale = (scale * zoom).coerceIn(0.5f, 5f)
                                        offsetX += pan.x
                                        offsetY += pan.y
                                    }
                                }
                            } else {
                                Modifier
                                    .pointerInput(Unit) {
                                        detectDragGestures { change, dragAmount ->
                                            change.consume()
                                            offsetX += dragAmount.x
                                            offsetY += dragAmount.y
                                        }
                                    }
                                    .pointerInput(Unit) {
                                        detectTapGestures(
                                            onDoubleTap = {
                                                scale = if (scale > 2f) 1f else 3f
                                            },
                                        )
                                    }
                            }
                        )
                        .pointerInput(step, cellPx) {
                            detectTapGestures { tapOffset ->
                                val col = floor(tapOffset.x / step).toInt() + 1
                                val row = floor(tapOffset.y / step).toInt() + 1
                                val cellLeft = (col - 1) * step
                                val cellTop = (row - 1) * step
                                if (tapOffset.x >= cellLeft &&
                                    tapOffset.x < cellLeft + cellPx &&
                                    tapOffset.y >= cellTop &&
                                    tapOffset.y < cellTop + cellPx
                                ) {
                                    val element = elementsList.find {
                                        it.gridRow == row && it.gridCol == col
                                    }
                                    if (element != null) {
                                        onElementClick(element.atomicNumber)
                                    }
                                }
                            }
                        },
                ) {
                    val numFontSize = (cellPx * 0.14f).sp
                    val symFontSize = (cellPx * 0.28f).sp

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

                            // 原子序数（左上角）
                            val numResult = textMeasurer.measure(
                                text = el.atomicNumber.toString(),
                                style = TextStyle(
                                    fontSize = numFontSize,
                                    color = Color.Black.copy(alpha = 0.6f),
                                ),
                            )
                            drawText(
                                numResult,
                                topLeft = Offset(
                                    x + 1.dp.toPx(),
                                    y + 1.dp.toPx(),
                                ),
                            )

                            // 元素符号（居中）
                            val symResult = textMeasurer.measure(
                                text = el.symbol,
                                style = TextStyle(
                                    fontSize = symFontSize,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black,
                                ),
                            )
                            drawText(
                                symResult,
                                topLeft = Offset(
                                    x + (cellPx - symResult.size.width) / 2,
                                    y + (cellPx - symResult.size.height) / 2 + numFontSize.toPx() * 0.6f,
                                ),
                            )
                        }
                    }
                }
            }
        }
    }
}
