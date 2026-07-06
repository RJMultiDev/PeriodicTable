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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.material3.*
import rj.periodictable.data.ElementCategory
import rj.periodictable.data.elementsList
import rj.periodictable.ui.theme.categoryColor

@Composable
fun CategoryListScreen(
    onCategoryClick: (ElementCategory) -> Unit,
    onBack: () -> Unit,
) {
    val categories = ElementCategory.entries.filter { cat ->
        elementsList.any { it.category == cat }
    }

    ScreenScaffold(
        timeText = { TimeText() }
    ) {
        ScalingLazyColumn(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            item {
                Text(
                    text = "\u5143\u7d20\u5206\u7c7b",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 16.dp, bottom = 8.dp),
                )
            }
            items(categories) { category ->
                val count = elementsList.count { it.category == category }
                val color = categoryColor(category)
                Button(
                    onClick = { onCategoryClick(category) },
                    label = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(color),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "${category.chineseName} ($count)",
                                fontSize = 13.sp,
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}
