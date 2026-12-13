package com.example.automekaniko

private typealias ChangeOilSlide = MAINTAINANCEActivity.CameraSlide
private typealias ChangeOilVec3 = MAINTAINANCEActivity.Vec3

// CHANGE OIL - Engine Oil Maintenance

private fun f(frame: Int): Float = frame / 24f

val ChangeOilGuide = MaintenanceGuide(
    name = "Engine Oil & Filter Change",
    glbFile = "OilChange.glb",
    vehicleId = VehicleManager.VIOS.id,
    requiredTools = listOf(
        "Correct-size oil filter wrench (65mm cup or suitable strap wrench)",
        "14mm socket and ratchet (confirm drain-plug size for the vehicle)",
        "Oil drain pan",
        "Oil funnel",
        "Replacement oil filter specified for the vehicle",
        "Engine oil with the viscosity/specification stated in the owner's manual",
        "Replacement drain-plug washer, if required",
        "Gloves, safety glasses, and wheel chocks"
    ),
    estimatedTime = "30–45 mins",
    difficulty = "Moderate",
    prerequisites = listOf(
        "Park on firm, level ground, switch off the engine, engage the parking brake, and chock the wheels",
        "If the engine is warm, allow it to cool until it is safe to work around; avoid draining scalding-hot oil",
        "If lifting is necessary, use correctly rated jack stands on approved support points; never work under a vehicle supported only by a jack",
        "Prepare the correct oil and filter specifications using the owner's manual"
    ),
    slides = listOf(

        // 1. Overview
        ChangeOilSlide(
            title = "Engine Oil Change Overview",
            description = "This guide covers draining the old engine oil, replacing the oil filter, refilling with the specified oil, and checking the completed work.",
            eye = ChangeOilVec3(-0.09f, 0.54f, -0.86f),
            lookAt = ChangeOilVec3(0.00f, 0.30f, 0.00f),
            animationStartTime = f(0),
            animationTime = f(0),
            animationDurationMs = 700L,
            boltSize = "Main service points: drain plug and oil filter",
            steps = listOf(
                ChecklistStep(
                    label = "Drain the old engine oil",
                    info = "Position a drain pan below the oil pan, then remove the drain plug carefully.",
                    boltSize = "Drain-plug socket size: confirm for the vehicle"
                ),
                ChecklistStep(
                    label = "Replace the oil filter",
                    info = "Remove the used filter, prepare the new filter gasket, and install the replacement.",
                    boltSize = "Use the correctly fitting oil-filter wrench"
                ),
                ChecklistStep(
                    label = "Refill and inspect",
                    info = "Add the specified oil, run the engine briefly, check for leaks, and verify the level with the dipstick.",
                    boltSize = "Use the owner's-manual oil capacity and drain-plug torque"
                )
            )
        ),

        // 2. Overview (preparation)
        ChangeOilSlide(
            title = "Engine Oil Change Overview",
            description = "Before starting, make sure the vehicle is secure and all required tools, replacement parts, and fluids are ready.",
            eye = ChangeOilVec3(-0.09f, 0.54f, -0.86f),
            lookAt = ChangeOilVec3(0.00f, 0.30f, 0.00f),
            animationStartTime = f(0),
            animationTime = f(0),
            animationDurationMs = 700L,
            boltSize = "No fasteners are removed during preparation",
            steps = listOf(
                ChecklistStep(
                    label = "Park and secure the vehicle",
                    info = "Use firm, level ground, engage the parking brake, and place wheel chocks before beginning.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Switch off the engine and allow it to cool",
                    info = "The oil may drain more easily when warm, but it must not be hot enough to cause burns.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Prepare tools, oil, and replacement filter",
                    info = "Check the owner's manual for the correct oil specification, capacity, filter, and service procedure.",
                    boltSize = "Prepare the correct sockets and filter wrench"
                )
            )
        ),

        // 3. Locate Drain Plug
        ChangeOilSlide(
            title = "Locate the Oil Drain Plug",
            description = "Find the engine oil pan and identify the drain plug at its lowest accessible area.",
            eye = ChangeOilVec3(0.02f, 0.28f, -0.37f),
            lookAt = ChangeOilVec3(0.00f, 0.25f, -0.15f),
            animationStartTime = f(0),
            animationTime = f(0),
            animationDurationMs = 900L,
            boltSize = "Drain-plug size varies; verify before loosening",
            steps = listOf(
                ChecklistStep(
                    label = "Access the underside safely",
                    info = "Use a lift or properly rated jack stands at the vehicle's approved lifting points if additional clearance is needed.",
                    boltSize = "Undertray fasteners vary by vehicle"
                ),
                ChecklistStep(
                    label = "Identify the engine oil pan",
                    info = "Locate the metal oil sump beneath the engine. Do not confuse its drain plug with transmission or other fluid plugs.",
                    boltSize = "No bolts removed yet"
                ),
                ChecklistStep(
                    label = "Identify the oil drain plug",
                    info = "Locate the drain plug fitted to the oil pan and confirm that the drain pan can be placed directly below it.",
                    boltSize = "Use the exact socket size specified for the vehicle"
                )
            )
        ),

        // 4. Position the drain pan
        ChangeOilSlide(
            title = "Position the Oil Drain Pan",
            description = "Position the drain pan beneath the drain plug so it can catch the initial flow and the remaining used oil.",
            eye = ChangeOilVec3(0.02f, 0.28f, -0.37f),
            lookAt = ChangeOilVec3(0.00f, 0.25f, -0.15f),
            animationStartTime = f(0),
            animationTime = f(60),
            animationDurationMs = 700L,
            boltSize = "No bolts; position the drain pan before removing the plug",
            steps = listOf(
                ChecklistStep(
                    label = "Place the drain pan below the plug",
                    info = "Center the pan under the drain plug, leaving enough room to move it as the oil stream changes direction.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Allow for the initial oil flow",
                    info = "The oil may flow outward at an angle when the plug is first removed, so use a pan wide enough to catch splashes.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Check the surrounding area",
                    info = "Make sure the pan is stable and that you can reach the plug without placing any part of your body under an unsupported vehicle.",
                    boltSize = "No bolts"
                )
            )
        ),

        // 5. Loosen drain plug and drain oil
        ChangeOilSlide(
            title = "Drain the Used Engine Oil",
            description = "Loosen and remove the drain plug carefully, then allow the used engine oil to flow into the drain pan.",
            eye = ChangeOilVec3(0.02f, 0.23f, -0.37f),
            lookAt = ChangeOilVec3(0.00f, 0.35f, -0.15f),
            animationStartTime = f(70),
            animationTime = f(130),
            animationDurationMs = 1200L,
            boltSize = "Use the confirmed drain-plug socket size; inspect the sealing washer",
            steps = listOf(
                ChecklistStep(
                    label = "Loosen the drain plug",
                    info = "Turn it counter-clockwise with the correct socket or wrench. Keep the drain pan in position.",
                    boltSize = "Correct-size socket or box wrench"
                ),
                ChecklistStep(
                    label = "Remove the plug carefully",
                    info = "As the plug becomes loose, finish removing it carefully and keep your hand clear of the oil stream.",
                    boltSize = "Drain plug"
                ),
                ChecklistStep(
                    label = "Allow the old oil to drain",
                    info = "Wait until the flow slows to occasional drips. Avoid touching the hot oil or exhaust components.",
                    boltSize = "No bolts; allow sufficient drain time"
                ),
                ChecklistStep(
                    label = "Inspect the plug and washer",
                    info = "Check the drain-plug threads and sealing washer. Replace a damaged or single-use washer as specified.",
                    boltSize = "Replacement washer must match the drain plug"
                )
            )
        ),

        // 6. Replace oil filter
        ChangeOilSlide(
            title = "Remove the old Oil Filter",
            description = "Remove the used oil filter, prepare the replacement filter, and install it according to its instructions.",
            eye = ChangeOilVec3(0.02f, 0.23f, -0.37f),
            lookAt = ChangeOilVec3(0.00f, 0.35f, -0.15f),
            animationStartTime = f(140),
            animationTime = f(270),
            animationDurationMs = 1000L,
            boltSize = "Use a filter wrench that fits the installed filter",
            steps = listOf(
                ChecklistStep(
                    label = "Position the drain pan below the filter",
                    info = "Some oil will spill when the old filter is loosened, so keep the drain pan underneath.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Loosen and remove the old oil filter",
                    info = "Turn the filter counter-clockwise using a suitable filter wrench, then remove it carefully.",
                    boltSize = "Correct-size cup wrench or suitable strap wrench"
                ),
                ChecklistStep(
                    label = "Prepare the new filter gasket",
                    info = "Check that the old gasket came off with the old filter. Lightly coat the new filter's rubber gasket with clean engine oil.",
                    boltSize = "No bolts; lubricate the filter gasket"
                ),
                ChecklistStep(
                    label = "Install the replacement filter",
                    info = "Fit the new filter and tighten it using the filter manufacturer's instructions. Do not overtighten.",
                    boltSize = "Hand-tighten or use the specified filter torque"
                )
            )
        ),


        ChangeOilSlide(
            title = "Replace the Oil Filter with a new one",
            description = "Remove the used oil filter, prepare the replacement filter, and install it according to its instructions.",
            eye = ChangeOilVec3(0.02f, 0.23f, -0.37f),
            lookAt = ChangeOilVec3(0.00f, 0.35f, -0.15f),
            animationStartTime = f(280),
            animationTime = f(370),
            animationDurationMs = 1000L,
            boltSize = "Use a filter wrench that fits the installed filter",
            steps = listOf(
                ChecklistStep(
                    label = "Position the drain pan below the filter",
                    info = "Some oil will spill when the old filter is loosened, so keep the drain pan underneath.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Loosen and remove the old oil filter",
                    info = "Turn the filter counter-clockwise using a suitable filter wrench, then remove it carefully.",
                    boltSize = "Correct-size cup wrench or suitable strap wrench"
                ),
                ChecklistStep(
                    label = "Prepare the new filter gasket",
                    info = "Check that the old gasket came off with the old filter. Lightly coat the new filter's rubber gasket with clean engine oil.",
                    boltSize = "No bolts; lubricate the filter gasket"
                ),
                ChecklistStep(
                    label = "Install the replacement filter",
                    info = "Fit the new filter and tighten it using the filter manufacturer's instructions. Do not overtighten.",
                    boltSize = "Hand-tighten or use the specified filter torque"
                )
            )
        ),

        // 7. Install drain plug
        ChangeOilSlide(
            title = "Reinstall the Oil Drain Plug",
            description = "Reinstall the drain plug with a serviceable sealing washer and tighten it to the vehicle manufacturer's specification.",
            eye = ChangeOilVec3(0.02f, 0.23f, -0.37f),
            lookAt = ChangeOilVec3(0.00f, 0.35f, -0.15f),
            animationStartTime = f(380),
            animationTime = f(440),
            animationDurationMs = 700L,
            boltSize = "Drain-plug torque: use the vehicle service manual",
            steps = listOf(
                ChecklistStep(
                    label = "Fit the sealing washer",
                    info = "Install the correct new washer if the old one is damaged or the manufacturer specifies replacement.",
                    boltSize = "Washer matched to the drain plug"
                ),
                ChecklistStep(
                    label = "Thread the drain plug by hand",
                    info = "Start the plug by hand to help prevent cross-threading. It should turn smoothly.",
                    boltSize = "Drain plug; hand-start first"
                ),
                ChecklistStep(
                    label = "Tighten to the specified torque",
                    info = "Use a torque wrench and the exact torque value in the vehicle service manual. Do not guess or overtighten.",
                    boltSize = "Torque value: verify in the vehicle service manual"
                )
            )
        ),

        // 8. Open hood
        ChangeOilSlide(
            title = "Open and Secure the Hood",
            description = "Open and secure the hood to access the engine oil filler cap and dipstick.",
            eye = ChangeOilVec3(-0.00f, 0.54f, -0.62f),
            lookAt = ChangeOilVec3(0.00f, 0.20f, 0.00f),
            animationStartTime = f(450),
            animationTime = f(510),
            animationDurationMs = 800L,
            boltSize = "No bolts; use the hood release and support",
            steps = listOf(
                ChecklistStep(
                    label = "Pull the hood release",
                    info = "Operate the hood-release lever from inside the vehicle.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Release the safety latch",
                    info = "Move the secondary latch at the front edge of the hood, following the vehicle's design.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Raise and secure the hood",
                    info = "Use the hood prop rod or confirm that the hood struts hold it securely before working in the engine bay.",
                    boltSize = "No bolts"
                )
            )
        ),

        // 9. Remove oil cap
        ChangeOilSlide(
            title = "Remove the Oil Filler Cap",
            description = "Remove the engine oil filler cap to create the opening used for refilling the engine.",
            eye = ChangeOilVec3(0.04f, 0.48f, -0.34f),
            lookAt = ChangeOilVec3(0.07f, -1.18f, 0.80f),
            animationStartTime = f(520),
            animationTime = f(570),
            animationDurationMs = 800L,
            boltSize = "No bolts; hand-operated oil filler cap",
            steps = listOf(
                ChecklistStep(
                    label = "Locate the oil filler cap",
                    info = "Identify the cap marked with the engine-oil symbol or indicated in the owner's manual.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Clean around the filler opening",
                    info = "Wipe away dust and debris around the cap so contaminants do not fall into the engine.",
                    boltSize = "Clean lint-free cloth"
                ),
                ChecklistStep(
                    label = "Unscrew and remove the cap",
                    info = "Turn the cap counter-clockwise by hand and place it somewhere clean.",
                    boltSize = "No bolts; hand-twist cap"
                )
            )
        ),

        // 10. Add engine oil
        ChangeOilSlide(
            title = "Refill the Engine with New Oil",
            description = "Pour the correct engine oil through the filler opening, adding it gradually and using the owner's manual for the required capacity.",
            eye = ChangeOilVec3(0.04f, 0.48f, -0.34f),
            lookAt = ChangeOilVec3(0.07f, -1.18f, 0.80f),
            animationStartTime = f(575),
            animationTime = f(579),
            animationDurationMs = 1200L,
            boltSize = "No bolts; use a clean funnel",
            steps = listOf(
                ChecklistStep(
                    label = "Place a clean funnel in the filler opening",
                    info = "Make sure the funnel is clean and seated securely to prevent spills and contamination.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Pour in the specified engine oil",
                    info = "Use the viscosity and specification stated in the owner's manual. Add oil gradually rather than pouring the full capacity at once.",
                    boltSize = "Oil type and capacity: verify in the owner's manual"
                ),
                ChecklistStep(
                    label = "Check the dipstick level",
                    info = "Remove and wipe the dipstick, reinsert it fully, then remove it again to read the level. Add small amounts if needed and keep the level within the marked range.",
                    boltSize = "No bolts; dipstick check"
                )
            ),
            infoTitle = "Engine Oil Types and Selection",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem("What to Use", "Choose the viscosity grade and performance specification stated in the owner's manual."),
                MAINTAINANCEActivity.InfoItem("What NOT to Use", "Do not exceed the dipstick's maximum mark or use additives unless the vehicle manufacturer recommends them."),
                MAINTAINANCEActivity.InfoItem("Conventional Oil", "A conventional mineral-based engine oil. Use it only if it meets the vehicle's required specification.", R.drawable.conventionaloil),
                MAINTAINANCEActivity.InfoItem("Full Synthetic Oil", "A refined and engineered engine oil that can offer improved performance and protection when it meets the required specification.", R.drawable.fullysynthetic),
                MAINTAINANCEActivity.InfoItem("High Mileage Oil", "Formulated for engines with higher mileage. It must still meet the vehicle manufacturer's required viscosity and specification.", R.drawable.highmilleage)
            )
        ),

        // 11. Tighten oil cap
        ChangeOilSlide(
            title = "Reinstall the Oil Filler Cap",
            description = "After refilling and checking the oil level, reinstall the oil filler cap securely.",
            eye = ChangeOilVec3(0.04f, 0.48f, -0.34f),
            lookAt = ChangeOilVec3(0.07f, -1.18f, 0.80f),
            animationStartTime = f(520),
            animationTime = f(690),
            animationDurationMs = 700L,
            boltSize = "No bolts; hand-tighten the oil filler cap",
            steps = listOf(
                ChecklistStep(
                    label = "Remove the funnel",
                    info = "Carefully remove the funnel and wipe away any spilled oil around the filler opening.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Reinstall the oil filler cap",
                    info = "Place the cap squarely on the opening and turn it clockwise until it is properly seated.",
                    boltSize = "No bolts; hand-tighten"
                ),
                ChecklistStep(
                    label = "Confirm the cap is secure",
                    info = "Check that the cap is fully seated and that no tools or cloths have been left in the engine bay.",
                    boltSize = "No bolts"
                )
            )
        ),

        // 12. Close hood
        ChangeOilSlide(
            title = "Close and Secure the Hood",
            description = "Remove the hood support and close the hood securely before starting the engine.",
            eye = ChangeOilVec3(-0.09f, 0.54f, -0.86f),
            lookAt = ChangeOilVec3(0.00f, 0.30f, 0.00f),
            animationStartTime = f(700),
            animationTime = f(760),
            animationDurationMs = 0,
            boltSize = "No bolts; ensure the hood latch engages",
            steps = listOf(
                ChecklistStep(
                    label = "Check the engine bay",
                    info = "Make sure the oil cap and dipstick are installed and all tools, rags, and funnels are removed.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Stow the hood support",
                    info = "Return the prop rod to its retaining clip, if equipped.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Close and latch the hood",
                    info = "Lower the hood and confirm that the primary latch engages. Check that the hood is fully closed before starting the vehicle.",
                    boltSize = "No bolts"
                )
            )
        ),

        // 13. Start engine and circulate oil
        ChangeOilSlide(
            title = "Start the Engine and Check for Leaks",
            description = "Start the engine briefly so the new oil circulates through the engine and replacement filter, then check for leaks and verify the oil level.",
            eye = ChangeOilVec3(-0.09f, 0.54f, -0.86f),
            lookAt = ChangeOilVec3(0.00f, 0.30f, 0.00f),
            animationStartTime = f(760),
            animationTime = f(760),
            animationDurationMs = 1200L,
            boltSize = "Recheck the drain plug and oil filter for leaks",
            steps = listOf(
                ChecklistStep(
                    label = "Start the engine and check the oil-pressure warning",
                    info = "Let the engine idle briefly. The oil-pressure warning light should go out; if it stays on, switch off the engine immediately and investigate.",
                    boltSize = "No bolts"
                ),
                ChecklistStep(
                    label = "Inspect the drain plug and oil filter for leaks",
                    info = "With the engine running briefly, look for fresh oil leaks around both sealing areas. Keep clear of moving and hot components.",
                    boltSize = "Check drain plug and filter; do not overtighten"
                ),
                ChecklistStep(
                    label = "Switch off and recheck the oil level",
                    info = "Turn off the engine, wait a few minutes for oil to settle, then check the dipstick on level ground and top up gradually if needed.",
                    boltSize = "No bolts; dipstick verification"
                ),
                ChecklistStep(
                    label = "Dispose of used oil and filter responsibly",
                    info = "Transfer used oil to a sealed, suitable container and take it and the used filter to an appropriate collection or recycling facility. Never pour oil onto the ground or into drains.",
                    boltSize = "No bolts"
                )
            )
        )
    )
)
