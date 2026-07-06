package rj.periodictable.ui.element

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.material3.*
import rj.periodictable.data.Element
import rj.periodictable.ui.theme.categoryColor

@Composable
fun ElementDetailScreen(
    atomicNumber: Int,
    onBack: () -> Unit,
    viewModel: ElementDetailViewModel = viewModel(),
) {
    val element = viewModel.element

    ScreenScaffold(
        timeText = { TimeText() }
    ) {
        if (element == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("\u672a\u627e\u5230\u5143\u7d20")
            }
            return@ScreenScaffold
        }

        ScalingLazyColumn(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Header: symbol + name
            item {
                ElementHeader(element = element)
            }

            // Info items
            item { InfoRow(label = "\u539f\u5b50\u5e8f\u6570", value = element.atomicNumber.toString()) }
            item { InfoRow(label = "\u5143\u7d20\u7b26\u53f7", value = element.symbol) }
            item { InfoRow(label = "\u82f1\u6587\u540d", value = element.name) }
            item { InfoRow(label = "\u539f\u5b50\u91cf", value = element.atomicMass.toString()) }
            item { InfoRow(label = "\u5206\u7c7b", value = element.category.chineseName) }
            item { InfoRow(label = "\u5468\u671f", value = element.period.toString()) }
            if (element.group > 0) {
                item { InfoRow(label = "\u65cf", value = element.group.toString()) }
            }
            item { InfoRow(label = "\u7535\u5b50\u6784\u578b", value = element.electronConfiguration) }
            element.electronegativity?.let {
                item { InfoRow(label = "\u7535\u8d1f\u6027", value = it.toString()) }
            }
            element.density?.let {
                item { InfoRow(label = "\u5bc6\u5ea6 (g/cm\u00b3)", value = String.format("%.3f", it)) }
            }
            element.meltingPoint?.let {
                item { InfoRow(label = "\u7194\u70b9 (K)", value = String.format("%.2f", it)) }
            }
            element.boilingPoint?.let {
                item { InfoRow(label = "\u6cb8\u70b9 (K)", value = String.format("%.2f", it)) }
            }
            element.discoveryYear?.let {
                item { InfoRow(label = "\u53d1\u73b0\u5e74\u4efd", value = it.toString()) }
            }
        }
    }
}

@Composable
private fun ElementHeader(element: Element) {
    val color = categoryColor(element.category)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(top = 24.dp, bottom = 12.dp),
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(color),
            contentAlignment = Alignment.Center,
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = element.atomicNumber.toString(),
                    fontSize = 10.sp,
                    color = Color.Black.copy(alpha = 0.7f),
                )
                Text(
                    text = element.symbol,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = element.chineseName.ifEmpty { element.name },
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = element.name,
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray,
        )
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Button(
        onClick = {},
        label = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = label,
                    fontSize = 11.sp,
                    color = Color.Gray,
                )
                Text(
                    text = value,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.End,
                )
            }
        },
        modifier = Modifier.fillMaxWidth(),
    )
}
