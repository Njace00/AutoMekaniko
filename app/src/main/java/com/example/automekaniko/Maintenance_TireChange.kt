package com.example.automekaniko

private typealias TireReplacementSlide = MAINTAINANCEActivity.CameraSlide
private typealias TireReplacementVec3 = MAINTAINANCEActivity.Vec3
private typealias TireReplacementInfoItem = MAINTAINANCEActivity.InfoItem

private fun f(frame: Int): Float = frame / 24f

val TireReplacementGuide = MaintenanceGuide(
    name = "TireReplacement",
    glbFile = "Tire_Replacement.glb",          // replace with your actual .glb
    vehicleId = VehicleManager.VIOS.id,
    requiredTools = listOf(
        "21mm Lug Wrench",
        "Hydraulic Jack",
        "Jack Stands",
        "Torque Wrench"
    ),
    estimatedTime = "20–30 mins",
    difficulty = "Easy",
    prerequisites = listOf(
        "Park vehicle on flat, level ground",
        "Set emergency parking brake",
        "Turn off the engine"
    ),
    slides = listOf(
        TireReplacementSlide(
            title = "Step 1: Introduction",
            description = "Briefly describe what this step involves.",
            eye = TireReplacementVec3(-1.50f, 0.80f, -1.40f),
            lookAt = TireReplacementVec3(0.00f, 0.10f, 0.00f),
            boltSize = "21mm Hex Wheel Lug Nuts (4×100 · 103 Nm)",
            steps = listOf(
                ChecklistStep(
                    label = "First specific action",
                    info = "Details about this action.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Second specific action",
                    info = "Details about this action.",
                    boltSize = "21mm Lug Nuts (103 Nm)"
                ),
            ),
            animationStartTime = f(0),
            animationTime = f(0),
            animationDurationMs = 700L,
        ),
        // ...more slides, same pattern
    )
)