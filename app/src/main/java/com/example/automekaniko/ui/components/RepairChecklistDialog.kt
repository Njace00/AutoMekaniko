package com.example.automekaniko.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.automekaniko.ChecklistStep
import com.example.automekaniko.R
import com.example.automekaniko.ui.theme.ThemeRed

data class StepBoltSpec(
    val stepNumber: Int,
    val stepTitle: String,
    val boltSize: String
)

@Composable
fun RepairChecklistDialog(
    slideTitle: String,
    checklistItems: List<ChecklistStep>,
    checkedStepIndices: Set<Int>,
    onStepCheckedChange: (Int, Boolean) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    currentSlideBoltSize: String? = null,
    currentSlideBoltPrefix: String = "Bolt size: ",
    stepBoltOverview: List<StepBoltSpec> = emptyList()
) {
    val completedCount = checkedStepIndices.size
    val totalCount = checklistItems.size
    val maxDialogHeight = (LocalConfiguration.current.screenHeightDp * 0.84f).dp

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = modifier
                .fillMaxWidth(0.92f)
                .heightIn(max = maxDialogHeight),
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.5.dp, ThemeRed),
            shadowElevation = 12.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = slideTitle,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back_red),
                            contentDescription = "Close",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .size(20.dp)
                                .rotate(270f)
                        )
                    }
                }

                Text(
                    text = "Follow step-by-step instructions. ($completedCount/$totalCount Done)",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 14.5.sp,
                    modifier = Modifier.padding(bottom = if (!currentSlideBoltSize.isNullOrBlank()) 4.dp else 14.dp)
                )

                // Current Step Fastener / Bolt Plain Text
                if (!currentSlideBoltSize.isNullOrBlank()) {
                    Text(
                        text = "$currentSlideBoltPrefix$currentSlideBoltSize",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 13.5.sp,
                        lineHeight = 18.sp,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                }

                HorizontalDivider(
                    modifier = Modifier.padding(bottom = 14.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                )

                // Scrollable Body: Checklist Items + Step-by-Step Bolt Overview
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState())
                ) {
                    // Checklist Items
                    checklistItems.forEachIndexed { index, item ->
                        val isChecked = checkedStepIndices.contains(index)

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onStepCheckedChange(index, !isChecked) }
                                .padding(bottom = 16.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Checkbox(
                                checked = isChecked,
                                onCheckedChange = { checked ->
                                    onStepCheckedChange(index, checked)
                                },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = ThemeRed,
                                    uncheckedColor = ThemeRed
                                ),
                                modifier = Modifier.padding(top = 0.dp)
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.label,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontSize = 16.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    lineHeight = 22.sp
                                )

                                if (!item.info.isNullOrBlank()) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = item.info,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = 14.5.sp,
                                        lineHeight = 20.sp
                                    )
                                }

                                if (!item.boltSize.isNullOrBlank()) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Bolt size: ${item.boltSize}",
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = 13.5.sp,
                                        fontWeight = FontWeight.Medium,
                                        lineHeight = 18.sp
                                    )
                                }

                                if (!item.warning.isNullOrBlank()) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Warning: ${item.warning}",
                                        color = ThemeRed,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium,
                                        lineHeight = 18.sp
                                    )
                                }
                            }
                        }
                    }

                    // Guide-Wide Bolt Sizes Per Step Overview (plain text, shown on the Overview slide)
                    if (stepBoltOverview.isNotEmpty()) {
                        HorizontalDivider(
                            modifier = Modifier.padding(top = 2.dp, bottom = 12.dp),
                            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                        )

                        Text(
                            text = "Bolt Sizes by Step",
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 6.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            stepBoltOverview.forEach { spec ->
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        text = "Step ${spec.stepNumber} — ${spec.stepTitle}",
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        lineHeight = 19.sp
                                    )
                                    Text(
                                        text = spec.boltSize,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = 13.5.sp,
                                        lineHeight = 18.sp,
                                        modifier = Modifier.padding(top = 2.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Got it Button
                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ThemeRed)
                ) {
                    Text(
                        text = "Got it",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
