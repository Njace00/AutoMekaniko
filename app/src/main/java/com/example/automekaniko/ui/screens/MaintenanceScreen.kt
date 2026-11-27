package com.example.automekaniko.ui.screens

import android.view.View
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.automekaniko.ChecklistStep
import com.example.automekaniko.MAINTAINANCEActivity
import com.example.automekaniko.MaintenanceGuide
import com.example.automekaniko.R
import com.example.automekaniko.VehicleProfile
import com.example.automekaniko.tutorialTarget
import com.example.automekaniko.ui.components.AppGlassFrame
import com.example.automekaniko.ui.components.BottomNavBar
import com.example.automekaniko.ui.components.BrandedTopBar
import com.example.automekaniko.ui.components.CameraSliderControls
import com.example.automekaniko.ui.components.GlassCard
import com.example.automekaniko.ui.components.InfoSection
import com.example.automekaniko.ui.components.NavTab
import com.example.automekaniko.ui.components.RepairChecklistDialog
import com.example.automekaniko.ui.components.StepBoltSpec
import com.example.automekaniko.ui.components.VerticalStepProgressIndicator
import com.example.automekaniko.ui.components.TechnicalInfoDialog
import com.example.automekaniko.ui.components.ToolsPrepDialog
import com.example.automekaniko.ui.components.TutorialOverlay
import com.example.automekaniko.ui.components.VehicleSelectorDialog
import com.example.automekaniko.ui.theme.ThemeRed

@Composable
fun MaintenanceScreen(
    activeVehicle: VehicleProfile,
    availableMaintenanceGuides: List<MaintenanceGuide>,
    selectedMaintenanceGuide: MaintenanceGuide?,
    currentSlideIndex: Int,
    sceneViewInstance: View,
    checkedStepIndices: Set<Int>,
    onVehicleUpdated: (VehicleProfile) -> Unit,
    onGuideSelected: (MaintenanceGuide) -> Unit,
    onStepCheckedChange: (Int, Boolean) -> Unit,
    onNextStepClick: () -> Unit,
    onPrevStepClick: () -> Unit,
    onStepSelected: ((Int) -> Unit)? = null,
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit,
    onSettingsClick: () -> Unit,
    showCameraDebugControls: Boolean = false,
    cameraEye: MAINTAINANCEActivity.Vec3 = MAINTAINANCEActivity.Vec3(-2.20f, 1.20f, -2.40f),
    cameraLookAt: MAINTAINANCEActivity.Vec3 = MAINTAINANCEActivity.Vec3(0.00f, 0.20f, 0.00f),
    onCameraEyeChange: ((MAINTAINANCEActivity.Vec3) -> Unit)? = null,
    onCameraLookAtChange: ((MAINTAINANCEActivity.Vec3) -> Unit)? = null,
    onResetCameraClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var isDropdownExpanded by remember { mutableStateOf(false) }

    var showVehicleSelectorDialog by remember { mutableStateOf(false) }
    var showToolsPrepDialog by remember { mutableStateOf(false) }
    var showChecklistDialog by remember { mutableStateOf(false) }
    var showInfoDialog by remember { mutableStateOf(false) }
    var hasCompletedPrepForCurrentGuide by remember(selectedMaintenanceGuide) { mutableStateOf(false) }

    val haptic = LocalHapticFeedback.current
    val vehicleDisplayName = activeVehicle.name.replace("Toyota ", "")
    val guideTitle = selectedMaintenanceGuide?.name ?: "Select Maintenance Guide"
    val currentSlide = selectedMaintenanceGuide?.slides?.getOrNull(currentSlideIndex)
    val totalSlides = selectedMaintenanceGuide?.slides?.size ?: 1
    val currentSlideSteps = currentSlide?.steps ?: emptyList()
    val isNextEnabled = currentSlideSteps.isEmpty() || checkedStepIndices.size >= currentSlideSteps.size

    AppGlassFrame(modifier = modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                BrandedTopBar(onTutorialClick = null)
            },
            bottomBar = {
                BottomNavBar(
                    selectedTab = NavTab.HOME,
                    onTabSelected = { tab ->
                        if (tab == NavTab.HOME) onHomeClick() else if (tab == NavTab.SETTINGS) onSettingsClick()
                    }
                )
            },
            containerColor = Color.Transparent
        ) { innerPadding ->

            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                val isWideScreen = this.maxWidth >= 600.dp

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    // Sub Header Row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                onBackClick()
                            },
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_back_red),
                                contentDescription = "Back",
                                tint = ThemeRed,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Text(
                            text = "Maintenance",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )

                        // Clickable Vehicle Profile Badge Chip
                        Surface(
                            onClick = {
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                showVehicleSelectorDialog = true
                            },
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            border = BorderStroke(1.dp, ThemeRed)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_car),
                                    contentDescription = "Vehicle",
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = vehicleDisplayName,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    // Maintenance Dropdown Selector Card
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp)
                            .tutorialTarget(R.id.menuDtc)
                    ) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                    isDropdownExpanded = true
                                },
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant
                            ),
                            border = BorderStroke(1.2.dp, ThemeRed)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = guideTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (selectedMaintenanceGuide == null) ThemeRed else MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )

                                Icon(
                                    painter = painterResource(id = R.drawable.ic_back_red),
                                    contentDescription = "Dropdown",
                                    tint = ThemeRed,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }

                        DropdownMenu(
                            expanded = isDropdownExpanded,
                            onDismissRequest = { isDropdownExpanded = false },
                            modifier = Modifier.fillMaxWidth(0.9f)
                        ) {
                            availableMaintenanceGuides.forEach { guide ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = guide.name,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium
                                        )
                                    },
                                    onClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                        onGuideSelected(guide)
                                        showToolsPrepDialog = true
                                        isDropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    // Action Chips Row (Difficulty & Tools Prep Button)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                border = BorderStroke(1.dp, ThemeRed)
                            ) {
                                Text(
                                    text = selectedMaintenanceGuide?.difficulty ?: "Easy",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                text = "⏱ ${selectedMaintenanceGuide?.estimatedTime ?: "15–20 mins"}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        // Tools & Prep Button
                        if (selectedMaintenanceGuide != null) {
                            Surface(
                                onClick = {
                                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                    showToolsPrepDialog = true
                                },
                                modifier = Modifier.tutorialTarget(R.id.btnToolsPrep),
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                border = BorderStroke(1.dp, ThemeRed)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "🧰 Tools & Prep",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    // STEP CONTENT & 3D VIEWPORT CONTAINER (Adapts to phone vertical vs tablet split)
                    if (isWideScreen && selectedMaintenanceGuide != null) {
                        // Tablet Side-by-Side Split View
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Left Column: 3D SceneView Viewport
                            Card(
                                modifier = Modifier
                                    .weight(0.6f)
                                    .fillMaxSize(),
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.Black),
                                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Box(modifier = Modifier.fillMaxSize()) {
                                    AndroidView(
                                        factory = { sceneViewInstance },
                                        modifier = Modifier.fillMaxSize()
                                    )

                                    VerticalStepProgressIndicator(
                                        currentStep = currentSlideIndex,
                                        totalSteps = totalSlides,
                                        modifier = Modifier
                                            .align(Alignment.CenterEnd)
                                            .padding(end = 12.dp),
                                        onStepSelected = null
                                    )

                                    if (showCameraDebugControls && onCameraEyeChange != null && onCameraLookAtChange != null) {
                                        CameraSliderControls(
                                            eye = cameraEye,
                                            lookAt = cameraLookAt,
                                            onEyeChange = onCameraEyeChange,
                                            onLookAtChange = onCameraLookAtChange,
                                            onResetClick = { onResetCameraClick?.invoke() },
                                            modifier = Modifier
                                                .align(Alignment.BottomStart)
                                                .padding(12.dp)
                                        )
                                    }
                                }
                            }


                            // Right Column: Step Description, FABs, and Action Controls
                            GlassCard(
                                modifier = Modifier
                                    .weight(0.4f)
                                    .fillMaxSize(),
                                cornerRadius = 24.dp,
                                elevation = 8.dp,
                                borderColor = ThemeRed,
                                containerColor = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(16.dp),
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "INSTRUCTIONS",
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = ThemeRed
                                            )

                                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                                // Info FAB
                                                Surface(
                                                    onClick = {
                                                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                                        showInfoDialog = true
                                                    },
                                                    modifier = Modifier.size(38.dp),
                                                    shape = CircleShape,
                                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                                    border = BorderStroke(1.5.dp, ThemeRed),
                                                    shadowElevation = 4.dp
                                                ) {
                                                    Box(contentAlignment = Alignment.Center) {
                                                        Text("i", color = ThemeRed, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                                    }
                                                }

                                                // Checklist FAB
                                                Surface(
                                                    onClick = {
                                                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                                        showChecklistDialog = true
                                                    },
                                                    modifier = Modifier.size(38.dp),
                                                    shape = CircleShape,
                                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                                    border = BorderStroke(1.5.dp, ThemeRed),
                                                    shadowElevation = 4.dp
                                                ) {
                                                    Box(contentAlignment = Alignment.Center) {
                                                        Icon(
                                                            painter = painterResource(id = R.drawable.ic_check_white),
                                                            contentDescription = "Checklist",
                                                            tint = ThemeRed,
                                                            modifier = Modifier.size(18.dp)
                                                        )
                                                    }
                                                }
                                            }
                                        }

                                        Spacer(modifier = Modifier.height(10.dp))

                                        // Directional Animated Step Description Content
                                        AnimatedContent(
                                            targetState = currentSlideIndex,
                                            transitionSpec = {
                                                if (targetState > initialState) {
                                                    (slideInHorizontally { width -> width } + fadeIn()).togetherWith(slideOutHorizontally { width -> -width } + fadeOut())
                                                } else {
                                                    (slideInHorizontally { width -> -width } + fadeIn()).togetherWith(slideOutHorizontally { width -> width } + fadeOut())
                                                }
                                            },
                                            label = "TabletStepDescriptionTransition"
                                        ) { slideIdx ->
                                            val slide = selectedMaintenanceGuide.slides.getOrNull(slideIdx)
                                            if (slide != null) {
                                                Column {
                                                    Text(
                                                        text = slide.title,
                                                        style = MaterialTheme.typography.titleMedium,
                                                        fontWeight = FontWeight.Bold,
                                                        color = MaterialTheme.colorScheme.onSurface
                                                    )
                                                    Spacer(modifier = Modifier.height(6.dp))
                                                    Text(
                                                        text = slide.description,
                                                        style = MaterialTheme.typography.bodyMedium,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                    if (!slide.boltSize.isNullOrBlank()) {
                                                        Spacer(modifier = Modifier.height(6.dp))
                                                        Text(
                                                            text = "Bolt size: ${slide.boltSize}",
                                                            style = MaterialTheme.typography.bodySmall,
                                                            fontWeight = FontWeight.Medium,
                                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    // Next / Prev Step Action Row
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        if (currentSlideIndex > 0) {
                                            OutlinedButton(
                                                onClick = {
                                                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                                    onPrevStepClick()
                                                },
                                                modifier = Modifier
                                                    .weight(0.4f)
                                                    .height(48.dp),
                                                shape = RoundedCornerShape(14.dp),
                                                border = BorderStroke(1.5.dp, ThemeRed)
                                            ) {
                                                Text("Prev", color = ThemeRed, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                            }
                                        }

                                        Button(
                                            onClick = {
                                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                                onNextStepClick()
                                            },
                                            enabled = isNextEnabled,
                                            modifier = Modifier
                                                .weight(if (currentSlideIndex > 0) 0.6f else 1f)
                                                .height(48.dp),
                                            shape = RoundedCornerShape(14.dp),
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = ThemeRed,
                                                disabledContainerColor = ThemeRed.copy(alpha = 0.4f),
                                                contentColor = Color.White,
                                                disabledContentColor = Color.White.copy(alpha = 0.6f)
                                            )
                                        ) {
                                            Text(
                                                text = if (currentSlideIndex >= totalSlides - 1) "Finish" else "Next Step",
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        // Phone Viewport + Actions
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f)
                                .padding(bottom = 8.dp)
                                .tutorialTarget(R.id.navButtonsSection),
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.Black),
                            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                // Embedded 3D SceneView Viewport
                                AndroidView(
                                    factory = { sceneViewInstance },
                                    modifier = Modifier.fillMaxSize()
                                )

                                if (selectedMaintenanceGuide != null) {
                                    // Directional Animated Step Overlay Banner (Dark Surface over 3D View for High Contrast White Text)
                                    AnimatedContent(
                                        targetState = currentSlideIndex,
                                        modifier = Modifier
                                            .align(Alignment.TopStart)
                                            .padding(12.dp)
                                            .fillMaxWidth(0.72f),
                                        transitionSpec = {
                                            if (targetState > initialState) {
                                                (slideInHorizontally { width -> width } + fadeIn()).togetherWith(slideOutHorizontally { width -> -width } + fadeOut())
                                            } else {
                                                (slideInHorizontally { width -> -width } + fadeIn()).togetherWith(slideOutHorizontally { width -> width } + fadeOut())
                                            }
                                        },
                                        label = "PhoneStepOverlayTransition"
                                    ) { slideIdx ->
                                        val slide = selectedMaintenanceGuide.slides.getOrNull(slideIdx)
                                        if (slide != null) {
                                            GlassCard(
                                                cornerRadius = 16.dp,
                                                borderColor = ThemeRed,
                                                containerColor = Color.Black.copy(alpha = 0.85f)
                                            ) {
                                                Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
                                                    Text(
                                                        text = slide.title,
                                                        style = MaterialTheme.typography.titleSmall,
                                                        fontWeight = FontWeight.Bold,
                                                        color = Color.White
                                                    )
                                                    Text(
                                                        text = slide.description,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = Color.White.copy(alpha = 0.88f),
                                                        maxLines = 2,
                                                        overflow = TextOverflow.Ellipsis,
                                                        modifier = Modifier.padding(top = 2.dp)
                                                    )
                                                    if (!slide.boltSize.isNullOrBlank()) {
                                                        Text(
                                                            text = "Bolt size: ${slide.boltSize}",
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = Color.White.copy(alpha = 0.78f),
                                                            maxLines = 1,
                                                            overflow = TextOverflow.Ellipsis,
                                                            modifier = Modifier.padding(top = 4.dp)
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    // Floating Action Controls & Minimalistic Vertical Step Navigator (Top-Right)
                                    Column(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(12.dp),
                                        horizontalAlignment = Alignment.End,
                                        verticalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        // Info Button FAB
                                        Surface(
                                            onClick = {
                                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                                showInfoDialog = true
                                            },
                                            modifier = Modifier
                                                .size(42.dp)
                                                .tutorialTarget(R.id.btnInfoModern),
                                            shape = CircleShape,
                                            color = MaterialTheme.colorScheme.surfaceVariant,
                                            border = BorderStroke(1.5.dp, ThemeRed),
                                            shadowElevation = 6.dp
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Text(
                                                    text = "i",
                                                    color = ThemeRed,
                                                    style = MaterialTheme.typography.titleMedium,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }

                                        // Checklist Button FAB
                                        Surface(
                                            onClick = {
                                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                                showChecklistDialog = true
                                            },
                                            modifier = Modifier
                                                .size(42.dp)
                                                .tutorialTarget(R.id.btnOverviewModern),
                                            shape = CircleShape,
                                            color = MaterialTheme.colorScheme.surfaceVariant,
                                            border = BorderStroke(1.5.dp, ThemeRed),
                                            shadowElevation = 6.dp
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    painter = painterResource(id = R.drawable.ic_check_white),
                                                    contentDescription = "Checklist",
                                                    tint = ThemeRed,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }

                                        // Minimalistic Vertical Step Navigator
                                        VerticalStepProgressIndicator(
                                            currentStep = currentSlideIndex,
                                            totalSteps = totalSlides,
                                            onStepSelected = null
                                        )
                                    }

                                    if (showCameraDebugControls && onCameraEyeChange != null && onCameraLookAtChange != null) {
                                        CameraSliderControls(
                                            eye = cameraEye,
                                            lookAt = cameraLookAt,
                                            onEyeChange = onCameraEyeChange,
                                            onLookAtChange = onCameraLookAtChange,
                                            onResetClick = { onResetCameraClick?.invoke() },
                                            modifier = Modifier
                                                .align(Alignment.BottomStart)
                                                .padding(start = 12.dp, bottom = 68.dp, end = 12.dp)
                                        )
                                    }

                                    // Bottom Step Action Row (Prev & Next Step Buttons)
                                    Row(
                                        modifier = Modifier
                                            .align(Alignment.BottomCenter)
                                            .padding(12.dp)
                                            .fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        // Prev Step Button
                                        if (currentSlideIndex > 0) {
                                            OutlinedButton(
                                                onClick = {
                                                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                                    onPrevStepClick()
                                                },
                                                modifier = Modifier
                                                    .weight(0.35f)
                                                    .height(48.dp),
                                                shape = RoundedCornerShape(14.dp),
                                                border = BorderStroke(1.5.dp, ThemeRed),
                                                colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White.copy(alpha = 0.9f))
                                            ) {
                                                Text(
                                                    text = "Prev",
                                                    color = ThemeRed,
                                                    style = MaterialTheme.typography.labelLarge,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }

                                        // Next Step Button
                                        Button(
                                            onClick = {
                                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                                onNextStepClick()
                                            },
                                            enabled = isNextEnabled,
                                            modifier = Modifier
                                                .weight(if (currentSlideIndex > 0) 0.65f else 1f)
                                                .height(48.dp),
                                            shape = RoundedCornerShape(14.dp),
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = ThemeRed,
                                                disabledContainerColor = ThemeRed.copy(alpha = 0.4f),
                                                contentColor = Color.White,
                                                disabledContentColor = Color.White.copy(alpha = 0.6f)
                                            )
                                        ) {
                                            Text(
                                                text = if (currentSlideIndex >= totalSlides - 1) "Finish" else "Next Step",
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                } else {
                                    // Prompt Overlay when no guide is selected yet (Dark Translucent Card for White Text Contrast)
                                    GlassCard(
                                        modifier = Modifier
                                            .align(Alignment.Center)
                                            .padding(horizontal = 20.dp),
                                        cornerRadius = 20.dp,
                                        borderColor = ThemeRed,
                                        containerColor = Color.Black.copy(alpha = 0.85f)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 22.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                text = "Select a Maintenance Guide above",
                                                color = Color.White,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.Bold,
                                                textAlign = TextAlign.Center
                                            )
                                            Spacer(modifier = Modifier.height(10.dp))
                                            Text(
                                                text = "Choose a maintenance procedure to view tools, safety prep, and 3D step-by-step guides.",
                                                color = Color.White.copy(alpha = 0.90f),
                                                style = MaterialTheme.typography.bodyMedium,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Onboarding Tutorial Overlay
        TutorialOverlay()

        // Vehicle Selector Modal Dialog
        if (showVehicleSelectorDialog) {
            VehicleSelectorDialog(
                currentVehicle = activeVehicle,
                onVehicleSelected = { updatedVehicle ->
                    onVehicleUpdated(updatedVehicle)
                },
                onDismiss = { showVehicleSelectorDialog = false }
            )
        }

        // Tools & Prep Modal Dialog
        if (showToolsPrepDialog && selectedMaintenanceGuide != null) {
            ToolsPrepDialog(
                difficultyText = selectedMaintenanceGuide.difficulty,
                estTimeText = selectedMaintenanceGuide.estimatedTime,
                toolsList = selectedMaintenanceGuide.requiredTools,
                safetyChecklist = selectedMaintenanceGuide.prerequisites,
                showSafetyChecklist = !hasCompletedPrepForCurrentGuide,
                onReadyStart = {
                    hasCompletedPrepForCurrentGuide = true
                    showToolsPrepDialog = false
                },
                onDismiss = { showToolsPrepDialog = false }
            )
        }

        // Repair Checklist Dialog
        if (showChecklistDialog && selectedMaintenanceGuide != null) {
            val sampleChecklist = currentSlide?.steps?.ifEmpty { null } ?: listOf(
                ChecklistStep(
                    label = "Ensure the engine is cool and the ignition is off",
                    info = "Working on a hot engine can cause severe burns. Wait at least 30 minutes.",
                    boltSize = "No bolts (Cool-down safety check)"
                ),
                ChecklistStep(
                    label = "Open the hood and visually inspect the engine bay",
                    info = "Look for loose wires, signs of rodents, or obvious fluid leaks.",
                    boltSize = "No bolts (Manual hood latch & prop rod)"
                ),
                ChecklistStep(
                    label = "Inspect fluids and components",
                    info = "Check oil dipstick, air filter, or battery terminals.",
                    boltSize = "Ref: 10mm Battery/Airbox · 14mm Oil Drain"
                )
            )

            val overviewStepBolts = if (currentSlideIndex == 0) {
                val slidesForOverview = if (selectedMaintenanceGuide.slides.size > 1) {
                    selectedMaintenanceGuide.slides.mapIndexedNotNull { idx, slide ->
                        if (idx == 0) null
                        else slide.boltSize?.let { StepBoltSpec(stepNumber = idx + 1, stepTitle = slide.title, boltSize = it) }
                    }
                } else {
                    selectedMaintenanceGuide.slides.mapIndexedNotNull { idx, slide ->
                        slide.boltSize?.let { StepBoltSpec(stepNumber = idx + 1, stepTitle = slide.title, boltSize = it) }
                    }
                }
                slidesForOverview
            } else {
                emptyList()
            }

            RepairChecklistDialog(
                slideTitle = currentSlide?.title ?: "Overview",
                checklistItems = sampleChecklist,
                checkedStepIndices = checkedStepIndices,
                onStepCheckedChange = onStepCheckedChange,
                onDismiss = { showChecklistDialog = false },
                currentSlideBoltSize = currentSlide?.boltSize,
                currentSlideBoltPrefix = if (currentSlideIndex == 0) "Fasteners: " else "Bolt size: ",
                stepBoltOverview = overviewStepBolts
            )
        }

        // Technical Diagnostic Info Dialog
        if (showInfoDialog && selectedMaintenanceGuide != null) {
            val infoSectionsList = currentSlide?.infoItems?.map { InfoSection(it.title, it.description) }?.ifEmpty { null }
                ?: listOf(
                    InfoSection("Procedure Overview", selectedMaintenanceGuide.name),
                    InfoSection("Safety Warning", "Allow engine to cool completely before inspecting hot components.")
                )

            TechnicalInfoDialog(
                sections = infoSectionsList,
                onDismiss = { showInfoDialog = false }
            )
        }
    }
}
