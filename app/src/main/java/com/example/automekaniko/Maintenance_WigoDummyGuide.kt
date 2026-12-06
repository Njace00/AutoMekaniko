package com.example.automekaniko

private typealias WigoSlide = MAINTAINANCEActivity.CameraSlide
private typealias WigoVec3 = MAINTAINANCEActivity.Vec3

private fun f(frame: Int): Float = frame / 24f

val WigoVPMCGuide = MaintenanceGuide(
    name = "Toyota Wigo Preventive Maintenance (VPMC)",
    glbFile = "wigo.glb",
    vehicleId = VehicleManager.WIGO.id,
    requiredTools = listOf(
        "21mm L-Type Lug Wrench",
        "Hydraulic Bottle Jack",
        "Steel Jack Stands",
        "Brembo / Advics Brake Pads",
        "Toptul Tire Pressure Gauge",
        "Toptul Tread Depth Gauge",
        "Microtex Microfiber Rag",
        "LED Inspection Flashlight",
        "Toptul 10mm & 14mm Sockets (Ref)",
    ),
    estimatedTime = "15–20 mins",
    difficulty = "Easy",
    prerequisites = listOf(
        "Park Toyota Wigo on flat, level ground",
        "Set handbrake firmly and turn off ignition"
    ),
    slides = listOf(
        WigoSlide(
            title = "Wigo 1.0L Vehicle Overview",
            description = "General inspection walkthrough for Toyota Wigo 1.0L 3-cylinder engine and fluid levels.",
            eye = WigoVec3(-2.20f, 1.20f, 2.20f),
            lookAt = WigoVec3(0.00f, 0.20f, 0.00f),
            boltSize = "10mm Battery/Airbox · 14mm Oil Drain · 21mm Lugs",
            steps = listOf(
                ChecklistStep(
                    label = "Inspect Oil Dipstick",
                    info = "Pull 1KR-VE dipstick, wipe clean, reinsert and confirm oil level is between MIN and MAX marks.",
                    boltSize = "No bolts for Dipstick (Ref: 14mm Oil Pan Drain Bolt)"
                ),
                ChecklistStep(
                    label = "Check Coolant Reservoir",
                    info = "Ensure pink SLLC coolant level is near FULL line in translucent reservoir.",
                    boltSize = "Ref: 10mm Hex Reservoir Mounting Bolt"
                ),
                ChecklistStep(
                    label = "Check Battery & Terminals",
                    info = "Inspect Wigo 40B19L battery terminals for corrosion or loose clamps.",
                    boltSize = "10mm Hex Terminal & Hold-Down Nuts (5–7 Nm)"
                )
            ),
            animationStartTime = f(0),
            animationTime = f(0),
            animationDurationMs = 650L,
            infoTitle = "Wigo 1.0L Maintenance Specs",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem("Engine Oil", "3.1 Liters 0W-20 Full Synthetic (14mm Drain Bolt · 29–35 Nm)"),
                MAINTAINANCEActivity.InfoItem("Battery Size", "40B19L 12V Battery (10mm Terminal & Bracket Nuts)"),
                MAINTAINANCEActivity.InfoItem("Spark Plugs", "3× Long Reach Iridium Plugs (16mm / 5/8\" Hex · 18–24 Nm)")
            )
        ),

        WigoSlide(
            title = "Engine Bay Fasteners & Fluids",
            description = "Close-up inspection of 1KR-VE intake box, dipstick, and battery mounting.",
            eye = WigoVec3(-0.14f, 0.47f, 1.60f),
            lookAt = WigoVec3(0.26f,  0.29f,  -5.00f),
            boltSize = "10mm Airbox & Coil Bolts · 12mm Belt Tensioner",
            steps = listOf(
                ChecklistStep(
                    label = "Inspect Air Filter Housing & Clips",
                    info = "Verify airbox latches and intake duct clamp are sealed tightly.",
                    boltSize = "Spring Clips + 10mm Hex Intake Clamp Screw"
                ),
                ChecklistStep(
                    label = "Check Ignition Coils & Valve Cover",
                    info = "Ensure no oil seepage around the 3-cylinder valve cover perimeter.",
                    boltSize = "10mm Hex Ignition Coil & Valve Cover Bolts (M6)"
                ),
                ChecklistStep(
                    label = "Inspect Drive Belt Deflection",
                    info = "Check alternator/AC serpentine belt for cracks or fraying.",
                    boltSize = "12mm Adjusting & 14mm Alternator Pivot Bolts"
                )
            ),
            animationStartTime = f(0),
            animationTime = f(0),
            animationDurationMs = 650L,
            infoTitle = "Wigo 1.0L Maintenance Specs",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem("Engine Oil", "3.1 Liters 0W-20 Full Synthetic"),
                MAINTAINANCEActivity.InfoItem("Battery Size", "40B19L 12V Battery"),
                MAINTAINANCEActivity.InfoItem("Spark Plugs", "3× Long Reach Iridium Plugs")
            )
        ),

        WigoSlide(
            title = "Wheels, Brakes & Final Check",
            description = "Verify wheel lug security, brake fluid reservoir, and tire pressure.",
            eye = WigoVec3(-0.14f, 0.47f, 1.60f),
            lookAt = WigoVec3(0.26f,  0.29f,  -5.00f),
            boltSize = "21mm Wheel Lug Nuts (103 Nm) · 14mm Caliper Bolts",
            steps = listOf(
                ChecklistStep(
                    label = "Check Brake Fluid Reservoir",
                    info = "Confirm DOT 3/4 fluid sits between MIN and MAX lines.",
                    boltSize = "No bolts for Cap (Ref: 8mm/10mm Caliper Bleeder)"
                ),
                ChecklistStep(
                    label = "Verify Wheel Lug Nuts & Tire PSI",
                    info = "Inflate tires to door-jamb PSI (~32–36 PSI) and confirm all 4 lug nuts per wheel are tight.",
                    boltSize = "21mm Hex Wheel Lug Nuts (4×100 · Torque: 103 Nm)"
                ),
                ChecklistStep(
                    label = "Final Under-Hood Tool Check",
                    info = "Confirm no sockets, rags, or wrenches remain in the engine bay before closing hood.",
                    boltSize = "No bolts (Close hood firmly until latched)"
                )
            ),
            animationStartTime = f(0),
            animationTime = f(0),
            animationDurationMs = 650L,
            infoTitle = "Wigo 1.0L Maintenance Specs",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem("Wheel Lug Torque", "21mm Hex Lug Nuts — Torque to 103 Nm (76 ft-lb)"),
                MAINTAINANCEActivity.InfoItem("Front Caliper Slide Bolts", "14mm Hex Bolts — Torque to 34 Nm"),
                MAINTAINANCEActivity.InfoItem("Oil Drain Plug", "14mm Hex Bolt — Torque to 29–35 Nm")
            )
        ),
    )
)
