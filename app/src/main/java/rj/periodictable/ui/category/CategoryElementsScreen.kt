package rj.periodictable.ui.category

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.material3.*
import rj.periodictable.data.ElementCategory
import rj.periodictable.data.elementsList
import rj.periodictable.ui.theme.categoryColor

@Composable
fun CategoryElementsScreen(
    categoryName: String,
    onElementClick: (Int) -> Unit,
    onBack: () -> Unit,
) {
    val category = ElementCategory.entries.find { it.name == categoryName } ?: return
    val elements = elementsList.filter { it.category == category }
    val color = categoryColor(category)

    ScreenScaffold(
        timeText = { TimeText() }
    ) {
        ScalingLazyColumn(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            item {
                Text(
                    text = category.chineseName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 16.dp, bottom = 8.dp),
                )
            }
            items(elements) { element ->
                Button(
                    onClick = { onElementClick(element.atomicNumber) },
                    label = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(color),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = element.symbol,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black,
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = element.chineseName.ifEmpty { element.name },
                                    fontSize = 12.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = "${element.atomicNumber} \u00b7 ${element.symbol}",
                                    fontSize = 9.sp,
                                    color = Color.Gray,
                                )
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}
