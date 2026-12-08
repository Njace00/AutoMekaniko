
package com.example.automekaniko

private typealias TireReplacementSlide = MAINTAINANCEActivity.CameraSlide
private typealias TireReplacementVec3 = MAINTAINANCEActivity.Vec3
private typealias TireReplacementInfoItem = MAINTAINANCEActivity.InfoItem

private fun f(frame: Int): Float = frame / 24f

val TireReplacementGuide = MaintenanceGuide(
    name = "Tire Replacement",
    glbFile = "Tire_Replacement.glb",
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
        "Park the vehicle on flat, level ground",
        "Engage the parking brake",
        "Turn off the engine",
        "Place wheel chocks behind the opposite wheels"
    ),

    slides = listOf(

        // 1. VEHICLE OVERVIEW
        TireReplacementSlide(
            title = "Vehicle Overview",
            description = "Before getting started, take a moment to familiarize yourself with the tire and the tools needed for replacement. Make sure your vehicle is safely parked and your replacement tire is ready.",

            eye = TireReplacementVec3(-2.20f, 1.20f, -2.40f),
            lookAt = TireReplacementVec3(0.00f, 0.20f, 0.00f),

            boltSize = "21mm Hex Wheel Lug Nuts (4×100 · 103 Nm)",

            steps = listOf(
                ChecklistStep(
                    label = "Inspect the tire",
                    info = "Check the tire that needs replacement and prepare a suitable replacement tire. Make sure the replacement is in good condition and properly inflated.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Prepare your tools",
                    info = "Gather your 21mm lug wrench, hydraulic jack, jack stands, and torque wrench. Having everything nearby will make the process easier.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Secure the vehicle",
                    info = "Park on level ground, engage the parking brake, turn off the engine, and place wheel chocks behind the opposite wheels to prevent unwanted movement.",
                    boltSize = "No bolts"
                )
            ),

            animationStartTime = f(0),
            animationTime = f(0),
            animationDurationMs = 700L,
        ),


        TireReplacementSlide(
            title = "Locate the Wheel",
            description = "Now take a closer look at the wheel you will be working on. Identify the lug nuts, the wheel studs behind them, and where the jack and jack stand will go. Knowing the layout first makes the next steps faster and safer.",

            eye = TireReplacementVec3(-0.55f, 0.11f, -0.34f),
            lookAt = TireReplacementVec3(10.00f, -0.15f, 1.98f),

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
        TireReplacementSlide(
            title = "Remove the Lug Nuts",
            description = "Start by loosening the lug nuts while the tire is still touching the ground. This keeps the wheel from spinning while you apply force. Once loosened, the vehicle can be safely lifted before completely removing the nuts.",

            eye = TireReplacementVec3(-0.55f, 0.11f, -0.34f),
            lookAt = TireReplacementVec3(10.00f, -0.15f, 1.98f),

            boltSize = "21mm Hex Wheel Lug Nuts (4×100 · 103 Nm)",

            steps = listOf(
                ChecklistStep(
                    label = "Loosen the lug nuts",
                    info = "Fit the 21mm lug wrench onto each lug nut and turn counterclockwise. Loosen all four nuts slightly, but do not remove them completely while the tire is still on the ground.",
                    boltSize = "21mm Lug Nuts"
                ),
                ChecklistStep(
                    label = "Lift and support the vehicle",
                    info = "Use the hydraulic jack at the designated jacking point to raise the vehicle. Place a properly rated jack stand at the designated support point and carefully transfer the vehicle's weight onto it.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Completely remove the lug nuts",
                    info = "Once the vehicle is securely supported by the jack stand, remove the loosened lug nuts completely. Keep them together in a safe place for reinstallation.",
                    boltSize = "21mm Lug Nuts"
                )
            ),

            animationStartTime = f(0),
            animationTime = f(230),
            animationDurationMs = 700L,
        ),

        // 3. GENTLY PULL THE TIRE
        TireReplacementSlide(
            title = "Gently Pull the Tire",
            description = "With all the lug nuts removed, the tire is ready to come off. Hold it firmly with both hands and carefully pull it straight outward from the wheel hub. Take your time, as the tire can be heavier than it looks.",

            eye = TireReplacementVec3(-0.55f, 0.11f, -0.34f),
            lookAt = TireReplacementVec3(10.00f, -0.15f, 1.98f),

            boltSize = "No bolts",

            steps = listOf(
                ChecklistStep(
                    label = "Hold the tire firmly",
                    info = "Grip both sides of the tire to maintain a secure hold. Make sure you are balanced and ready to support its weight.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Pull the tire outward",
                    info = "Carefully pull the tire straight toward you until it slides off the wheel studs. Avoid forcing or tilting it excessively.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Set the tire aside",
                    info = "Place the removed tire on a flat and stable surface where it cannot roll away. You can also inspect the exposed wheel hub for dirt or visible damage.",
                    boltSize = "No bolts"
                )
            ),

            animationStartTime = f(240),
            animationTime = f(305),
            animationDurationMs = 700L,
        ),

        // 4. PUT NEW TIRE
        TireReplacementSlide(
            title = "Put New Tire",
            description = "Now it's time to install the replacement tire! Align the mounting holes with the wheel studs and carefully slide the tire onto the wheel hub. Make sure it sits evenly before reinstalling the lug nuts.",

            eye = TireReplacementVec3(-0.55f, 0.11f, -0.34f),
            lookAt = TireReplacementVec3(10.00f, -0.15f, 1.98f),

            boltSize = "No bolts",

            steps = listOf(
                ChecklistStep(
                    label = "Align the replacement tire",
                    info = "Position the replacement tire in front of the wheel hub. Match the four mounting holes with their corresponding wheel studs.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Slide the tire into place",
                    info = "Carefully push the tire inward until it sits flush against the wheel hub. Make sure all four wheel studs pass through the mounting holes.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Install the lug nuts",
                    info = "Reinstall the four lug nuts and tighten them by hand first. Make sure each nut threads smoothly to avoid cross-threading. Do not apply the final torque yet.",
                    boltSize = "21mm Lug Nuts"
                )
            ),

            animationStartTime = f(330),
            animationTime = f(380),
            animationDurationMs = 700L,
        ),

        // 5. TIGHTEN LUG NUTS
        TireReplacementSlide(
            title = "Tighten Lug Nuts",
            description = "You're almost done! The final step is to properly tighten the lug nuts using a torque wrench. Follow a star-shaped tightening pattern to ensure the wheel is evenly secured to the hub.",

            eye = TireReplacementVec3(-0.55f, 0.11f, -0.34f),
            lookAt = TireReplacementVec3(10.00f, -0.15f, 1.98f),

            boltSize = "21mm Hex Wheel Lug Nuts (4×100 · 103 Nm)",

            steps = listOf(
                ChecklistStep(
                    label = "Lower the vehicle",
                    info = "Slightly raise the vehicle with the hydraulic jack to remove the load from the jack stand. Carefully remove the jack stand, then slowly lower the vehicle until the tire makes firm contact with the ground.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Set the torque wrench",
                    info = "Adjust the torque wrench to the specified wheel lug nut torque of 103 Nm, provided this matches the manufacturer's specification for your vehicle.",
                    boltSize = "103 Nm"
                ),
                ChecklistStep(
                    label = "Tighten in a star pattern",
                    info = "Tighten the lug nuts in a diagonal, alternating pattern instead of going around the wheel in a circle. Apply the specified torque to each lug nut to ensure the wheel is evenly secured.",
                    boltSize = "21mm Lug Nuts (103 Nm)"
                ),
                ChecklistStep(
                    label = "Perform a final check",
                    info = "Make sure all four lug nuts are properly tightened and the wheel is seated correctly. Remove the hydraulic jack and store your tools before driving.",
                    boltSize = "21mm Lug Nuts (103 Nm)"
                )
            ),

            animationStartTime = f(395),
            animationTime = f(495),
            animationDurationMs = 700L,
        ),
    )
)
