package com.example.automekaniko

private typealias ReplaceBatterySlide = MAINTAINANCEActivity.CameraSlide
private typealias ReplaceBatteryVec3 = MAINTAINANCEActivity.Vec3
private typealias ReplaceBatteryInfoItem = MAINTAINANCEActivity.InfoItem

private fun f(frame: Int): Float = frame / 24f

val BatteryReplacementGuide = MaintenanceGuide(
    name = "Battery Replacement",
    glbFile = "BatteryReplacement.glb",
    vehicleId = VehicleManager.VIOS.id,
    requiredTools = listOf(
        "Stanley / Toptul 10mm & 12mm Wrench/Sockets",
        "Wire Terminal Brush",
        "Heavy-Duty Safety Gloves",
        "New 12V Car Battery",
    ),
    estimatedTime = "20–25 mins",
    difficulty = "Moderate",
    prerequisites = listOf(
        "Ensure ignition and all electronics are OFF",
        "Always disconnect NEGATIVE (-) terminal first",
        "Do NOT allow metal tools to bridge positive terminal to frame"
    ),
    slides = listOf(
        ReplaceBatterySlide(
            title = "Car Overview",
            description = "Inspect engine compartment and locate the 12V battery tray.",
            eye = ReplaceBatteryVec3(-2.20f, 1.20f, -2.40f),
            lookAt = ReplaceBatteryVec3(0.00f, 0.20f, 0.00f),
            targetPartName = "Engine Bay & 12V Battery",
            targetPartLocationNote = "Located in the front engine compartment on the driver's side tray",
            boltSize = "10mm Terminal Nuts · 10mm/12mm Hold-Down Nuts",
            steps = listOf(
                ChecklistStep(
                    label = "Check vehicle positioning",
                    info = "Park on flat, level ground and engage emergency handbrake.",
                    boltSize = "No bolts (Safety prep)"
                ),
                ChecklistStep(
                    label = "Turn off engine & lights",
                    info = "Remove keys from ignition to prevent electrical spikes or battery sparks.",
                    boltSize = "No bolts (Electrical shutdown)"
                ),
                ChecklistStep(
                    label = "Ensure safety gear",
                    info = "Wear nitrile gloves and safety goggles; prepare 10mm & 12mm wrenches.",
                    boltSize = "Ref: 10mm Terminal Nuts & 10mm/12mm Bracket Nuts"
                )
            ),
            animationStartTime = f(1),
            animationTime = f(1),
            animationDurationMs = 700L,
            infoTitle = "12V Battery Basics",
            infoItems = listOf(
                ReplaceBatteryInfoItem("Battery Purpose", "Powers starter motor, ECM electronics, headlights, and cabin accessories."),
                ReplaceBatteryInfoItem("Average Lifespan", "3 to 5 years depending on climate, heat exposure, and driving habits.")
            )
        ),

        ReplaceBatterySlide(
            title = "Open The Hood",
            description = "Release the interior latch and secure the hood prop rod.",
            eye = ReplaceBatteryVec3(0.00f, 0.50f, -1.00f),
            lookAt = ReplaceBatteryVec3(0.00f, 0.20f, 0.00f),
            targetPartName = "Interior Hood Release Lever",
            targetPartLocationNote = "Located under dashboard on driver's side footwell",
            boltSize = "No bolts (Manual Hood Latch & Prop Rod)",
            steps = listOf(
                ChecklistStep(
                    label = "Pull interior hood release lever",
                    info = "Located under the left side of the dashboard near footwell.",
                    boltSize = "No bolts (Cable release lever)"
                ),
                ChecklistStep(
                    label = "Release safety latch under hood center",
                    info = "Reach under front edge of hood, press lever right/up.",
                    boltSize = "No bolts (Spring safety catch)"
                ),
                ChecklistStep(
                    label = "Secure hood with prop rod",
                    info = "Insert prop rod firmly into designated arrow hole.",
                    boltSize = "No bolts (Prop stay slot)"
                )
            ),
            animationStartTime = f(1),
            animationTime = f(60),
            animationDurationMs = 900L,
            infoTitle = "Pro Tip",
            infoItems = listOf(
                ReplaceBatteryInfoItem("Prop Rod Safety", "Ensure the prop rod is seated in its slot so hood cannot fall while working.")
            )
        ),

        ReplaceBatterySlide(
            title = "Loosen Terminal Connector Bolts",
            description = "Prepare terminal clamps for safe disconnection.",
            eye = ReplaceBatteryVec3(-0.12f, 0.34f, -0.56f),
            lookAt = ReplaceBatteryVec3(0.04f, -2.34f, 1.64f),
            targetPartName = "Battery Terminal Fasteners",
            targetPartLocationNote = "10mm clamping bolts on negative (-) and positive (+) battery posts",
            boltSize = "10mm Hex Clamping Nuts (2× M6 × 1.0)",
            steps = listOf(
                ChecklistStep(
                    label = "Inspect terminal clamps for corrosion",
                    info = "Look for white/blue powder or rust around terminal bolts.",
                    boltSize = "Ref: 2× 10mm Hex Terminal Clamp Nuts"
                ),
                ChecklistStep(
                    label = "Select 10mm wrench or socket",
                    info = "Ensure wrench fits snug to prevent rounding the bolt heads.",
                    boltSize = "10mm Box Wrench / 6-Point Socket"
                ),
                ChecklistStep(
                    label = "Spray penetrating oil if corroded",
                    info = "If bolts are seized, apply WD-40 or PB Blaster and wait 2 minutes.",
                    boltSize = "10mm Hex Nuts (M6 × 1.0 thread)"
                )
            ),
            animationStartTime = f(70),
            animationTime = f(100),
            animationDurationMs = 900L,
            infoTitle = "Terminal Care",
            infoItems = listOf(
                ReplaceBatteryInfoItem("Corrosion Cause", "White powder is lead sulfate / copper corrosion caused by acid vapor venting.")
            )
        ),

        ReplaceBatterySlide(
            title = "Remove the Negative First",
            description = "Always disconnect the negative (-) terminal first to prevent short circuits.",
            eye = ReplaceBatteryVec3(-0.12f, 0.34f, -0.56f),
            lookAt = ReplaceBatteryVec3(0.04f, -2.34f, 1.64f),
            targetPartName = "Negative (-) Battery Terminal",
            targetPartLocationNote = "Black cable clamp connected to negative (-) battery post",
            removeFirst = "Hood Prop & Safety Glasses",
            teardownPath = "Hood Latch ➔ Neg. Terminal (-) ➔ Pos. Terminal (+) ➔ Hold-down Bracket",
            boltSize = "10mm Hex Nut (Negative - Clamp)",
            steps = listOf(
                ChecklistStep(
                    label = "Loosen 10mm nut on negative clamp",
                    info = "Turn counter-clockwise 3–4 full turns until clamp expands.",
                    warning = "Always disconnect Negative (-) FIRST! Touching frame metal while loosening positive first creates a dangerous short circuit!",
                    boltSize = "10mm Hex Clamp Nut (1× M6 × 1.0)"
                ),
                ChecklistStep(
                    label = "Wiggle clamp free from negative post",
                    info = "Twist gently side-to-side while pulling upward.",
                    boltSize = "No bolts (Lift loosened clamp)"
                ),
                ChecklistStep(
                    label = "Isolate negative cable away from battery",
                    info = "Tuck cable behind battery tray so it cannot accidentally touch post.",
                    boltSize = "No bolts (Isolate cable lead)"
                )
            ),
            animationStartTime = f(120),
            animationTime = f(180),
            animationDurationMs = 180L,
            infoTitle = "Electrical Safety",
            infoItems = listOf(
                ReplaceBatteryInfoItem("Why Negative First?", "Disconnecting negative opens the ground path to the car body, eliminating spark risk if tools touch metal chassis.")
            )
        ),

        ReplaceBatterySlide(
            title = "Loosen Positive Terminal Bolt",
            description = "Prepare positive (+) terminal clamp for removal.",
            eye = ReplaceBatteryVec3(-0.12f, 0.34f, -0.56f),
            lookAt = ReplaceBatteryVec3(0.04f, -2.34f, 1.64f),
            targetPartName = "Positive (+) Terminal Bolt",
            targetPartLocationNote = "Red covered clamp on positive (+) battery post",
            removeFirst = "Negative (-) Terminal Cable",
            teardownPath = "Negative (-) Cable ➔ Positive (+) Terminal Bolt ➔ Hold-Down Bracket",
            boltSize = "10mm Hex Nut (Positive + Clamp)",
            steps = listOf(
                ChecklistStep(
                    label = "Flip back red plastic protective cover",
                    info = "Exposes the 10mm positive clamp nut.",
                    boltSize = "No bolts (Hinged plastic terminal boot)"
                ),
                ChecklistStep(
                    label = "Loosen 10mm positive terminal nut",
                    info = "Turn counter-clockwise until clamp expands freely.",
                    boltSize = "10mm Hex Clamp Nut (1× M6 × 1.0)"
                )
            ),
            animationStartTime = f(190),
            animationTime = f(220),
            animationDurationMs = 900L,
            infoTitle = "Terminal Identification",
            infoItems = listOf(
                ReplaceBatteryInfoItem("Positive (+) Markings", "Positive post is slightly larger in diameter than negative post and stamped with '+' or RED cover.")
            )
        ),

        ReplaceBatterySlide(
            title = "Remove Positive Terminal",
            description = "Disconnect and isolate positive (+) battery clamp.",
            eye = ReplaceBatteryVec3(-0.12f, 0.34f, -0.56f),
            lookAt = ReplaceBatteryVec3(0.04f, -2.34f, 1.64f),
            targetPartName = "Positive (+) Battery Terminal",
            targetPartLocationNote = "Red cable clamp connected to positive (+) post",
            removeFirst = "Negative (-) Terminal Cable",
            teardownPath = "Negative (-) ➔ Positive (+) ➔ Hold-down Bracket ➔ Old Battery",
            boltSize = "10mm Clamp Nut (Already Loosened)",
            steps = listOf(
                ChecklistStep(
                    label = "Wiggle and lift positive clamp off post",
                    info = "Pull straight up away from positive terminal.",
                    warning = "Avoid touching positive clamp to any metal engine components!",
                    boltSize = "10mm Clamp Nut (Verify loose before pulling)"
                ),
                ChecklistStep(
                    label = "Cover positive clamp with red shield",
                    info = "Prevents any stray voltage or static discharge.",
                    boltSize = "No bolts (Snap protective boot over clamp)"
                )
            ),
            animationStartTime = f(230),
            animationTime = f(290),
            animationDurationMs = 900L,
            infoTitle = "Pro Tip",
            infoItems = listOf(
                ReplaceBatteryInfoItem("Isolate Clamps", "Wrap clean rags over cable ends if battery replacement takes more than a few minutes.")
            )
        ),

        ReplaceBatterySlide(
            title = "Remove the Hold-Down Bracket",
            description = "Unbolt metal bracket securing battery to tray.",
            eye = ReplaceBatteryVec3(-0.12f, 0.34f, -0.56f),
            lookAt = ReplaceBatteryVec3(0.04f, -2.34f, 1.64f),
            targetPartName = "Battery Hold-Down Bracket",
            targetPartLocationNote = "Metal bar across top or base of battery held by 10mm J-hooks",
            removeFirst = "Both Terminal Clamps",
            teardownPath = "Terminal Clamps ➔ 10mm J-Hook Nuts ➔ Metal Crossbar",
            boltSize = "10mm Hex J-Hook Nuts (2×) / 12mm Base Bolt",
            steps = listOf(
                ChecklistStep(
                    label = "Unbolt two 10mm J-hook nuts",
                    info = "Loosen nuts until J-hooks can unlatch from tray bottom (some trays use a 12mm base wedge bolt).",
                    boltSize = "10mm Deep Socket / Wrench (2× M6 J-hook nuts)"
                ),
                ChecklistStep(
                    label = "Remove metal crossbar and J-hooks",
                    info = "Lift bracket away and set aside with bolts.",
                    boltSize = "No bolts (Unhook J-rods from tray slots)"
                )
            ),
            animationStartTime = f(300),
            animationTime = f(350),
            animationDurationMs = 900L,
            infoTitle = "Bracket Safety",
            infoItems = listOf(
                ReplaceBatteryInfoItem("Hold-Down Importance", "A loose battery vibrates, damaging internal lead plates and shorting cell walls.")
            )
        ),

        ReplaceBatterySlide(
            title = "Remove the Old Battery",
            description = "Lift the heavy old battery out of the engine tray.",
            eye = ReplaceBatteryVec3(-0.12f, 0.34f, -0.56f),
            lookAt = ReplaceBatteryVec3(0.04f, -2.34f, 1.64f),
            targetPartName = "Old 12V Battery",
            targetPartLocationNote = "Driver side battery tray in engine bay",
            removeFirst = "Hold-Down Bracket & Clamps",
            teardownPath = "Terminal Clamps ➔ Hold-Down Bracket ➔ Lift Battery Out",
            boltSize = "No bolts (Lift NS40L / Group 35 Battery Upright)",
            steps = listOf(
                ChecklistStep(
                    label = "Use carrying handle or grip base firmly",
                    info = "Batteries weigh 30–45 lbs (14–20 kg); keep back straight.",
                    warning = "Keep battery upright at all times! Tilting old lead-acid batteries can spill sulfuric acid!",
                    boltSize = "No bolts (Manual two-hand lift)"
                ),
                ChecklistStep(
                    label = "Lift battery straight out of tray",
                    info = "Set battery safely on ground away from vehicle.",
                    boltSize = "No bolts (Clear wiring harnesses)"
                ),
                ChecklistStep(
                    label = "Clean battery tray and corrosion",
                    info = "Use wire brush and baking soda solution to neutralize white acid crust.",
                    boltSize = "Ref: 12mm Tray Bolts (Only if removing plastic tray)"
                )
            ),
            animationStartTime = f(360),
            animationTime = f(490),
            animationDurationMs = 900L,
            infoTitle = "Recycling",
            infoItems = listOf(
                ReplaceBatteryInfoItem("Battery Core Return", "Old car batteries are 99% recyclable! Return old battery to auto shop for core deposit refund.")
            )
        ),

        ReplaceBatterySlide(
            title = "Install New Battery",
            description = "Place fresh battery into tray and secure hold-down bracket.",
            eye = ReplaceBatteryVec3(-0.12f, 0.34f, -0.56f),
            lookAt = ReplaceBatteryVec3(0.04f, -2.34f, 1.64f),
            targetPartName = "New 12V Battery",
            targetPartLocationNote = "Positioned in battery tray matching original terminal orientation",
            removeFirst = "Old Battery & Corroded Debris",
            teardownPath = "Clean Tray ➔ New Battery ➔ Hold-Down Bracket ➔ Positive (+) ➔ Negative (-)",
            boltSize = "10mm Hex J-Hook Nuts (2× · 5–7 Nm)",
            steps = listOf(
                ChecklistStep(
                    label = "Verify terminal orientation matches old battery",
                    info = "Ensure Positive (+) and Negative (-) terminals face correct cables.",
                    boltSize = "No bolts (Polarity check)"
                ),
                ChecklistStep(
                    label = "Lower new battery into tray",
                    info = "Ensure it sits flat and flush in plastic tray base.",
                    boltSize = "No bolts (Seat into tray lip)"
                ),
                ChecklistStep(
                    label = "Reinstall hold-down bracket & J-hooks",
                    info = "Tighten 10mm nuts until battery is firmly locked without bulging case.",
                    boltSize = "10mm Hex Nuts (2×) · Torque: 5–7 Nm"
                )
            ),
            animationStartTime = f(500),
            animationTime = f(560),
            animationDurationMs = 900L,
            infoTitle = "Battery Specs",
            infoItems = listOf(
                ReplaceBatteryInfoItem("CCA & Group Size", "Match Cold Cranking Amps (CCA) and Group Size (e.g. NS40L / Group 35) to factory owner's manual.")
            )
        ),

        ReplaceBatterySlide(
            title = "Re-Attach Positive Terminal",
            description = "Connect and tighten positive (+) terminal cable FIRST.",
            eye = ReplaceBatteryVec3(-0.12f, 0.34f, -0.56f),
            lookAt = ReplaceBatteryVec3(0.04f, -2.34f, 1.64f),
            targetPartName = "Positive (+) Battery Terminal",
            targetPartLocationNote = "Red cable clamp on positive (+) battery post",
            removeFirst = "New Battery Secured in Tray",
            teardownPath = "Hold-Down Bracket ➔ Positive (+) Terminal ➔ Negative (-) Terminal",
            boltSize = "10mm Hex Clamp Nut · Torque 5–7 Nm",
            steps = listOf(
                ChecklistStep(
                    label = "Clean positive post with wire terminal brush",
                    info = "Ensures 100% metal-to-metal electrical contact.",
                    boltSize = "No bolts (Wire post brush)"
                ),
                ChecklistStep(
                    label = "Push positive clamp all the way down post",
                    info = "Clamp should sit flush with post base.",
                    warning = "When reconnecting, ALWAYS attach POSITIVE (+) FIRST, then NEGATIVE (-) last!",
                    boltSize = "No bolts (Seat tapered post clamp)"
                ),
                ChecklistStep(
                    label = "Tighten 10mm positive clamp nut",
                    info = "Snug firmly (approx. 5–7 Nm) so clamp cannot twist by hand.",
                    boltSize = "10mm Hex Nut (1× M6) · Torque: 5–7 Nm"
                )
            ),
            animationStartTime = f(570),
            animationTime = f(630),
            animationDurationMs = 900L,
            infoTitle = "Contact Quality",
            infoItems = listOf(
                ReplaceBatteryInfoItem("Tight Clamp", "A loose positive terminal causes clicking starter solenoids, slow crank, or dead alternator charging.")
            )
        ),

        ReplaceBatterySlide(
            title = "Re-Attach Negative Terminal",
            description = "Connect negative (-) cable last to complete electrical circuit.",
            eye = ReplaceBatteryVec3(-0.12f, 0.34f, -0.56f),
            lookAt = ReplaceBatteryVec3(0.04f, -2.34f, 1.64f),
            targetPartName = "Negative (-) Battery Terminal",
            targetPartLocationNote = "Black cable clamp on negative (-) battery post",
            removeFirst = "Positive (+) Terminal Secured",
            teardownPath = "Positive (+) Terminal ➔ Negative (-) Terminal ➔ Ignition Test",
            boltSize = "10mm Hex Clamp Nut · Torque 5–7 Nm",
            steps = listOf(
                ChecklistStep(
                    label = "Clean negative post and clamp inside",
                    info = "Remove any oxidation or grease.",
                    boltSize = "No bolts (Wire post brush)"
                ),
                ChecklistStep(
                    label = "Push negative clamp onto post",
                    info = "A small spark is normal as electronics initialize.",
                    boltSize = "No bolts (Seat tapered post clamp)"
                ),
                ChecklistStep(
                    label = "Tighten 10mm negative clamp nut",
                    info = "Ensure clamp cannot move or rotate on post.",
                    boltSize = "10mm Hex Nut (1× M6) · Torque: 5–7 Nm"
                ),
                ChecklistStep(
                    label = "Apply dielectric grease or anti-corrosion spray",
                    info = "Protects terminals from future acid bloom.",
                    boltSize = "No bolts (Protective coating)"
                )
            ),
            animationStartTime = f(640),
            animationTime = f(670),
            animationDurationMs = 900L,
            infoTitle = "Final Verification",
            infoItems = listOf(
                ReplaceBatteryInfoItem("Test Ignition", "Start engine and check dashboard for battery warning light. Voltage should read 13.8V–14.4V with alternator running.")
            )
        )
    )
)
