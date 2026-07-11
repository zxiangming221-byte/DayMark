package com.daymark.ui.manage

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daymark.data.model.Habit
import com.daymark.ui.components.HabitIcons
import com.daymark.ui.theme.*

@Composable
fun ManageScreen(viewModel: ManageViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp)
    ) {
        // ── Title ─────────────────────────────────────────
        item {
            Text(
                text = "习惯管理",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.W700,
                color = AppleFg,
                modifier = Modifier.padding(bottom = 20.dp)
            )
        }

        // ── Habit Items ────────────────────────────────────
        if (uiState.habits.isEmpty()) {
            item { EmptyManageState() }
        } else {
            items(uiState.habits, key = { it.id }) { habit ->
                ManageHabitItem(
                    habit = habit,
                    onEdit = { viewModel.openEditDialog(habit) },
                    onDelete = { viewModel.requestDelete(habit) }
                )
            }
        }

        // ── Add Button ─────────────────────────────────────
        item {
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedButton(
                onClick = { viewModel.openCreateDialog() },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                border = androidx.compose.foundation.BorderStroke(
                    2.dp,
                    AppleBorder
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = GlassBg
                )
            ) {
                Icon(
                    Icons.Outlined.Add,
                    contentDescription = null,
                    tint = AppleAccent,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "添加习惯",
                    color = AppleAccent,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.W500
                )
            }
        }
    }

    // ── Edit Dialog ──────────────────────────────────────────
    if (uiState.showEditDialog) {
        EditHabitDialog(
            habit = uiState.editingHabit,
            onDismiss = { viewModel.closeEditDialog() },
            onSave = { name, icon -> viewModel.saveHabit(name, icon) }
        )
    }

    // ── Delete Confirm ──────────────────────────────────────
    uiState.showDeleteConfirm?.let { habit ->
        AlertDialog(
            onDismissRequest = { viewModel.cancelDelete() },
            title = { Text("确认删除") },
            text = { Text("确定要删除「${habit.name}」吗？") },
            confirmButton = {
                TextButton(
                    onClick = { viewModel.confirmDelete() },
                    colors = ButtonDefaults.textButtonColors(contentColor = AppleDanger)
                ) { Text("删除") }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.cancelDelete() }) { Text("取消") }
            }
        )
    }
}

@Composable
private fun ManageHabitItem(
    habit: Habit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val tint = Color(HabitIcons.tint(habit.icon))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = GlassBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon
            Surface(
                modifier = Modifier.size(44.dp),
                shape = RoundedCornerShape(12.dp),
                color = tint.copy(alpha = 0.10f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = HabitIcons.byKey(habit.icon),
                        contentDescription = habit.name,
                        tint = tint,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Name
            Text(
                text = habit.name,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.W600,
                color = AppleFg
            )

            // Edit
            IconButton(onClick = onEdit, modifier = Modifier.size(40.dp)) {
                Icon(
                    Icons.Outlined.Edit,
                    contentDescription = "编辑",
                    tint = AppleMuted,
                    modifier = Modifier.size(18.dp)
                )
            }

            // Delete
            IconButton(onClick = onDelete, modifier = Modifier.size(40.dp)) {
                Icon(
                    Icons.Outlined.Delete,
                    contentDescription = "删除",
                    tint = AppleDanger.copy(alpha = 0.6f),
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun EditHabitDialog(
    habit: Habit?,
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {
    var name by remember { mutableStateOf(habit?.name ?: "") }
    var selectedIcon by remember { mutableStateOf(habit?.icon ?: "book") }
    val isEditing = habit != null

    val iconOptions = HabitIcons.selectableKeys

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (isEditing) "编辑习惯" else "新建习惯")
        },
        text = {
            Column {
                OutlinedTextField(
                    value = name,
                    onValueChange = { if (it.length <= 30) name = it },
                    label = { Text("习惯名称") },
                    placeholder = { Text("例如：阅读 30 分钟") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    "选择图标",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.W600,
                    color = AppleFg2
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Icon grid — 6 columns
                Column {
                    iconOptions.chunked(6).forEach { row ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            row.forEach { icon ->
                                val isSelected = icon == selectedIcon
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .clickable { selectedIcon = icon },
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (isSelected) AppleAccent else Color.Transparent,
                                    border = if (isSelected) null
                                    else androidx.compose.foundation.BorderStroke(
                                        1.dp,
                                        AppleBorderSoft
                                    )
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = HabitIcons.byKey(icon),
                                            contentDescription = icon,
                                            tint = if (isSelected) Color.White else Color(HabitIcons.tint(icon)),
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                }
                            }
                            // Pad row to 6 items
                            repeat(6 - row.size) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = { if (name.isNotBlank()) onSave(name.trim(), selectedIcon) },
                enabled = name.isNotBlank()
            ) {
                Text("保存", color = if (name.isNotBlank()) AppleAccent else AppleMuted)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("取消") }
        }
    )
}

@Composable
private fun EmptyManageState() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = HabitIcons.list,
            contentDescription = null,
            tint = AppleBorder,
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "还没有习惯，点击下方按钮添加",
            style = MaterialTheme.typography.bodyMedium,
            color = AppleMuted,
            textAlign = TextAlign.Center
        )
    }
}
