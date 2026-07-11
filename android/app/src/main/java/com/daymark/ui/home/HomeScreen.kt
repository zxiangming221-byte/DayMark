package com.daymark.ui.home

import androidx.compose.animation.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daymark.ui.theme.*
import com.daymark.ui.components.HabitIcons
import com.daymark.ui.components.ConfettiOverlay
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onNavigateToManage: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var confettiOrigin by remember { mutableStateOf<Offset?>(null) }

    // ── Confetti Overlay ─────────────────────────────────
    confettiOrigin?.let { origin ->
        ConfettiOverlay(
            originX = origin.x,
            originY = origin.y,
            onFinished = { confettiOrigin = null }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        // ── Date Header ──────────────────────────────────────
        DateHeader(
            weekday = uiState.dateWeekday,
            dateFull = uiState.dateFull,
            isComplete = uiState.allChecked
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ── Completion Banner ────────────────────────────────
        AnimatedVisibility(
            visible = uiState.allChecked,
            enter = fadeIn() + slideInVertically { it / 2 },
            exit = fadeOut()
        ) {
            CompletionBanner()
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ── Habits Grid ──────────────────────────────────────
        if (uiState.habits.isEmpty()) {
            EmptyHomeState(onNavigateToManage = onNavigateToManage)
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(uiState.habits, key = { it.habit.id }) { item ->
                    HabitCard(
                        habitWithCheck = item,
                        onToggle = { pos -> 
                            viewModel.toggleCheck(item.habit.id)
                            confettiOrigin = pos
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun DateHeader(weekday: String, dateFull: String, isComplete: Boolean) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = weekday,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.W600,
            color = AppleAccent,
            letterSpacing = 0.4.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = dateFull,
            style = MaterialTheme.typography.displayLarge,
            fontWeight = FontWeight.W600,
            color = AppleFg,
            letterSpacing = (-0.015).sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = if (isComplete) "全部打卡完成" else "今天完成了几个习惯？",
            style = MaterialTheme.typography.bodyLarge,
            color = if (isComplete) AppleSuccess else AppleMuted
        )
    }
}

@Composable
private fun CompletionBanner() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(50),
        color = AppleSuccess.copy(alpha = 0.10f)
    ) {
        Text(
            text = "今日全部完成 ✓",
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.W600,
            color = AppleSuccess
        )
    }
}

@Composable
private fun HabitCard(
    habitWithCheck: HabitWithCheck,
    onToggle: (Offset) -> Unit
) {
    val checked = habitWithCheck.isChecked
    val habit = habitWithCheck.habit
    val tint = Color(HabitIcons.tint(habit.icon))
    val bg = tint.copy(alpha = 0.10f)

    // Track card position for confetti
    var cardPosition by remember { mutableStateOf(Offset.Zero) }

    // Check animation state
    var scale by remember { mutableFloatStateOf(1f) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .onGloballyPositioned { coords ->
                cardPosition = coords.positionInRoot()
            }
            .clickable { onToggle(cardPosition) },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (checked)
                AppleSuccess.copy(alpha = 0.14f)
            else
                GlassBg
        ),
        border = if (checked)
            androidx.compose.foundation.BorderStroke(1.dp, AppleSuccess)
        else
            null,
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // ── Icon ─────────────────────────────────────
            Surface(
                modifier = Modifier
                    .size(52.dp)
                    .scale(scale),
                shape = RoundedCornerShape(12.dp),
                color = bg
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = HabitIcons.byKey(habit.icon),
                        contentDescription = habit.name,
                        tint = tint,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            // ── Info ─────────────────────────────────────
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = habit.name,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.W600,
                    color = AppleFg
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (checked) "已完成" + if (habitWithCheck.streak >= 2) " · 连续 ${habitWithCheck.streak} 天" else ""
                    else "点击打卡",
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppleFg2
                )
            }

            // ── Check Button ─────────────────────────────
            Surface(
                modifier = Modifier.size(44.dp),
                shape = CircleShape,
                color = if (checked) AppleSuccess else Color.Black.copy(alpha = 0.04f),
                border = if (!checked)
                    androidx.compose.foundation.BorderStroke(2.dp, AppleBorder)
                else null
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Outlined.Check,
                        contentDescription = if (checked) "取消打卡" else "打卡",
                        tint = if (checked) Color.White else AppleMeta,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyHomeState(onNavigateToManage: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 64.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = HabitIcons.smile,
            contentDescription = null,
            tint = AppleBorder,
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "还没有习惯",
            style = MaterialTheme.typography.bodyMedium,
            color = AppleMuted
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextButton(onClick = onNavigateToManage) {
            Text("切换到管理页添加", color = AppleAccent)
        }
    }
}

