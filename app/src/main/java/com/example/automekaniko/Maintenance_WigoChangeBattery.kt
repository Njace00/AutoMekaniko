package com.example.automekaniko

private typealias WigoSlide = MAINTAINANCEActivity.CameraSlide
private typealias WigoVec3 = MAINTAINANCEActivity.Vec3

private fun f(frame: Int): Float = frame / 24f

val WigoChangeBattery = MaintenanceGuide(
    name = "Battery Replacement",
    glbFile = "wigochangebattery.glb",
    vehicleId = VehicleManager.WIGO.id,

    requiredTools = listOf(
        "Compatible Replacement Battery",
        "10mm Wrench or Socket (Verify Fitment)",
        "Ratchet and Socket for Battery Hold-Down (Verify Fitment)",
        "Battery Terminal Cleaning Brush",
        "Microfiber Cloth",
        "Safety Gloves and Protective Eyewear"
    ),

    estimatedTime = "15–20 mins",
    difficulty = "Easy",

    prerequisites = listOf(
        "Park Toyota Wigo on flat, level ground",
        "Set the parking brake and turn off the ignition",
        "Turn off all electrical accessories and remove the key",
        "Wear protective gloves and safety eyewear",
        "Remove metal jewelry before handling the battery",
        "Verify the replacement battery's size, capacity, polarity, and terminal layout"
    ),

    slides = listOf(

        // SLIDE 1
        WigoSlide(
            title = "Battery Replacement Overview",
            description = "Identify the Toyota Wigo battery and its main components before beginning the replacement procedure.",
            eye = WigoVec3(-0.02f, 0.17f, 0.60f),
            lookAt = WigoVec3(0.00f, 0.15f, 0.00f),

            boltSize = "10mm Terminal Clamps · Battery Hold-Down Fasteners (Verify Fitment)",

            steps = listOf(
                ChecklistStep(
                    label = "Locate the Battery",
                    info = "Identify the battery installed in the engine compartment and take note of its position and orientation.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Identify the Battery Terminals",
                    info = "Locate the positive (+) and negative (-) terminals. Check their markings before disconnecting anything.",
                    boltSize = "Terminal Clamp Fasteners (Verify Size)"
                ),
                ChecklistStep(
                    label = "Check the Replacement Battery",
                    info = "Compare the replacement battery with the original. Confirm that its dimensions, capacity, polarity, and terminal arrangement are compatible.",
                    boltSize = "No bolts required"
                )
            ),

            animationStartTime = f(0),
            animationTime = f(0),
            animationDurationMs = 650L,

            infoTitle = "Battery Replacement Information",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem(
                    "Battery Voltage",
                    "12V Automotive Battery"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Battery Compatibility",
                    "Check the original battery label and vehicle owner's manual"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Terminal Identification",
                    "Positive (+) and Negative (-)"
                )
            )
        ),

        // SLIDE 2
        WigoSlide(
            title = "Open and Secure the Hood",
            description = "Open the engine compartment to access the battery and prepare the work area for replacement.",

            eye = WigoVec3(0.06f, 0.14f, 0.23f),
            lookAt = WigoVec3(-0.28f, -1.24f, -1.71f),

            boltSize = "Hood Release and Support Mechanism",

            steps = listOf(
                ChecklistStep(
                    label = "Release the Hood",
                    info = "Pull the hood release lever inside the vehicle, then release the secondary safety latch at the front of the hood.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Raise and Secure the Hood",
                    info = "Lift the hood fully and secure it using the hood support rod, if equipped.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Inspect the Battery Area",
                    info = "Locate the battery and ensure there is enough working space to safely access its terminals and mounting bracket.",
                    boltSize = "No bolts required"
                )
            ),

            animationStartTime = f(0),
            animationTime = f(60),
            animationDurationMs = 650L,

            infoTitle = "Before Disconnecting the Battery",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem(
                    "Ignition",
                    "Turned Off"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Electrical Accessories",
                    "All Switched Off"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Work Area",
                    "Keep metal tools away from exposed battery terminals"
                )
            )
        ),

        // SLIDE 3
        WigoSlide(
            title = "Disconnect the Battery Terminals",
            description = "Disconnect the negative terminal first, followed by the positive terminal, to reduce the risk of accidental short circuits.",

            eye = WigoVec3(0.06f, 0.14f, 0.23f),
            lookAt = WigoVec3(-0.28f, -1.24f, -1.71f),

            boltSize = "Terminal Clamp Fasteners (Verify Socket or Wrench Size)",

            steps = listOf(
                ChecklistStep(
                    label = "Disconnect the Negative Terminal (-)",
                    info = "Loosen the negative terminal clamp and carefully lift the connector away from the battery post. Keep it from accidentally touching the terminal again.",
                    boltSize = "Negative Terminal Clamp Fastener"
                ),
                ChecklistStep(
                    label = "Disconnect the Positive Terminal (+)",
                    info = "After the negative terminal is disconnected, loosen the positive terminal clamp and remove the connector from the battery post.",
                    boltSize = "Positive Terminal Clamp Fastener"
                ),
                ChecklistStep(
                    label = "Keep Both Connectors Clear",
                    info = "Position the disconnected cables away from the battery terminals to prevent accidental contact during removal.",
                    boltSize = "No additional bolts required"
                )
            ),

            animationStartTime = f(70),
            animationTime = f(340),
            animationDurationMs = 650L,

            infoTitle = "Battery Disconnection Sequence",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem(
                    "First",
                    "Negative Terminal (-)"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Second",
                    "Positive Terminal (+)"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Important",
                    "Never allow a tool to bridge the positive terminal and vehicle body"
                )
            )
        ),

        // SLIDE 4
        WigoSlide(
            title = "Remove and Replace the Battery",
            description = "Remove the battery hold-down bracket, carefully lift out the old battery, and install a compatible replacement.",

            eye = WigoVec3(0.06f, 0.14f, 0.23f),
            lookAt = WigoVec3(-0.28f, -1.24f, -1.71f),

            boltSize = "Battery Hold-Down Fasteners (Verify Fitment)",

            steps = listOf(
                ChecklistStep(
                    label = "Remove the Battery Hold-Down",
                    info = "Loosen and remove the fasteners securing the battery hold-down bracket. Keep the hardware in a safe place.",
                    boltSize = "Hold-Down Fasteners (Verify Size)"
                ),
                ChecklistStep(
                    label = "Lift Out the Old Battery",
                    info = "Carefully lift the battery out of its tray. Batteries can be heavy, so maintain a secure grip and avoid tilting or dropping it.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Inspect the Battery Tray",
                    info = "Check the battery tray and hold-down bracket for corrosion, dirt, or damage. Clean the area before installing the replacement.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Install the Replacement Battery",
                    info = "Place the compatible replacement battery into the tray with its positive and negative terminals correctly oriented.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Secure the Battery",
                    info = "Reinstall the hold-down bracket and tighten its fasteners according to the vehicle manufacturer's specifications.",
                    boltSize = "Battery Hold-Down Fasteners"
                )
            ),

            animationStartTime = f(360),
            animationTime = f(490),
            animationDurationMs = 650L,

            infoTitle = "Battery Installation Reminders",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem(
                    "Battery Position",
                    "Ensure the battery sits properly on the tray"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Terminal Orientation",
                    "Match the positive and negative terminal positions"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Hold-Down",
                    "Secure the battery without overtightening"
                )
            )
        ),

        // SLIDE 5
        WigoSlide(
            title = "Connect the Positive Terminal",
            description = "Reconnect the positive (+) battery terminal first and ensure the connector is properly seated and secured.",

            eye = WigoVec3(0.06f, 0.14f, 0.23f),
            lookAt = WigoVec3(-0.28f, -1.24f, -1.71f),

            boltSize = "Positive Terminal Clamp Fastener",

            steps = listOf(
                ChecklistStep(
                    label = "Identify the Positive Terminal",
                    info = "Locate the positive (+) battery post and the corresponding positive cable connector.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Attach the Positive Connector",
                    info = "Place the positive cable connector onto the positive battery post. Ensure it is seated correctly.",
                    boltSize = "Positive Terminal Clamp Fastener"
                ),
                ChecklistStep(
                    label = "Tighten the Positive Clamp",
                    info = "Secure the positive terminal clamp according to the manufacturer's specifications. Do not overtighten.",
                    boltSize = "Positive Terminal Clamp Fastener"
                )
            ),

            animationStartTime = f(500),
            animationTime = f(570),
            animationDurationMs = 650L,

            infoTitle = "Positive Terminal Connection",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem(
                    "Connection Order",
                    "Positive (+) First"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Terminal Fit",
                    "Connector must sit securely on the battery post"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Fastening",
                    "Follow the manufacturer's tightening specifications"
                )
            )
        ),

        // SLIDE 6
        WigoSlide(
            title = "Connect the Negative Terminal",
            description = "Reconnect the negative (-) battery terminal last, then perform a final inspection to ensure the battery is properly installed.",

            eye = WigoVec3(0.06f, 0.14f, 0.23f),
            lookAt = WigoVec3(-0.28f, -1.24f, -1.71f),

            boltSize = "Negative Terminal Clamp Fastener",

            steps = listOf(
                ChecklistStep(
                    label = "Attach the Negative Connector",
                    info = "Place the negative cable connector onto the negative (-) battery post and ensure it is seated correctly.",
                    boltSize = "Negative Terminal Clamp Fastener"
                ),
                ChecklistStep(
                    label = "Tighten the Negative Clamp",
                    info = "Secure the negative terminal clamp according to the manufacturer's specifications. Check that the connector does not move excessively.",
                    boltSize = "Negative Terminal Clamp Fastener"
                ),
                ChecklistStep(
                    label = "Inspect the Battery Installation",
                    info = "Verify that both terminal connections are secure and the battery hold-down bracket is properly installed.",
                    boltSize = "Check Terminal and Hold-Down Fasteners"
                ),
                ChecklistStep(
                    label = "Perform a Final Inspection",
                    info = "Ensure no tools or cleaning materials remain in the engine compartment. Close the hood securely and start the vehicle to check normal operation.",
                    boltSize = "No additional bolts required"
                )
            ),

            animationStartTime = f(580),
            animationTime = f(660),
            animationDurationMs = 650L,

            infoTitle = "Final Battery Replacement Checklist",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem(
                    "Terminal Sequence",
                    "Positive (+) First, Negative (-) Last"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Battery Security",
                    "Both terminals and hold-down bracket properly secured"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Final Check",
                    "Start vehicle and verify normal electrical operation"
                )
            )
        )
    )
)