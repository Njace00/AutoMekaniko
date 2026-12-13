package com.example.automekaniko

private typealias WigoAirSlide = MAINTAINANCEActivity.CameraSlide
private typealias WigoAirVec3 = MAINTAINANCEActivity.Vec3

private fun af(frame: Int): Float = frame / 24f

val WigoChangeAirFilter = MaintenanceGuide(
    name = "Air Filter Replacement",
    glbFile = "wigo_airfilterchange.glb",
    vehicleId = VehicleManager.WIGO.id,

    requiredTools = listOf(
        "Compatible Replacement Air Filter",
        "Microfiber Cloth",
        "Soft Cleaning Brush",
        "Inspection Flashlight"
    ),

    estimatedTime = "10–15 mins",
    difficulty = "Easy",

    prerequisites = listOf(
        "Park Toyota Wigo on flat, level ground",
        "Turn off the engine and allow it to cool",
        "Set the parking brake",
        "Prepare a replacement air filter compatible with the vehicle",
        "Ensure the engine compartment is safe to work in"
    ),

    slides = listOf(


        WigoAirSlide(
            title = "Overview",
            description = "Open and secure the hood to access the engine compartment. Locate the air filter housing and identify its retaining clips before beginning the replacement procedure.",

            eye = WigoAirVec3(-0.02f, 0.17f, 0.60f),
            lookAt = WigoAirVec3(0.00f, 0.15f, 0.00f),

            boltSize = "Hood Release and Support Mechanism",

            steps = listOf(
                ChecklistStep(
                    label = "Release the Hood",
                    info = "Pull the hood release lever inside the vehicle. Move to the front of the vehicle and release the secondary safety latch to unlock the hood.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Raise and Secure the Hood",
                    info = "Carefully lift the hood fully open. Secure it using the hood support rod, if equipped, and make sure the hood is stable before proceeding.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Locate the Air Filter Box",
                    info = "Find the air filter housing inside the engine compartment. Identify its cover and inspect the retaining clips that hold it in place.",
                    boltSize = "No bolts required"
                )
            ),

            animationStartTime = af(0),
            animationTime = af(0),
            animationDurationMs = 650L,

            infoTitle = "Air Filter Replacement Overview",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem(
                    "Component",
                    "Engine Air Filter"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Location",
                    "Air Filter Housing Inside the Engine Compartment"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Purpose",
                    "Removes dust and debris from incoming air before it enters the engine."
                )
            )
        ),

        // SLIDE 1
        WigoAirSlide(
            title = "Open the Hood",
            description = "Open the engine compartment to access the air filter housing, which protects the engine air filter from dirt and debris.",

            eye = WigoAirVec3(-0.02f, 0.17f, 0.60f),
            lookAt = WigoAirVec3(0.00f, 0.15f, 0.00f),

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
                    label = "Locate the Air Filter Box",
                    info = "Identify the air filter housing inside the engine compartment. Check its position and locate the retaining clips.",
                    boltSize = "No bolts required"
                )
            ),

            animationStartTime = af(0),
            animationTime = af(60),
            animationDurationMs = 650L,

            infoTitle = "Air Filter Replacement Overview",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem(
                    "Component",
                    "Engine Air Filter"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Location",
                    "Air Filter Housing in the Engine Compartment"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Purpose",
                    "Filters dust and debris before air enters the engine"
                )
            )
        ),

        // SLIDE 2
        WigoAirSlide(
            title = "Unclip the Air Filter Box Cover",
            description = "Release the retaining clips securing the air filter box cover to gain access to the air filter inside.",

            eye = WigoAirVec3(0.03f, 0.17f, 0.25f),
            lookAt = WigoAirVec3(0.05f, 0.05f, 0.05f),

            boltSize = "Air Filter Housing Retaining Clips",

            steps = listOf(
                ChecklistStep(
                    label = "Locate the Retaining Clips",
                    info = "Inspect the air filter housing and identify the clips securing the upper cover.",
                    boltSize = "Retaining Clips"
                ),
                ChecklistStep(
                    label = "Release the Clips",
                    info = "Carefully unfasten the retaining clips one at a time. Avoid applying excessive force to prevent damage.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Lift the Air Filter Box Cover",
                    info = "Gently lift the housing cover enough to expose the air filter. Avoid pulling or stressing any attached intake components.",
                    boltSize = "No bolts required"
                )
            ),

            animationStartTime = af(70),
            animationTime = af(100),
            animationDurationMs = 650L,

            infoTitle = "Air Filter Box Components",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem(
                    "Housing Cover",
                    "Upper section of the air filter box"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Retaining Clips",
                    "Secure the cover in place"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Air Filter",
                    "Located inside the housing"
                )
            )
        ),

        // SLIDE 3
        WigoAirSlide(
            title = "Remove the Old or Dirty Air Filter",
            description = "Carefully remove the used air filter from its housing and inspect it for accumulated dust, dirt, and debris.",

            eye = WigoAirVec3(0.03f, 0.17f, 0.25f),
            lookAt = WigoAirVec3(0.05f, 0.05f, 0.05f),

            boltSize = "No Bolts Required",

            steps = listOf(
                ChecklistStep(
                    label = "Lift Out the Old Air Filter",
                    info = "Carefully remove the air filter from the housing without shaking loose accumulated dirt into the intake opening.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Inspect the Used Filter",
                    info = "Check the filter material for excessive dust, dirt, discoloration, or visible damage.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Inspect the Air Filter Housing",
                    info = "Check the inside of the housing for accumulated dirt and debris. Wipe away loose dirt with a clean cloth without pushing debris into the intake duct.",
                    boltSize = "No bolts required"
                )
            ),

            animationStartTime = af(110),
            animationTime = af(220),
            animationDurationMs = 650L,

            infoTitle = "Air Filter Inspection",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem(
                    "Dirt Accumulation",
                    "Check for dust and debris trapped in the filter"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Filter Condition",
                    "Look for tears, damage, or deformation"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Housing Condition",
                    "Remove loose debris before installing the replacement"
                )
            )
        ),

        // SLIDE 4
        WigoAirSlide(
            title = "Replace with a New Air Filter",
            description = "Install a new compatible air filter into the housing, ensuring it is correctly positioned and properly seated.",

            eye = WigoAirVec3(0.03f, 0.17f, 0.25f),
            lookAt = WigoAirVec3(0.05f, 0.05f, 0.05f),

            boltSize = "No Bolts Required",

            steps = listOf(
                ChecklistStep(
                    label = "Prepare the Replacement Filter",
                    info = "Compare the new air filter with the old one to ensure that its shape, dimensions, and design are compatible.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Position the New Air Filter",
                    info = "Place the replacement filter into the air filter housing, following its intended orientation.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Ensure Proper Seating",
                    info = "Check that the filter sits evenly inside the housing and that its edges are properly aligned with the sealing surface.",
                    boltSize = "No bolts required"
                )
            ),

            animationStartTime = af(210),
            animationTime = af(300),
            animationDurationMs = 650L,

            infoTitle = "Replacement Filter Checklist",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem(
                    "Compatibility",
                    "Use an air filter designed for the Toyota Wigo"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Orientation",
                    "Follow the correct filter positioning"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Filter Seating",
                    "Ensure the filter is evenly and securely positioned"
                )
            )
        ),

        // SLIDE 5
        WigoAirSlide(
            title = "Reinstall the Air Filter Box Cover",
            description = "Place the air filter housing cover back into position and secure all retaining clips to complete the replacement procedure.",

            eye = WigoAirVec3(0.03f, 0.17f, 0.25f),
            lookAt = WigoAirVec3(0.05f, 0.05f, 0.05f),

            boltSize = "Air Filter Housing Retaining Clips",

            steps = listOf(
                ChecklistStep(
                    label = "Position the Housing Cover",
                    info = "Carefully lower the air filter box cover into its original position, ensuring it aligns with the housing.",
                    boltSize = "No bolts required"
                ),
                ChecklistStep(
                    label = "Secure the Retaining Clips",
                    info = "Fasten each retaining clip until the cover is properly secured. Check that no clips are left open.",
                    boltSize = "Retaining Clips"
                ),
                ChecklistStep(
                    label = "Perform a Final Inspection",
                    info = "Check that the housing cover is properly seated, all clips are secured, and no tools or cleaning materials remain in the engine compartment.",
                    boltSize = "No bolts required"
                )
            ),

            animationStartTime = af(310),
            animationTime = af(370),
            animationDurationMs = 650L,

            infoTitle = "Final Inspection Checklist",
            infoItems = listOf(
                MAINTAINANCEActivity.InfoItem(
                    "Housing Cover",
                    "Properly aligned and seated"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Retaining Clips",
                    "All clips securely fastened"
                ),
                MAINTAINANCEActivity.InfoItem(
                    "Final Check",
                    "No loose tools or materials left in the engine compartment"
                )
            )
        )
    )
)