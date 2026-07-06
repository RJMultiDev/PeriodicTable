package rj.periodictable.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.TableView
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.foundation.pager.rememberPagerState
import androidx.wear.compose.material3.*
import rj.periodictable.data.Element
import rj.periodictable.data.elementsList
import rj.periodictable.ui.theme.categoryColor

@Composable
fun HomeScreen(
    onTableClick: () -> Unit,
    onCategoryClick: () -> Unit,
    onElementClick: (Int) -> Unit,
    isDualFingerZoom: Boolean = true,
    onToggleDualFingerZoom: (Boolean) -> Unit = {},
    viewModel: HomeViewModel = viewModel(),
) {
    val pagerState = rememberPagerState(pageCount = { 2 })

    HorizontalPagerScaffold(pagerState = pagerState) {
        AnimatedPage(pageIndex = 0, pagerState = pagerState) {
            Box(modifier = Modifier.fillMaxSize()) {
                MainPage(
                    onTableClick = onTableClick,
                    onCategoryClick = onCategoryClick,
                    onElementClick = onElementClick,
                )
            }
        }
        AnimatedPage(pageIndex = 1, pagerState = pagerState) {
            Box(modifier = Modifier.fillMaxSize()) {
                SettingsPage(
                    isDualFingerZoom = isDualFingerZoom,
                    onToggleDualFingerZoom = onToggleDualFingerZoom,
                )
            }
        }
    }
}

@Composable
private fun MainPage(
    onTableClick: () -> Unit,
    onCategoryClick: () -> Unit,
    onElementClick: (Int) -> Unit,
) {
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        item {
            Text(
                text = "\u5143\u7d20\u5468\u671f\u8868",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 20.dp, bottom = 8.dp),
            )
        }

        item {
            Button(
                onClick = onTableClick,
                label = { Text("\u5468\u671f\u8868\u89c8\u89c8") },
                icon = { Icon(Icons.Default.TableView, contentDescription = null, modifier = Modifier.size(16.dp)) },
                modifier = Modifier.fillMaxWidth(),
            )
        }
        item {
            Button(
                onClick = onCategoryClick,
                label = { Text("\u6309\u5206\u7c7b\u6d4f\u89c8") },
                icon = { Icon(Icons.Default.Category, contentDescription = null, modifier = Modifier.size(16.dp)) },
                modifier = Modifier.fillMaxWidth(),
            )
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "\u5168\u90e8\u5143\u7d20",
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(bottom = 4.dp),
            )
        }

        items(elementsList) { element ->
            ElementChip(element = element, onClick = { onElementClick(element.atomicNumber) })
        }
    }
}

@Composable
private fun SettingsPage(
    isDualFingerZoom: Boolean,
    onToggleDualFingerZoom: (Boolean) -> Unit,
) {
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        item {
            Text(
                text = "\u8bbe\u7f6e",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 20.dp, bottom = 12.dp),
            )
        }
        item {
            Button(
                onClick = { onToggleDualFingerZoom(!isDualFingerZoom) },
                label = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text("\u7f29\u653e\u6a21\u5f0f")
                        Text(
                            text = if (isDualFingerZoom) "\u53cc\u6307" else "\u5355\u6307",
                            color = Color.Gray,
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun ElementChip(element: Element, onClick: () -> Unit) {
    val catColor = categoryColor(element.category)
    Button(
        onClick = onClick,
        label = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(catColor),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = element.symbol,
                        fontSize = 12.sp,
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
                        maxLines = 1,
                    )
                }
            }
        },
        modifier = Modifier.fillMaxWidth(),
    )
}
