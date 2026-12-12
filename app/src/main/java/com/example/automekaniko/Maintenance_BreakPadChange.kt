package com.example.automekaniko

private typealias BrakePadSlide = MAINTAINANCEActivity.CameraSlide
private typealias BrakePadVec3 = MAINTAINANCEActivity.Vec3
private typealias BrakePadInfoItem = MAINTAINANCEActivity.InfoItem

private fun f(frame: Int): Float = frame / 24f

val BreakPadReplacement = MaintenanceGuide(
    name = "Brake Pad Replacement",
    glbFile = "BreakPads_Replacement.glb",
    vehicleId = VehicleManager.VIOS.id,

    requiredTools = listOf(
        "Brembo / Advics Brake Pads",
        "21mm Lug Wrench",
        "Hydraulic Jack",
        "Jack Stands",
        "14mm Socket / Wrench (Caliper Slide Bolts)",
        "C-Clamp or Piston Compression Tool",
        "Brake Cleaner Spray",
        "High-Temp Brake Grease",
        "Torque Wrench",
    ),

    estimatedTime = "45–60 mins",
    difficulty = "Medium",

    prerequisites = listOf(
        "Park the vehicle on flat, level ground",
        "Engage the parking brake",
        "Turn off the engine and let the brakes cool completely",
        "Place wheel chocks behind the opposite wheels",
        "Have a new set of brake pads ready (replace both wheels on the same axle)"
    ),

    slides = listOf(

        // 1. VEHICLE OVERVIEW
        BrakePadSlide(
            title = "Vehicle Overview",
            description = "Before getting started, familiarize yourself with the brake assembly: the wheel, the brake disc (rotor), the caliper and the pads inside it. Make sure the vehicle is safely parked and your tools and new pads are ready.",

            eye = BrakePadVec3(-2.20f, 1.20f, -2.40f),
            lookAt = BrakePadVec3(0.00f, 0.20f, 0.00f),

            boltSize = "21mm Lug Nuts (103 Nm) · 14mm Caliper Slide Bolts (34 Nm)",

            steps = listOf(
                ChecklistStep(
                    label = "Inspect the brake assembly",
                    info = "Look through the wheel spokes at the pad thickness and rotor surface. Pads thinner than 6mm should be replaced.",
                    boltSize = "No bolts (Visual check)"
                ),
                ChecklistStep(
                    label = "Prepare your tools and new pads",
                    info = "Gather the lug wrench, jack, jack stands, C-clamp, brake cleaner and brake grease. Compare the new pads with the old ones to confirm they match.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Secure the vehicle",
                    info = "Park on level ground, engage the parking brake, turn off the engine and chock the opposite wheels to prevent movement.",
                    boltSize = "No bolts"
                )
            ),

            animationStartTime = f(0),
            animationTime = f(0),
            animationDurationMs = 700L,
            infoTitle = "Brake System Overview",
            infoItems = listOf(
                BrakePadInfoItem("What to Use", "Use pads that match your vehicle's specification (e.g. Brembo or Advics for the Toyota Vios)."),
                BrakePadInfoItem("What NOT to Use", "Do not mix different pad brands or compounds on the same axle."),
                BrakePadInfoItem("Replace in Pairs", "Always replace the pads on both wheels of the same axle to keep braking even."),
            ),
        ),

        BrakePadSlide(
            title = "Locate the Wheel",
            description = "Now take a closer look at the wheel you will be working on. Identify the lug nuts, the wheel studs behind them, and where the jack and jack stand will go. Knowing the layout first makes the next steps faster and safer.",

            eye = BrakePadVec3(-0.75f, 0.18f, -0.59f),
            lookAt = BrakePadVec3(10.00f, -0.55f, 1.98f),

            boltSize = "21mm Hex Wheel Lug Nuts (4×100)",

            steps = listOf(
                ChecklistStep(
                    label = "Locate the lug nuts",
                    info = "Find the four lug nuts holding the wheel to the hub. These are the nuts you will loosen first with the 21mm lug wrench.",
                    boltSize = "21mm Lug Nuts (4×)"
                ),
                ChecklistStep(
                    label = "Find the jacking point",
                    info = "Locate the designated jacking and support points near the wheel. Check your owner's manual if you are unsure, since the wrong spot can damage the body or let the car slip.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Check the area around the wheel",
                    info = "Make sure there is enough clear, level space around the wheel for the jack, jack stand and the removed tire.",
                    boltSize = "No bolts"
                )
            ),

            animationStartTime = f(0),
            animationTime = f(0),
            animationDurationMs = 700L,
        ),

        // 2. REMOVE THE LUG NUTS
        BrakePadSlide(
            title = "Remove the Lug Nuts",
            description = "Loosen the lug nuts while the tire is still touching the ground so the wheel doesn't spin. Then lift and support the vehicle before removing the nuts completely.",

            eye = BrakePadVec3(-0.75f, 0.18f, -0.59f),
            lookAt = BrakePadVec3(10.00f, -0.55f, 1.98f),

            boltSize = "21mm Hex Wheel Lug Nuts (4×100 · 103 Nm)",

            steps = listOf(
                ChecklistStep(
                    label = "Loosen the lug nuts",
                    info = "Fit the 21mm lug wrench on each nut and turn counterclockwise. Loosen them slightly, but don't remove them while the tire is on the ground.",
                    boltSize = "21mm Lug Nuts"
                ),
                ChecklistStep(
                    label = "Lift and support the vehicle",
                    info = "Raise the vehicle with the hydraulic jack at the designated jacking point, then place a jack stand under the support point. Never work under a car held only by a jack.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Completely remove the lug nuts",
                    info = "Once the vehicle is securely on the jack stand, remove the loosened nuts and keep them together for reinstallation.",
                    boltSize = "21mm Lug Nuts"
                )
            ),

            animationStartTime = f(0),
            animationTime = f(220),
            animationDurationMs = 700L,
            infoTitle = "Lug Nut Safety",
            infoItems = listOf(
                BrakePadInfoItem("What to Use", "Use a 21mm lug wrench or breaker bar. Loosen the nuts before lifting the vehicle."),
                BrakePadInfoItem("What NOT to Use", "Never use an impact gun to final-tighten the nuts, and never support the car with the jack alone."),
            ),
        ),

        // 3. REMOVE THE TIRE
        BrakePadSlide(
            title = "Remove the Tire",
            description = "With the lug nuts removed, pull the tire straight off the wheel hub. This exposes the brake disc and caliper.",

            eye = BrakePadVec3(-0.75f, 0.18f, -0.59f),
            lookAt = BrakePadVec3(10.00f, -0.55f, 1.98f),

            boltSize = "No bolts",

            steps = listOf(
                ChecklistStep(
                    label = "Hold the tire firmly",
                    info = "Grip both sides of the tire and keep your balance. Tires are heavier than they look.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Pull the tire outward",
                    info = "Slide the tire straight off the wheel studs without tilting or forcing it.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Set the tire aside",
                    info = "Lay the tire flat or against something stable so it can't roll away. Keep it nearby to use as an extra safety support under the car.",
                    boltSize = "No bolts"
                )
            ),

            animationStartTime = f(230),
            animationTime = f(280),
            animationDurationMs = 700L,
        ),

        // 4. PULL OUT THE CALIPER FROM THE DISC
        BrakePadSlide(
            title = "Pull out the Caliper from the Disc",
            description = "Unbolt the caliper and lift it off the brake disc. Support it so the brake hose doesn't hang under its weight.",

            eye = BrakePadVec3(-0.75f, 0.18f, -0.59f),
            lookAt = BrakePadVec3(10.00f, -0.55f, 1.98f),

            boltSize = "14mm Caliper Slide Bolts (34 Nm)",

            steps = listOf(
                ChecklistStep(
                    label = "Remove the caliper slide bolts",
                    info = "Use a 14mm wrench to unscrew the two slide bolts at the back of the caliper. You may need to hold the slide pin with a second wrench.",
                    boltSize = "14mm Caliper Slide Bolts"
                ),
                ChecklistStep(
                    label = "Lift the caliper off the disc",
                    info = "Gently wiggle the caliper and lift it up and away from the brake disc.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Support the caliper",
                    info = "Hang the caliper from the suspension spring with wire or a hook. Never let it dangle from the rubber brake hose.",
                    boltSize = "No bolts"
                )
            ),

            animationStartTime = f(290),
            animationTime = f(350),
            animationDurationMs = 700L,
            infoTitle = "Caliper Handling",
            infoItems = listOf(
                BrakePadInfoItem("What to Use", "Use a hook or wire to hang the caliper from the suspension."),
                BrakePadInfoItem("What NOT to Use", "Do not let the caliper hang from the brake hose. It can damage the hose and cause a leak."),
                BrakePadInfoItem("Brake Dust", "Spray brake cleaner on dust and avoid breathing it in. Never blow it off with compressed air."),
            ),
        ),

        // 5. REMOVE THE OLD BRAKE PADS
        BrakePadSlide(
            title = "Remove the Old Brake Pads",
            description = "Slide the worn pads out of the caliper bracket and inspect the disc. Compress the caliper piston so the thicker new pads will fit.",

            eye = BrakePadVec3(-0.75f, 0.18f, -0.59f),
            lookAt = BrakePadVec3(10.00f, -0.55f, 1.98f),

            boltSize = "Ref: 17mm Caliper Bracket Mounting Bolts",

            steps = listOf(
                ChecklistStep(
                    label = "Slide out the old pads",
                    info = "Pull both pads out of the caliper bracket. Note how the clips and any wear indicators are positioned.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Inspect the disc and pads",
                    info = "Deep grooves, rust ridges or uneven wear on the disc mean it may need resurfacing or replacing.",
                    boltSize = "No bolts (Visual check)"
                ),
                ChecklistStep(
                    label = "Compress the caliper piston",
                    info = "Use a C-clamp or compression tool to slowly push the piston back into the caliper. Watch the brake fluid level in the reservoir so it doesn't overflow.",
                    boltSize = "No bolts (C-clamp)"
                )
            ),

            animationStartTime = f(350),
            animationTime = f(430),
            animationDurationMs = 700L,
            infoTitle = "Pad Wear",
            infoItems = listOf(
                BrakePadInfoItem("Replace When", "Pads thinner than 1/4 inch (6mm), or if you hear squealing from the wear indicator."),
                BrakePadInfoItem("What NOT to Do", "Do not press the brake pedal while the caliper is off. The piston can pop out."),
                BrakePadInfoItem("Brake Fluid", "Pushing the piston back raises the fluid level. Remove a little only if it nears the MAX line."),
            ),
        ),

        // 6. PUT THE NEW BRAKE PADS
        BrakePadSlide(
            title = "Put the New Brake Pads",
            description = "Install the new pads in the bracket, facing the right way. Apply a thin layer of brake grease only to the contact points on the back of the pads and the bracket.",

            eye = BrakePadVec3(-0.75f, 0.18f, -0.59f),
            lookAt = BrakePadVec3(10.00f, -0.55f, 1.98f),

            boltSize = "No bolts",

            steps = listOf(
                ChecklistStep(
                    label = "Clean the bracket",
                    info = "Spray brake cleaner on the bracket and clip areas and wipe away dust and rust so the new pads slide freely.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Apply brake grease",
                    info = "Put a thin layer of high-temp brake grease on the pad backing plate edges and the bracket contact points. Keep it off the pad friction surface.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Install the new pads",
                    info = "Slide both new pads into the bracket with the wear indicator in the same position as the old ones. They should move freely without binding.",
                    boltSize = "No bolts"
                )
            ),

            animationStartTime = f(430),
            animationTime = f(510),
            animationDurationMs = 700L,
            infoTitle = "Installing New Pads",
            infoItems = listOf(
                BrakePadInfoItem("What to Use", "Use high-temperature brake grease on the metal contact points only."),
                BrakePadInfoItem("What NOT to Use", "Never get grease, oil or fingerprints on the pad surface or the disc. It reduces braking power."),
            ),
        ),

        // 7. PUT BACK THE CALIPER ON THE BRAKE DISC
        BrakePadSlide(
            title = "Put back the Caliper on the Brake Disc",
            description = "Lower the caliper over the new pads and the disc, then tighten the slide bolts to the specified torque.",

            eye = BrakePadVec3(-0.75f, 0.18f, -0.59f),
            lookAt = BrakePadVec3(10.00f, -0.55f, 1.98f),

            boltSize = "14mm Caliper Slide Bolts (34 Nm)",

            steps = listOf(
                ChecklistStep(
                    label = "Position the caliper",
                    info = "Carefully lower the caliper over the pads and disc. It should slide on easily since the piston is fully compressed.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Install the slide bolts",
                    info = "Thread both 14mm slide bolts in by hand first to avoid cross-threading.",
                    boltSize = "14mm Caliper Slide Bolts"
                ),
                ChecklistStep(
                    label = "Tighten to torque",
                    info = "Use the torque wrench to tighten the slide bolts to 34 Nm, provided this matches the manufacturer's specification for your vehicle.",
                    boltSize = "14mm Slide Bolts (34 Nm)"
                )
            ),

            animationStartTime = f(530),
            animationTime = f(590),
            animationDurationMs = 700L,
            infoTitle = "Caliper Torque",
            infoItems = listOf(
                BrakePadInfoItem("What to Use", "Use a torque wrench set to the specified slide bolt torque."),
                BrakePadInfoItem("What NOT to Use", "Do not overtighten or reuse damaged bolts. Check the slide pins move smoothly."),
            ),
        ),

        // 8. PUT BACK THE TIRE
        BrakePadSlide(
            title = "Put back the Tire",
            description = "Align the wheel with the studs and slide it onto the hub, then thread the lug nuts on by hand.",

            eye = BrakePadVec3(-0.75f, 0.18f, -0.59f),
            lookAt = BrakePadVec3(10.00f, -0.55f, 1.98f),

            boltSize = "21mm Lug Nuts",

            steps = listOf(
                ChecklistStep(
                    label = "Align the tire",
                    info = "Match the four mounting holes with the wheel studs.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Slide the tire into place",
                    info = "Push the tire inward until it sits flush against the hub with all four studs through the holes.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Install the lug nuts by hand",
                    info = "Thread all four lug nuts on by hand to avoid cross-threading. Don't apply the final torque yet.",
                    boltSize = "21mm Lug Nuts"
                )
            ),

            animationStartTime = f(610),
            animationTime = f(890),
            animationDurationMs = 700L,
        ),

        // 9. TIGHTEN THE LUG NUTS
        BrakePadSlide(
            title = "Tighten the Lug Nuts to the Recommended Torque",
            description = "Lower the vehicle and tighten the lug nuts in a star pattern with a torque wrench. Finally, pump the brake pedal before driving.",

            eye = BrakePadVec3(-0.75f, 0.18f, -0.59f),
            lookAt = BrakePadVec3(10.00f, -0.55f, 1.98f),

            boltSize = "21mm Hex Wheel Lug Nuts (4×100 · 103 Nm)",

            steps = listOf(
                ChecklistStep(
                    label = "Lower the vehicle",
                    info = "Raise it slightly with the jack, remove the jack stand, then slowly lower the vehicle until the tire touches the ground.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Tighten in a star pattern",
                    info = "Tighten the lug nuts diagonally, not in a circle, to 103 Nm, provided this matches the manufacturer's specification for your vehicle.",
                    boltSize = "21mm Lug Nuts (103 Nm)"
                ),
                ChecklistStep(
                    label = "Pump the brake pedal",
                    info = "With the engine off, press the brake pedal several times until it feels firm. This seats the pads against the disc.",
                    boltSize = "No bolts (Cabin pedal check)"
                ),
                ChecklistStep(
                    label = "Perform a final check",
                    info = "Confirm all lug nuts are tight, the brake fluid level is correct, and tools are removed. Test the brakes at low speed first.",
                    boltSize = "21mm Lug Nuts (103 Nm)"
                )
            ),

            animationStartTime = f(910),
            animationTime = f(1110),
            animationDurationMs = 700L,
            infoTitle = "After the Job",
            infoItems = listOf(
                BrakePadInfoItem("Bed-in Period", "New pads need about 200 km of gentle braking to bed in. Avoid hard stops at first."),
                BrakePadInfoItem("What NOT to Do", "Do not drive until the pedal feels firm. A soft pedal means something isn't seated correctly."),
                BrakePadInfoItem("Recheck", "Re-torque the lug nuts after the first short drive."),
            ),
        ),
    )
)