package com.daymark.ui.stats

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daymark.ui.theme.*
import com.daymark.util.DateUtils

@Composable
fun StatsScreen(viewModel: StatsViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp)
    ) {
        // ── Week Navigator ─────────────────────────────────
        item {
            WeekNavigator(
                weekLabel = uiState.weekLabel,
                canGoNext = uiState.weekOffset < 0,
                isCurrentWeek = uiState.isCurrentWeek,
                onPrev = { viewModel.previousWeek() },
                onNext = { viewModel.nextWeek() },
                onToday = { viewModel.currentWeek() }
            )
        }

        if (uiState.isEmpty) {
            item { EmptyStatsState() }
        } else {
            // ── Chart ─────────────────────────────────────────
            item {
                Spacer(modifier = Modifier.height(8.dp))
                ChartPanel(dailyRates = uiState.dailyRates, isCurrentWeek = uiState.isCurrentWeek)
            }

            // ── Summary Cards ─────────────────────────────────
            item {
                Spacer(modifier = Modifier.height(12.dp))
                SummaryRow(
                    avgRate = uiState.avgRate,
                    perfectDays = uiState.perfectDays,
                    totalHabits = uiState.totalHabits,
                    trendUp = uiState.trendUp
                )
            }
        }
    }
}

@Composable
private fun WeekNavigator(
    weekLabel: String,
    canGoNext: Boolean,
    isCurrentWeek: Boolean,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onToday: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        IconButton(onClick = onPrev) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "上一周",
                tint = AppleFg2,
                modifier = Modifier.size(18.dp)
            )
        }

        Text(
            text = weekLabel,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.W600,
            color = AppleFg,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        IconButton(
            onClick = onNext,
            enabled = canGoNext
        ) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "下一周",
                tint = if (canGoNext) AppleFg2 else AppleMuted.copy(alpha = 0.3f),
                modifier = Modifier.size(18.dp)
            )
        }

        if (!isCurrentWeek) {
            TextButton(onClick = onToday) {
                Text("本周", color = AppleAccent, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun ChartPanel(dailyRates: List<Int>, isCurrentWeek: Boolean) {
    val todayIdx = if (isCurrentWeek) DateUtils.todayDayIndex() else -1

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = GlassBgLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "每日完成率",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.W600,
                color = AppleFg2,
                letterSpacing = 0.4.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                dailyRates.forEachIndexed { idx, rate ->
                    val isToday = idx == todayIdx
                    val isWeekend = idx >= 5

                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Bar
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.6f)
                                .weight(1f),
                            contentAlignment = Alignment.BottomCenter
                        ) {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .fillMaxHeight(fraction = (rate.coerceAtLeast(4) / 100f)),
                                shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp),
                                color = when {
                                    isToday -> AppleAccent
                                    isWeekend -> AppleBorderSoft
                                    rate == 0 -> AppleBorderSoft.copy(alpha = 0.6f)
                                    else -> AppleBorder
                                }
                            ) {}
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        // Label
                        Text(
                            text = if (isToday) "今天" else DateUtils.shortDayLabels[idx],
                            style = MaterialTheme.typography.labelSmall,
                            color = when {
                                isToday -> AppleAccent
                                isWeekend -> AppleMeta
                                else -> AppleFg2
                            },
                            fontWeight = if (isToday) FontWeight.W700 else FontWeight.W500
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryRow(avgRate: Int, perfectDays: Int, totalHabits: Int, trendUp: Boolean?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SummaryCard(
            modifier = Modifier.weight(1f),
            value = "$avgRate%",
            trend = trendUp,
            label = "周完成率"
        )
        SummaryCard(
            modifier = Modifier.weight(1f),
            value = "$perfectDays",
            trend = null,
            label = "完美天数"
        )
        SummaryCard(
            modifier = Modifier.weight(1f),
            value = "$totalHabits",
            trend = null,
            label = "追踪习惯"
        )
    }
}

@Composable
private fun SummaryCard(
    modifier: Modifier = Modifier,
    value: String,
    trend: Boolean?,
    label: String
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = GlassBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.W600,
                    color = AppleFg
                )
                if (trend != null) {
                    Text(
                        text = if (trend) "↑" else "↓",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.W600,
                        color = if (trend) AppleSuccess else AppleDanger,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = AppleFg2
            )
        }
    }
}

@Composable
private fun EmptyStatsState() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 64.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Outlined.BarChart,
            contentDescription = null,
            tint = AppleBorder,
            modifier = Modifier.size(36.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "在「管理」页添加习惯后，\n这里会显示每周的打卡数据",
            style = MaterialTheme.typography.bodyMedium,
            color = AppleMeta,
            textAlign = TextAlign.Center
        )
    }
}
