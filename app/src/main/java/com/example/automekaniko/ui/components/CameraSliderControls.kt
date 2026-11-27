package com.example.automekaniko.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.automekaniko.MAINTAINANCEActivity
import com.example.automekaniko.R
import com.example.automekaniko.ui.theme.ThemeRed
import java.util.Locale

@Composable
fun CameraSliderControls(
    eye: MAINTAINANCEActivity.Vec3,
    lookAt: MAINTAINANCEActivity.Vec3,
    onEyeChange: (MAINTAINANCEActivity.Vec3) -> Unit,
    onLookAtChange: (MAINTAINANCEActivity.Vec3) -> Unit,
    onResetClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isExpanded by remember { mutableStateOf(false) }
    val context = LocalContext.current

    val eyeXStr = String.format(Locale.US, "%.2f", eye.x)
    val eyeYStr = String.format(Locale.US, "%.2f", eye.y)
    val eyeZStr = String.format(Locale.US, "%.2f", eye.z)

    val lookXStr = String.format(Locale.US, "%.2f", lookAt.x)
    val lookYStr = String.format(Locale.US, "%.2f", lookAt.y)
    val lookZStr = String.format(Locale.US, "%.2f", lookAt.z)

    val codeSnippet = "eye = TireReplacementVec3(${eyeXStr}f, ${eyeYStr}f, ${eyeZStr}f),\nlookAt = TireReplacementVec3(${lookXStr}f, ${lookYStr}f, ${lookZStr}f),"

    Box(modifier = modifier.fillMaxWidth()) {
        if (!isExpanded) {
            // Collapsed pill trigger button
            Surface(
                onClick = { isExpanded = true },
                shape = RoundedCornerShape(20.dp),
                color = Color.Black.copy(alpha = 0.60f),
                border = BorderStroke(1.2.dp, ThemeRed),
                shadowElevation = 6.dp,
                modifier = Modifier.align(Alignment.BottomStart)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "📷 Cam Controls",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        } else {
            // Expanded adjustment panel with translucent background to see 3D model clearly
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.Black.copy(alpha = 0.45f),
                border = BorderStroke(1.5.dp, ThemeRed.copy(alpha = 0.8f)),
                shadowElevation = 4.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {
                    // Header Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Camera Position Sliders",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = ThemeRed
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            // Copy Code Snippet Button
                            Surface(
                                onClick = {
                                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                    val clip = ClipData.newPlainText("Camera Code", codeSnippet)
                                    clipboard.setPrimaryClip(clip)
                                    Toast.makeText(context, "Copied camera coordinates!", Toast.LENGTH_SHORT).show()
                                },
                                shape = RoundedCornerShape(8.dp),
                                color = ThemeRed.copy(alpha = 0.2f),
                                border = BorderStroke(1.dp, ThemeRed)
                            ) {
                                Text(
                                    text = "📋 Copy",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(6.dp))

                            // Reset Button
                            Surface(
                                onClick = onResetClick,
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(1.dp, Color.Gray)
                            ) {
                                Text(
                                    text = "↺ Reset",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(6.dp))

                            // Collapse Button
                            IconButton(
                                onClick = { isExpanded = false },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Text(
                                    text = "✕",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Live Code Snippet Reading Box
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.Black.copy(alpha = 0.50f), shape = RoundedCornerShape(8.dp))
                            .padding(8.dp)
                    ) {
                        Text(
                            text = codeSnippet,
                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                            color = Color(0xFF66BB6A),
                            fontSize = 11.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Scrollable Sliders Section
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        // Eye X
                        SingleVectorSlider(
                            label = "Eye X",
                            value = eye.x,
                            range = -10f..10f,
                            onValueChange = { onEyeChange(eye.copy(x = it)) }
                        )

                        // Eye Y
                        SingleVectorSlider(
                            label = "Eye Y",
                            value = eye.y,
                            range = -10f..10f,
                            onValueChange = { onEyeChange(eye.copy(y = it)) }
                        )

                        // Eye Z
                        SingleVectorSlider(
                            label = "Eye Z",
                            value = eye.z,
                            range = -10f..10f,
                            onValueChange = { onEyeChange(eye.copy(z = it)) }
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        // LookAt X
                        SingleVectorSlider(
                            label = "Look X",
                            value = lookAt.x,
                            range = -10f..10f,
                            onValueChange = { onLookAtChange(lookAt.copy(x = it)) }
                        )

                        // LookAt Y
                        SingleVectorSlider(
                            label = "Look Y",
                            value = lookAt.y,
                            range = -10f..10f,
                            onValueChange = { onLookAtChange(lookAt.copy(y = it)) }
                        )

                        // LookAt Z
                        SingleVectorSlider(
                            label = "Look Z",
                            value = lookAt.z,
                            range = -10f..10f,
                            onValueChange = { onLookAtChange(lookAt.copy(z = it)) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SingleVectorSlider(
    label: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$label: ${String.format(Locale.US, "%+6.2f", value)}",
            style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
            color = Color.White,
            fontSize = 11.sp,
            modifier = Modifier.width(95.dp)
        )

        // Step Down
        Surface(
            onClick = { onValueChange((value - 0.05f).coerceIn(range.start, range.endInclusive)) },
            shape = RoundedCornerShape(4.dp),
            color = Color.DarkGray.copy(alpha = 0.50f),
            modifier = Modifier.size(22.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("-", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        Slider(
            value = value.coerceIn(range.start, range.endInclusive),
            onValueChange = onValueChange,
            valueRange = range,
            colors = SliderDefaults.colors(
                thumbColor = ThemeRed,
                activeTrackColor = ThemeRed,
                inactiveTrackColor = Color.Gray.copy(alpha = 0.5f)
            ),
            modifier = Modifier
                .weight(1f)
                .height(26.dp)
                .padding(horizontal = 4.dp)
        )

        // Step Up
        Surface(
            onClick = { onValueChange((value + 0.05f).coerceIn(range.start, range.endInclusive)) },
            shape = RoundedCornerShape(4.dp),
            color = Color.DarkGray.copy(alpha = 0.50f),
            modifier = Modifier.size(22.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("+", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
