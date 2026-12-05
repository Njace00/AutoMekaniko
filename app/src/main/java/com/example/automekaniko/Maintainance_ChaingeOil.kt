package com.example.automekaniko

private typealias ChangeOilSlide = MAINTAINANCEActivity.CameraSlide
private typealias ChangeOilVec3 = MAINTAINANCEActivity.Vec3

// CHANGE OIL - Engine Oil Maintenance

private fun f(frame: Int): Float = frame / 24f

val ChangeOilGuide = MaintenanceGuide(
    name = "Engine Oil & Filter Change",
    glbFile = "vios_engine-tutor-Wanimation_ChangeOil.glb",
    vehicleId = VehicleManager.VIOS.id,
    requiredTools = listOf(
        "Toptul 65mm / Strap Oil Filter Wrench",
        "Toptul 14mm Socket & Ratchet",
        "Oil Drain Pan",
        "Oil Funnel",
        "New Oil Filter",
        "New Engine Oil",
    ),
    estimatedTime = "30–45 mins",
    difficulty = "Moderate",
    prerequisites = listOf(
        "Park on level surface and engage handbrake",
        "Warm up engine for 2-3 mins so oil drains freely",
        "Wear nitrile gloves and safety glasses"
    ),
    slides = listOf(

        ChangeOilSlide(
            title = "Overview",
            description = "Prepare the vehicle and tools before changing the engine oil.",
            eye = ChangeOilVec3(-1.50f, 0.80f, -1.40f),
            lookAt = ChangeOilVec3(0.00f, 0.10f, 0.00f),
            animationStartTime = f(0),
            animationTime = f(0),
            animationDurationMs = 700L,
            boltSize = "14mm Oil Drain Bolt · 65mm (14-Flute) Filter Cup",
            steps = listOf(
                ChecklistStep(
                    label = "Park on a level surface",
                    info = "Ensures accurate oil level reading and vehicle stability.",
                    boltSize = "No bolts (Engage handbrake & wheel chocks)"
                ),
                ChecklistStep(
                    label = "Turn off the engine",
                    info = "Let it cool for at least 15 minutes to avoid burns from hot oil.",
                    boltSize = "No bolts (Cool-down safety wait)"
                ),
                ChecklistStep(
                    label = "Prepare oil drain pan and tools",
                    info = "You will need a 14mm socket wrench, 65mm oil filter cup wrench, and gloves.",
                    boltSize = "14mm Hex Socket + 65mm (14-Flute) Filter Wrench"
                ),
            )
        ),

        ChangeOilSlide(
            title = "Locate Drain Plug",
            description = "Locate the engine oil drain plug underneath the vehicle.",
            eye = ChangeOilVec3(0.20f, -0.20f, -0.90f),
            lookAt = ChangeOilVec3(0.00f, -0.30f, 0.00f),
            animationStartTime = f(5),
            animationTime = f(45),
            animationDurationMs = 900L,
            boltSize = "14mm Hex Drain Bolt (10mm Splash Shield if equipped)",
            steps = listOf(
                ChecklistStep(
                    label = "Lift the vehicle safely if necessary",
                    info = "Use jack stands if you are going fully underneath; never trust a jack alone.",
                    boltSize = "10mm Hex Bolts (Plastic undertray access cover, if equipped)"
                ),
                ChecklistStep(
                    label = "Place oil drain pan underneath",
                    info = "Position it slightly forward of the plug to catch the initial splash.",
                    boltSize = "No bolts (Position catch pan)"
                ),
                ChecklistStep(
                    label = "Locate the drain plug on the oil pan",
                    info = "It is the single bolt on the lowest part of the engine oil sump.",
                    boltSize = "14mm Hex Drain Plug Bolt (M12 × 1.25)"
                )
            )
        ),

        ChangeOilSlide(
            title = "Drain Old Oil",
            description = "Remove the drain plug and drain the old engine oil.",
            eye = ChangeOilVec3(0.15f, -0.18f, -0.75f),
            lookAt = ChangeOilVec3(0.00f, -0.25f, 0.00f),
            animationStartTime = f(50),
            animationTime = f(95),
            animationDurationMs = 1200L,
            boltSize = "14mm Hex Drain Plug Bolt (M12 × 1.25)",
            steps = listOf(
                ChecklistStep(
                    label = "Loosen the drain plug carefully",
                    info = "Use the 14mm wrench counter-clockwise to break it loose, then unscrew by hand.",
                    boltSize = "14mm Hex Socket / Box Wrench"
                ),
                ChecklistStep(
                    label = "Allow old oil to fully drain",
                    info = "Wait until the steady stream turns into slow drips.",
                    boltSize = "No bolts (5–10 min gravity drain)"
                ),
                ChecklistStep(
                    label = "Inspect the drain plug and washer",
                    info = "The crush washer should ideally be replaced every time.",
                    boltSize = "12mm ID Crush Washer (fits M12 × 1.25 14mm bolt)"
                )
            )
        ),

        ChangeOilSlide(
            title = "Replace Oil Filter",
            description = "Remove and replace the old oil filter.",
            eye = ChangeOilVec3(0.08f, 0.10f, -0.60f),
            lookAt = ChangeOilVec3(0.05f, 0.00f, 0.00f),
            animationStartTime = f(100),
            animationTime = f(150),
            animationDurationMs = 1000L,
            boltSize = "65mm (14-Flute) Filter Cup · 3/4\"-16 Thread",
            steps = listOf(
                ChecklistStep(
                    label = "Remove the old oil filter",
                    info = "Expect some oil to leak out when you loosen it counter-clockwise.",
                    boltSize = "65mm 14-Flute Oil Filter Cup (3/8\" ratchet drive)"
                ),
                ChecklistStep(
                    label = "Apply fresh oil to new filter gasket",
                    info = "Smear a bit of new oil on the rubber ring to ensure a good seal.",
                    boltSize = "No bolts (Lubricate rubber O-ring)"
                ),
                ChecklistStep(
                    label = "Install the new oil filter securely",
                    info = "Tighten by hand only (~3/4 turn after gasket contact; ~12–14 Nm).",
                    boltSize = "Hand-Tighten Only (3/4\"-16 UNF spin-on thread)"
                )
            )
        ),

        ChangeOilSlide(
            title = "Install Drain Plug",
            description = "Reinstall and tighten the oil drain plug properly.",
            eye = ChangeOilVec3(0.15f, -0.18f, -0.75f),
            lookAt = ChangeOilVec3(0.00f, -0.25f, 0.00f),
            animationStartTime = f(155),
            animationTime = f(190),
            animationDurationMs = 700L,
            boltSize = "14mm Hex Drain Bolt · Torque 30–37 Nm",
            steps = listOf(
                ChecklistStep(
                    label = "Install new drain plug washer if needed",
                    info = "Ensures a leak-free seal on the oil pan.",
                    boltSize = "12mm ID Crush Gasket on 14mm Drain Bolt"
                ),
                ChecklistStep(
                    label = "Thread the drain plug carefully",
                    info = "Always start clockwise by hand to avoid stripping the oil pan threads.",
                    boltSize = "14mm Hex Bolt (M12 × 1.25 — Hand-start)"
                ),
                ChecklistStep(
                    label = "Tighten to proper torque specification",
                    info = "Snug it up firmly with the wrench (approx 30–37 Nm / 22–27 ft-lb).",
                    boltSize = "14mm Hex Socket · Torque: 30–37 Nm"
                )
            )
        ),

        ChangeOilSlide(
            title = "Add New Engine Oil",
            description = "Refill the engine with the correct oil type and amount.",
            eye = ChangeOilVec3(0.05f, 0.45f, -0.85f),
            lookAt = ChangeOilVec3(0.00f, 0.20f, 0.00f),
            animationStartTime = f(195),
            animationTime = f(245),
            animationDurationMs = 1000L,
            boltSize = "No bolts (Hand-twist Oil Filler Cap)",
            steps = listOf(
                ChecklistStep(
                    label = "Open the oil filler cap",
                    info = "Located on top of the engine valve cover; unscrew counter-clockwise by hand.",
                    boltSize = "No bolts (Hand-twist threaded filler cap)"
                ),
                ChecklistStep(
                    label = "Pour the correct amount of oil",
                    info = "Check your manual; 3.5L with filter on Toyota Vios 1.3L 1NR-FE.",
                    boltSize = "No bolts (Use clean funnel)"
                ),
                ChecklistStep(
                    label = "Check oil level using dipstick",
                    info = "Pull it out, wipe, reinsert, and check it's at the 'Full' mark.",
                    boltSize = "No bolts (Pull-ring dipstick)"
                )
            ),
            infoTitle = "Types of Oil & Recommended",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem("What to Use", "Always use the viscosity grade (e.g., 0W-20 / 5W-30) specified in your owner's manual."),
                MAINTAINANCEActivity.InfoItem("What NOT to Use", "Do not use oil additives unless recommended by the manufacturer. Avoid mixing different oil types."),
                MAINTAINANCEActivity.InfoItem("Conventional Oil", "Standard motor oil made from refined crude oil. Provides basic protection.", R.drawable.conventionaloil),
                MAINTAINANCEActivity.InfoItem("Full Synthetic Oil", "Chemically engineered for higher performance and superior protection.", R.drawable.fullysynthetic),
                MAINTAINANCEActivity.InfoItem("High Mileage Oil", "Designed specifically for vehicles with over 75,000 miles.", R.drawable.highmilleage)
            )
        ),

        ChangeOilSlide(
            title = "Final Inspection",
            description = "Start the engine and inspect for leaks.",
            eye = ChangeOilVec3(-1.30f, 0.75f, -1.20f),
            lookAt = ChangeOilVec3(0.00f, 0.10f, 0.00f),
            animationStartTime = f(250),
            animationTime = f(300),
            animationDurationMs = 1200L,
            boltSize = "Verify 14mm Drain Bolt & Undertray (10mm)",
            steps = listOf(
                ChecklistStep(
                    label = "Start the engine",
                    info = "Let it run for a minute to circulate the new oil through the filter.",
                    boltSize = "No bolts (Check oil pressure light turns off)"
                ),
                ChecklistStep(
                    label = "Inspect for oil leaks",
                    info = "Check around the 14mm drain plug and the new filter for any drips, then reinstall any splash shield.",
                    boltSize = "Check 14mm Drain Bolt · Reinstall 10mm Splash Bolts"
                ),
                ChecklistStep(
                    label = "Recheck oil level after a few minutes",
                    info = "Oil level drops slightly after the filter fills up.",
                    boltSize = "No bolts (Dipstick verification)"
                ),
                ChecklistStep(
                    label = "Dispose of old oil properly",
                    info = "Bring it to a local auto parts store or recycling center.",
                    boltSize = "No bolts (Sealed waste container)"
                )
            )
        )
    )
)
