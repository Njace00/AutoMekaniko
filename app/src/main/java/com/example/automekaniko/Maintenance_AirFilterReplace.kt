package com.example.automekaniko

private typealias AirFilterSlide = MAINTAINANCEActivity.CameraSlide
private typealias AirFilterVec3 = MAINTAINANCEActivity.Vec3
private typealias AirFilterInfoItem = MAINTAINANCEActivity.InfoItem

private fun f(frame: Int): Float = frame / 24f

val AirFilterReplacementGuide = MaintenanceGuide(
    name = "Air Filter Replacement",
    glbFile = "Engine Air Filter Replacement.glb",
    vehicleId = VehicleManager.VIOS.id,
    requiredTools = listOf(
        "Stanley / Toptul 10mm Socket & Flathead",
        "New Engine Air Filter",
        "Clean Shop Towel",
    ),
    estimatedTime = "10–15 mins",
    difficulty = "Easy",
    prerequisites = listOf(
        "Turn off engine and remove keys from ignition",
        "Pop open the hood and secure with prop rod"
    ),
    slides = listOf(
        AirFilterSlide(
            title = "Vehicle Overview",
            description = "Before starting, take a look at the engine bay and locate the air intake system.",
            eye = AirFilterVec3(-2.20f, 1.20f, -2.40f),
            lookAt = AirFilterVec3(0.00f, 0.20f, 0.00f),
            boltSize = "Spring Clips (2–4×) or 10mm Airbox Bolts",
            steps = listOf(
                ChecklistStep(
                    label = "Park on level ground and turn off the engine",
                    info = "Prevents the vehicle from rolling and ensures safety during inspection.",
                    boltSize = "No bolts (Safety prep)"
                ),
                ChecklistStep(
                    label = "Let the engine bay cool down",
                    info = "The intake area can get hot; wait at least 15-20 minutes.",
                    boltSize = "No bolts (Cool-down wait)"
                ),
                ChecklistStep(
                    label = "Locate the air intake hose and air filter box",
                    info = "Look for a large black plastic box connected to a thick rubber hose.",
                    boltSize = "Ref: Spring Clips or 10mm Housing Bolts"
                )
            ),
            animationStartTime = f(1),
            animationTime = f(1),
            animationDurationMs = 650L
        ),
        AirFilterSlide(
            title = "Locate the Air Filter Box",
            description = "Identify the air filter housing and the ducting that connects it to the engine.",
            eye = AirFilterVec3(-0.01f, 0.55f, -1.65f),
            lookAt = AirFilterVec3(-0.01f, 0.10f, 0.00f),
            boltSize = "10mm Hose Clamp Bolt & Spring Clips",
            steps = listOf(
                ChecklistStep(
                    label = "Trace the intake hose from the throttle body",
                    info = "Follow the thick hose back from the engine to the plastic box.",
                    boltSize = "Ref: 10mm Hex Hose Clamp Screw"
                ),
                ChecklistStep(
                    label = "Find the air filter box near the fender",
                    info = "It is usually located on the driver or passenger side corner of the engine bay.",
                    boltSize = "No bolts (Visual identification)"
                ),
                ChecklistStep(
                    label = "Check surrounding clips and hose clamps",
                    info = "Identify how the lid is secured—usually by 2 to 4 metal clips or 10mm captive bolts.",
                    boltSize = "Spring Clips (2–4×) or 10mm Captive Bolts"
                )
            ),
            animationStartTime = f(1),
            animationTime = f(60),
            animationDurationMs = 650L
        ),
        AirFilterSlide(
            title = "Open the Air Filter Box",
            description = "Release the retaining clips and lift the cover to access the filter element.",
            eye = AirFilterVec3(-0.080f, 0.42f, -0.74f),
            lookAt = AirFilterVec3(-0.26f, -0.42f, 0.24f),
            boltSize = "Spring Clips / 10mm Captive Bolts",
            steps = listOf(
                ChecklistStep(
                    label = "Unclip or unscrew the air box latches",
                    info = "Flip open metal spring clips by hand, or loosen 10mm captive lid bolts if bolted.",
                    boltSize = "Spring Clips or 10mm Hex Socket"
                ),
                ChecklistStep(
                    label = "Disconnect any sensor wiring on the cover",
                    info = "If there is a MAF wire going into the box, press the tab and pull it out gently.",
                    boltSize = "No bolts (Push-tab harness connector)"
                ),
                ChecklistStep(
                    label = "Lift the cover away from the housing",
                    info = "If the intake hose is tight, slightly loosen the 10mm hose clamp for extra flex.",
                    boltSize = "10mm Hose Clamp Screw (optional if hose is tight)"
                ),
                ChecklistStep(
                    label = "Set the cover aside without straining the hose",
                    info = "Rest it against a stable part of the engine bay if it's still attached to the hose.",
                    boltSize = "No bolts (Rest housing lid safely)"
                )
            ),
            animationStartTime = f(70),
            animationTime = f(125),
            animationDurationMs = 650L,
            infoTitle = "Air Filter Box Basics",
            infoItems = listOf(
                AirFilterInfoItem("What to Use", "Use a clean rag to wipe dust from the housing before opening it fully."),
                AirFilterInfoItem("What NOT to Use", "Never force a latch open; a stuck clip usually just needs to be pressed at a different angle."),
                AirFilterInfoItem("Sensors", "Some housings have a mass airflow sensor connector — unplug it gently before removing the cover."),
                AirFilterInfoItem("Housing Condition", "Check the housing for cracks or a torn gasket while it's open.")
            )
        ),
        AirFilterSlide(
            title = "Remove the Old Air Filter",
            description = "Take out the old filter element and inspect it before installing the replacement.",
            eye = AirFilterVec3(-0.080f, 0.42f, -0.74f),
            lookAt = AirFilterVec3(-0.26f, -0.42f, 0.24f),
            boltSize = "No bolts (Drop-in Filter Element)",
            steps = listOf(
                ChecklistStep(
                    label = "Lift the old filter straight out of the housing",
                    info = "Note which side is facing up so you install the new one correctly.",
                    boltSize = "No bolts (Lift rubber-rimmed element by hand)"
                ),
                ChecklistStep(
                    label = "Check for dirt, debris, or discoloration",
                    info = "Leaves, bugs, or gray/black soot mean the filter is clogged.",
                    boltSize = "No bolts (Visual inspection)"
                ),
                ChecklistStep(
                    label = "Hold it up to light to check airflow blockage",
                    info = "If you can't see light through the pleats, it's time for a change.",
                    boltSize = "No bolts (Light test)"
                ),
                ChecklistStep(
                    label = "Wipe out any dust left inside the housing",
                    info = "Use a damp cloth to clean the bottom part of the box where the fresh air enters.",
                    boltSize = "No bolts (Damp shop towel)"
                )
            ),
            animationStartTime = f(140),
            animationTime = f(310),
            animationDurationMs = 1500L,
            infoTitle = "Inspecting the Old Filter",
            infoItems = listOf(
                AirFilterInfoItem("What to Use", "Use a shop vacuum or damp cloth to clean loose dust from the housing interior."),
                AirFilterInfoItem("What NOT to Use", "Do not use compressed air to blow debris further into the intake tract."),
                AirFilterInfoItem("Visual Check", "A filter that looks dark, clogged, or lets little light through should be replaced."),
                AirFilterInfoItem("Replacement Interval", "Most manufacturers recommend replacing the air filter every 12,000–15,000 km.")
            )
        ),
        AirFilterSlide(
            title = "Install the New Air Filter",
            description = "Seat the new filter into the housing, making sure it fits snugly and sealed.",
            eye = AirFilterVec3(-0.080f, 0.42f, -0.74f),
            lookAt = AirFilterVec3(-0.26f, -0.42f, 0.24f),
            boltSize = "No bolts (Press-fit Perimeter Gasket)",
            steps = listOf(
                ChecklistStep(
                    label = "Check the new filter's orientation before placing it",
                    info = "The rubber seal usually faces upward or fits into a specific groove.",
                    boltSize = "No bolts (Match corner keyway)"
                ),
                ChecklistStep(
                    label = "Set the new filter squarely into the housing",
                    info = "Make sure the corners match the shape of the box.",
                    boltSize = "No bolts (Drop-in fit)"
                ),
                ChecklistStep(
                    label = "Ensure the rubber edge forms a complete seal",
                    info = "There should be no gaps where unfiltered air could leak past.",
                    boltSize = "No bolts (Perimeter gasket check)"
                ),
                ChecklistStep(
                    label = "Confirm it sits flush with no gaps",
                    info = "Press down on the edges to seat the gasket firmly.",
                    boltSize = "No bolts (Hand-press edges)"
                )
            ),
            animationStartTime = f(315),
            animationTime = f(360),
            animationDurationMs = 650L,
            infoTitle = "Choosing an Air Filter",
            infoItems = listOf(
                AirFilterInfoItem("What to Use", "Use the OEM-specified filter size and type for the vehicle model."),
                AirFilterInfoItem("What NOT to Use", "Avoid ill-fitting aftermarket filters that leave gaps around the seal."),
                AirFilterInfoItem("Paper Filter", "Standard disposable paper element. Affordable and effective for most driving.", R.drawable.conventionaloil),
                AirFilterInfoItem("Foam/Oiled Filter", "Reusable and washable, often used in performance setups.", R.drawable.fullysynthetic),
                AirFilterInfoItem("High-Flow Filter", "Designed for increased airflow, may need more frequent cleaning.", R.drawable.highmilleage)
            )
        ),
        AirFilterSlide(
            title = "Close the Box and Verify",
            description = "Reinstall the cover, reconnect any wiring, and confirm everything is secure.",
            eye = AirFilterVec3(-0.080f, 0.42f, -0.74f),
            lookAt = AirFilterVec3(-0.26f, -0.42f, 0.24f),
            boltSize = "Spring Clips / 10mm Bolts (~5 Nm)",
            steps = listOf(
                ChecklistStep(
                    label = "Place the cover back onto the housing",
                    info = "Align the hinge tabs first before lowering the front of the lid.",
                    boltSize = "No bolts (Seat rear plastic hinge tabs)"
                ),
                ChecklistStep(
                    label = "Reconnect any sensor wiring",
                    info = "Push the connector in until it clicks to ensure a solid connection.",
                    boltSize = "No bolts (Push-click harness)"
                ),
                ChecklistStep(
                    label = "Re-clip or re-screw the latches shut",
                    info = "Snap spring clips shut, or snug 10mm housing bolts & hose clamp.",
                    boltSize = "Spring Clips or 10mm Hex Socket (~5 Nm)"
                ),
                ChecklistStep(
                    label = "Start the engine and check for unusual intake noise",
                    info = "Listen for whistling or sucking sounds that might indicate a leak.",
                    boltSize = "No bolts (Acoustic seal check)"
                )
            ),
            animationStartTime = f(360),
            animationTime = f(380),
            animationDurationMs = 650L,
            infoTitle = "Final Checks",
            infoItems = listOf(
                AirFilterInfoItem("What to Use", "Double-check every clip is fully latched to keep the housing airtight."),
                AirFilterInfoItem("What NOT to Use", "Never run the engine with the air box cover off; unfiltered debris can damage the engine."),
                AirFilterInfoItem("Seal Check", "A properly seated cover should show no gaps around its edge."),
                AirFilterInfoItem("Sound Check", "A hissing or whistling sound after startup may mean the housing isn't sealed properly.")
            )
        ),
    )
)
