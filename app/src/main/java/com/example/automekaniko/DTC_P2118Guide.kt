package com.example.automekaniko

// P2118 — Throttle Actuator Control Motor Current Range/Performance

private fun f(frame: Int): Float = frame / 24f

val P2118Guide = DtcGuide(
    code        = "P2118",
    name        = "Throttle Control Motor Power Circuit",
    description = "P2118 indicates an electrical current or power supply issue with the " +
            "electronic throttle control actuator motor, forcing limp-mode.",
    parts       = listOf(
        "Throttle actuator motor",
        "Throttle position sensor",
        "Throttle body gasket",
        "Electrical connector"
    ),
    glbFile     = "DTC P2118 (Throttle Body).glb",
    animationClipStartTimes = listOf(f(0)),
    vehicleId   = VehicleManager.VIOS.id,
     requiredTools = listOf(
        "Toptul / Stanley 10mm & 12mm Sockets",
        "WD-40 Throttle Body Cleaner",
        "Soft Toothbrush / Cleaning Brush",
        "Toyota Genuine Throttle Gasket",
        "Sanwa / Uni-T Digital Multimeter"
    ),
    estimatedTime = "40–60 mins",
    difficulty  = "Moderate",
    prerequisites = listOf(
        "Disconnect battery negative terminal to reset ECM throttle learn values",
        "Never spray cleaner directly into the electronic motor connector",
        "Handle throttle plate gently without forcing metal internal gears"
    ),
    slides      = listOf(

        DtcSlide(
            title               = "Overview",
            description         = "Initial overview of the engine and throttle body location.",
            eye                 = Vec3(-2.20f, 1.20f, -2.40f),
            lookAt              = Vec3(0.00f, 0.20f, 0.00f),
            animationStartTime  = f(0),
            animationTime       = f(0),
            animationDurationMs = 700L,
            boltSize            = "10mm Clamp & 4× 10mm Throttle Bolts",
            steps               = listOf(
                ChecklistStep(
                    label = "Inspect engine bay ETCS fuse (10A)",
                    info = "Locate engine bay fuse box and check 10A ETCS fuse element for blown wire.",
                    boltSize = "No bolts (Plastic fuse box side clips)"
                ),
                ChecklistStep(
                    label = "Check battery voltage (12.4V+ required)",
                    info = "Low battery voltage can trigger false ETCS motor codes. Disconnect negative clamp before teardown.",
                    boltSize = "10mm Hex Nut (Negative battery clamp)"
                )
            )
        ),

        DtcSlide(
            title               = "Remove Air Intake Hose",
            description         = "Loosen hose clamps and disconnect air duct from throttle body inlet.",
            eye                 = Vec3(0.00f, 0.32f, -0.75f),
            lookAt              = Vec3(-0.08f, 0.12f, -0.05f),
            animationStartTime  = f(1),
            animationTime       = f(110),
            animationDurationMs = 1500L,
            targetPartName      = "Air Intake Hose",
            targetPartLocationNote = "Flexible rubber duct clamped to throttle body",
            boltSize            = "10mm Hex Hose Clamp Bolts (2×)",
            steps               = listOf(
                ChecklistStep(
                    label = "Loosen 10mm hose clamp on throttle body inlet",
                    info = "Unscrew clamp until hose slides off smoothly.",
                    boltSize = "10mm Hex Screw Clamp (M6 worm/band clamp)"
                ),
                ChecklistStep(
                    label = "Disconnect vacuum hoses attached to intake duct",
                    info = "Mark hose locations if necessary.",
                    boltSize = "No bolts (Pinch-style spring hose clips)"
                ),
                ChecklistStep(
                    label = "Pull intake hose off throttle body spout",
                    info = "Inspect interior hose walls for oil contamination or tears.",
                    boltSize = "10mm Hex Clamp (Airbox side, if removing full duct)"
                )
            )
        ),

        DtcSlide(
            title               = "Disconnect Harness & Unbolt Throttle Body",
            description         = "Unclip 6-pin ETCS connector and remove 4 retaining bolts.",
            eye                 = Vec3(0.00f, 0.28f, -0.65f),
            lookAt              = Vec3(-0.08f, 0.10f, -0.05f),
            animationStartTime  = f(120),
            animationTime       = f(200),
            animationDurationMs = 1500L,
            targetPartName      = "Throttle Body Assembly",
            targetPartLocationNote = "Secured with four 10mm bolts to intake manifold",
            boltSize            = "10mm Hex Flange Bolts (4× M6 × 1.0)",
            steps               = listOf(
                ChecklistStep(
                    label = "Press release tab on 6-pin ETCS connector and disconnect",
                    info = "Inspect pins for green corrosion or bent terminals.",
                    boltSize = "No bolts (Push-tab electrical connector)"
                ),
                ChecklistStep(
                    label = "Remove 4 mounting bolts (10mm) in cross-pattern",
                    info = "Keep bolts organized.",
                    boltSize = "10mm Hex Flange Bolts (4× M6 × 1.0)"
                ),
                ChecklistStep(
                    label = "Carefully detach throttle body from intake manifold",
                    info = "Discard old paper/rubber gasket.",
                    boltSize = "No bolts (Lift assembly clear of manifold)"
                )
            )
        ),

        DtcSlide(
            title               = "Clean Carbon Deposits & Inspect Motor",
            description         = "Spray throttle cleaner onto cloth and wipe bore and throttle valve edges.",
            eye                 = Vec3(0.02f, 0.25f, -0.58f),
            lookAt              = Vec3(-0.05f, 0.05f, -0.05f),
            animationStartTime  = f(210),
            animationTime       = f(290),
            animationDurationMs = 1500L,
            targetPartName      = "Throttle Valve Plate",
            targetPartLocationNote = "Clean carbon buildup around valve perimeter",
            boltSize            = "No bolts (Do NOT unbolt motor cover)",
            steps               = listOf(
                ChecklistStep(
                    label = "Spray aerosol cleaner on microfiber rag",
                    info = "Do NOT spray directly onto electronic motor housing!",
                    boltSize = "No bolts (Keep sealed Torx motor screws intact)"
                ),
                ChecklistStep(
                    label = "Wipe dark carbon ridge around valve perimeter",
                    info = "Ensure plate moves smoothly when gently pushed.",
                    boltSize = "No bolts (Manual cleaning)"
                ),
                ChecklistStep(
                    label = "Measure motor coil resistance with multimeter (0.3–10 Ω)",
                    info = "If resistance is infinite or zero, replace throttle assembly.",
                    boltSize = "No bolts (Probe 6-pin terminal pins)"
                )
            )
        ),

        DtcSlide(
            title               = "Reinstall with New Gasket & Calibrate",
            description         = "Install new gasket, torque bolts to 10 Nm, and perform idle relearn.",
            eye                 = Vec3(0.00f, 0.32f, -0.75f),
            lookAt              = Vec3(-0.08f, 0.12f, -0.05f),
            animationStartTime  = f(300),
            animationTime       = f(340),
            animationDurationMs = 1500L,
            targetPartName      = "New Throttle Gasket",
            targetPartLocationNote = "Torqued to 10 Nm (7 ft-lb)",
            boltSize            = "10mm Bolts (4× · 10 Nm) + 10mm Clamp",
            steps               = listOf(
                ChecklistStep(
                    label = "Place new gasket on intake manifold mating surface",
                    info = "Ensure proper orientation.",
                    boltSize = "No bolts (Align 4 bolt holes on manifold)"
                ),
                ChecklistStep(
                    label = "Torque 4 mounting bolts in cross-pattern to 10 Nm (7 ft-lb)",
                    info = "Avoid overtightening into plastic intake manifold.",
                    boltSize = "10mm Hex Flange Bolts (4×) · Torque: 10 Nm"
                ),
                ChecklistStep(
                    label = "Reconnect battery, turn ignition ON for 10s without starting",
                    info = "Re-tighten intake clamp and negative battery terminal, then allow ECM throttle calibration.",
                    boltSize = "10mm Hose Clamp Screw + 10mm Battery Nut (5–7 Nm)"
                )
            )
        )
    )
)
