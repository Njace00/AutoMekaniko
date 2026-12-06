package com.example.automekaniko

private typealias MaintenanceSlide = MAINTAINANCEActivity.CameraSlide
private typealias MaintenanceVec3 = MAINTAINANCEActivity.Vec3
private typealias MaintenanceInfoItem = MAINTAINANCEActivity.InfoItem

private fun f(frame: Int): Float = frame / 24f

val VPMCGuide = MaintenanceGuide(
    name = "Vehicle Preventive Maintenance Checklist (VPMC)",
    glbFile = "VPMC(Vehicle Preventive Maintainance Checklist).glb",
    vehicleId = VehicleManager.VIOS.id,
    requiredTools = listOf(
        "21mm L-Type Lug Wrench",
        "Hydraulic Bottle Jack",
        "Steel Jack Stands",
        "Brembo / Advics Brake Pads",
        "Toptul Tire Pressure Gauge",
        "Toptul Tread Depth Gauge",
        "Microtex Microfiber Rag",
        "LED Inspection Flashlight",
        "Prestone / Toyota Genuine Coolant",
        "Toptul 10mm & 21mm Sockets (Ref)",
    ),
    estimatedTime = "15–20 mins",
    difficulty = "Easy",
    prerequisites = listOf(
        "Park vehicle on flat, level ground",
        "Set emergency parking brake",
        "Turn off engine and let it cool for 15 minutes before checking oil"
    ),
    slides = listOf(
        MaintenanceSlide(
            title = "Vehicle Overview",
            description = "This is the Preview of the Vehicle...",
            eye = MaintenanceVec3(-2.20f, 1.20f, -2.40f),
            lookAt = MaintenanceVec3(0.00f, 0.20f, 0.00f),
            boltSize = "Visual Walkaround (10mm Splash Shield · 21mm Lugs)",
            steps = listOf(
                ChecklistStep(
                    label = "Walk around the vehicle",
                    info = "Check for any obvious body damage or items leaning against the car.",
                    boltSize = "No bolts (360° visual walkaround)"
                ),
                ChecklistStep(
                    label = "Check for visible damage",
                    info = "Look for dents, deep scratches, or cracked lights.",
                    boltSize = "Ref: 10mm Bumper / Fender Liner Bolts"
                ),
                ChecklistStep(
                    label = "Inspect undercarriage",
                    info = "Check for hanging splash shields or obvious fluid puddles under the car.",
                    boltSize = "Ref: 10mm Undertray Bolts · 14mm Oil Drain Bolt"
                ),
            ),
            animationStartTime = f(1),
            animationTime = f(1),
            animationDurationMs = 650L,
        ),
        MaintenanceSlide(
            title = "Vehicle Overview2",
            description = "This is the Preview of the Vehicle...",
            eye = MaintenanceVec3(-1.57f, 0.77f, -1.34f),
            lookAt = MaintenanceVec3(0.00f, 0.10f, 0.00f),
            boltSize = "Ref: 10mm Panel Bolts · 14mm Wiper Arm Nuts",
            steps = listOf(
                ChecklistStep(
                    label = "Check body panels",
                    info = "Ensure all panels are securely attached and aligned.",
                    boltSize = "Ref: 10mm Hex Fender / Bumper Bolts"
                ),
                ChecklistStep(
                    label = "Inspect windshield and glass",
                    info = "Look for chips or cracks that could impair visibility.",
                    boltSize = "No bolts (Visual glass check)"
                ),
                ChecklistStep(
                    label = "Check mirrors and wipers",
                    info = "Verify mirrors are secure and wipers aren't brittle.",
                    boltSize = "Ref: 14mm Wiper Arm Spindle Nut (under cap)"
                ),
            ),
            animationStartTime = f(1),
            animationTime = f(60),
            animationDurationMs = 650L,
        ),
        MaintenanceSlide(
            title = "Battery",
            description = "Check Battery...",
            eye = MaintenanceVec3(-0.15f, 0.37f, -0.74f),
            lookAt = MaintenanceVec3(0.00f, 0.10f, 0.00f),
            boltSize = "10mm Hex Terminal & Hold-Down Nuts (5–7 Nm)",
            steps = listOf(
                ChecklistStep(
                    label = "Check terminal connections",
                    info = "Ensure terminals are tight and won't move by hand; snug if loose.",
                    boltSize = "10mm Hex Clamp Nuts (2× M6 · 5–7 Nm)"
                ),
                ChecklistStep(
                    label = "Look for corrosion or leaks",
                    info = "White or blue powder indicates corrosion; clean with a wire brush.",
                    boltSize = "10mm Wrench (Disconnect Negative - first if cleaning)"
                ),
                ChecklistStep(
                    label = "Verify voltage is 12.4-12.7V",
                    info = "Use a multimeter. If below 12.2V, the battery needs charging.",
                    boltSize = "No bolts (Multimeter DC probes)"
                ),
                ChecklistStep(
                    label = "Inspect battery case for swelling",
                    info = "A swollen case indicates overcharging or extreme heat damage; check bracket tightness.",
                    boltSize = "10mm Hex J-Hook Hold-Down Nuts (2×)"
                ),
            ),
            animationStartTime = f(70),
            animationTime = f(120),
            animationDurationMs = 650L,
            infoTitle = "Battery Maintenance",
            infoItems = listOf(
                MaintenanceInfoItem("What to Use", "Use a digital multimeter for voltage and a wire brush for cleaning terminals."),
                MaintenanceInfoItem("What NOT to Use", "Never use a flame near the battery (explosive gases) or a standard wrench without insulation."),
                MaintenanceInfoItem("Voltage Check", "A healthy battery should read 12.4V to 12.7V when the engine is off."),
                MaintenanceInfoItem("Corrosion", "Clean terminals if you see white/blue powdery deposits to ensure good contact."),
            ),
        ),
        MaintenanceSlide(
            title = "Lights",
            description = "Check all Lights:...",
            eye = MaintenanceVec3(-0.01f, 0.55f, -1.65f),
            lookAt = MaintenanceVec3(-0.01f, 0.10f, 0.00f),
            boltSize = "Ref: 10mm Headlamp & Taillamp Housing Bolts",
            steps = listOf(
                ChecklistStep(
                    label = "Test headlights (low & high beam)",
                    info = "Check both settings; if one is out, replace the bulb immediately.",
                    boltSize = "Ref: 10mm Headlamp Bolts (3×) · Quarter-turn bulb socket"
                ),
                ChecklistStep(
                    label = "Check tail lights and brake lights",
                    info = "Have someone step on the brakes while you check the rear.",
                    boltSize = "Ref: 10mm Taillamp Access Bolts (2× behind trunk trim)"
                ),
                ChecklistStep(
                    label = "Test turn signals front and rear",
                    info = "Ensure all four blinkers work correctly.",
                    boltSize = "No bolts (Twist-lock bulb socket)"
                ),
                ChecklistStep(
                    label = "Check reverse and hazard lights",
                    info = "Verify the white reverse lights and red hazards are functional.",
                    boltSize = "No bolts (Visual operation check)"
                ),
            ),
            animationStartTime = f(140),
            animationTime = f(265),
            animationDurationMs = 650L,
            infoTitle = "Lighting System",
            infoItems = listOf(
                MaintenanceInfoItem("What to Use", "Use high-quality halogen or LED bulbs matching your vehicle's specifications. Wear gloves."),
                MaintenanceInfoItem("What NOT to Use", "Do not touch the glass part of a new halogen bulb with bare fingers; oils can cause it to burst."),
                MaintenanceInfoItem("Headlights", "Check both low and high beams. Dim lights may indicate a failing bulb or battery."),
                MaintenanceInfoItem("Signals", "Ensure all 4 turn signals blink at a normal rate. Fast blinking means a bulb is out."),
            ),
        ),
        MaintenanceSlide(
            title = "Oil",
            description = "Check your oil, and oil level..",
            eye = MaintenanceVec3(0.07f, 0.37f, -0.74f),
            lookAt = MaintenanceVec3(0.00f, -0.3f, 0.00f),
            boltSize = "No bolts for Dipstick (Ref: 14mm Drain Bolt)",
            steps = listOf(
                ChecklistStep(
                    label = "Pull out dipstick and wipe clean",
                    info = "Use a lint-free cloth or paper towel.",
                    boltSize = "No bolts (Yellow pull-ring dipstick)"
                ),
                ChecklistStep(
                    label = "Reinsert and check oil level",
                    info = "The oil should be between the 'Min' and 'Max' dots.",
                    boltSize = "No bolts (Hand-twist oil filler cap if topping up)"
                ),
                ChecklistStep(
                    label = "Check oil color (should be amber)",
                    info = "Dark black oil is old; milky oil indicates a coolant leak.",
                    boltSize = "Ref: 14mm Drain Bolt & 65mm Filter Cup (if changing oil)"
                ),
                ChecklistStep(
                    label = "Look for milky or gritty texture",
                    info = "Grittiness means metal wear; milky texture means water/coolant mix.",
                    boltSize = "No bolts (Visual fluid inspection)"
                ),
            ),
            animationStartTime = f(270),
            animationTime = f(315),
            animationDurationMs = 650L,
            infoTitle = "Types of Oil & Recommended",
            infoItems = listOf(
                MaintenanceInfoItem("What to Use", "Always use the viscosity grade (e.g., 0W-20 / 5W-30) specified in your owner's manual."),
                MaintenanceInfoItem("What NOT to Use", "Do not use oil additives unless recommended by the manufacturer. Avoid mixing different oil types."),
                MaintenanceInfoItem("Conventional Oil", "Standard motor oil made from refined crude oil. Provides basic protection.", R.drawable.conventionaloil),
                MaintenanceInfoItem("Full Synthetic Oil", "Chemically engineered for higher performance and superior protection.", R.drawable.fullysynthetic),
                MaintenanceInfoItem("High Mileage Oil", "Designed specifically for vehicles with over 75,000 miles.", R.drawable.highmilleage),
            ),
        ),
        MaintenanceSlide(
            title = "Coolant",
            description = "Check Coolant & Radiator Reservoir Level...",
            eye = MaintenanceVec3(-0.10f, 0.37f, -0.69f),
            lookAt = MaintenanceVec3(0.00f, -0.6f, 0.00f),
            boltSize = "Ref: 10mm Reservoir Bolt & Spring Hose Clamps",
            steps = listOf(
                ChecklistStep(
                    label = "Check coolant reservoir level",
                    info = "Should be at the 'Full' line when cold.",
                    boltSize = "Ref: 10mm Hex Reservoir Mounting Bolt"
                ),
                ChecklistStep(
                    label = "Inspect for leaks around hoses",
                    info = "Look for white/pink crusty residue at hose clamps.",
                    boltSize = "Ref: Pliers-type Spring Hose Clamps"
                ),
                ChecklistStep(
                    label = "Check radiator cap condition",
                    info = "Ensure the rubber seal isn't cracked or missing (only open when cold!).",
                    boltSize = "No bolts (Quarter-turn pressure cap)"
                ),
                ChecklistStep(
                    label = "Verify coolant color is clean",
                    info = "Should be bright green, pink, or blue depending on the car.",
                    boltSize = "No bolts (Visual reservoir check)"
                ),
            ),
            animationStartTime = f(330),
            animationTime = f(385),
            animationDurationMs = 650L,
            infoTitle = "Coolant & Cooling",
            infoItems = listOf(
                MaintenanceInfoItem("What to Use", "Use a 50/50 mix of distilled water and the specific coolant type (Toyota SLLC Pink) for your car."),
                MaintenanceInfoItem("What NOT to Use", "Never use 100% tap water (causes scale) or 100% coolant (freezes/overheats easily)."),
                MaintenanceInfoItem("Coolant Colors & Engines", "Pink (OAT/SLLC): Toyota Vios, Wigo, Lexus (160k km). Green (IAT): Pre-2004 Asian & Universal (45k km). Blue (HOAT): Honda, Nissan, Subaru. Yellow/Orange (Dex-Cool): GM, Ford, All-Makes."),
                MaintenanceInfoItem("Reservoir Level", "Never open the radiator cap when the engine is hot. Check the plastic reservoir instead."),
                MaintenanceInfoItem("Coolant Color Condition", "Should be bright pink, green, or blue. If it looks rusty brown or oily, flush system immediately."),
            ),
        ),
        MaintenanceSlide(
            title = "Brake",
            description = "Check Brake...",
            eye = MaintenanceVec3(-0.7f, 0.15f, -1.2f),
            lookAt = MaintenanceVec3(0.00f, 0f, 0.00f),
            boltSize = "Ref: 21mm Wheel Lug Nuts · 14mm Caliper Slide Bolts",
            steps = listOf(
                ChecklistStep(
                    label = "Inspect brake pad thickness",
                    info = "Pads should be at least 1/4 inch (6mm) thick (peek through wheel spokes or remove wheel).",
                    boltSize = "21mm Lug Nuts (103 Nm) · 14mm Caliper Slide Bolts (34 Nm)"
                ),
                ChecklistStep(
                    label = "Check rotor surface for grooves",
                    info = "Deep grooves indicate the pads are worn to the metal.",
                    boltSize = "Ref: 17mm Caliper Bracket Mounting Bolts"
                ),
                ChecklistStep(
                    label = "Look for brake fluid leaks",
                    info = "Check for wet spots on the inner wheel or master cylinder.",
                    boltSize = "Ref: 8mm / 10mm Brake Bleeder Screw & 10mm Banjo/Line Nut"
                ),
                ChecklistStep(
                    label = "Test brake pedal feel and travel",
                    info = "Should feel firm; a spongy pedal means air in the lines.",
                    boltSize = "No bolts (Cabin pedal check)"
                ),
            ),
            animationStartTime = f(400),
            animationTime = f(440),
            animationDurationMs = 1050L,
            infoTitle = "Brake Safety",
            infoItems = listOf(
                MaintenanceInfoItem("What to Use", "Use the specific brake fluid grade (DOT 3, 4, or 5.1) listed on your reservoir cap."),
                MaintenanceInfoItem("What NOT to Use", "Never use DOT 5 (silicone-based) in a system designed for DOT 3 or 4. Do not use old, opened fluid."),
                MaintenanceInfoItem("Brake Fluid", "Check level in the master cylinder. Low fluid can mean worn pads or a leak."),
                MaintenanceInfoItem("Pad Thickness", "If pads are less than 1/4 inch (6mm) thick, they should be replaced soon."),
            ),
        ),
        MaintenanceSlide(
            title = "Tire Air Pressure",
            description = "Check tire...",
            eye = MaintenanceVec3(-0.7f, 0.15f, -1.2f),
            lookAt = MaintenanceVec3(0.00f, 0f, 0.00f),
            boltSize = "21mm Hex Wheel Lug Nuts (4×100 · Torque 103 Nm)",
            steps = listOf(
                ChecklistStep(
                    label = "Check pressure on all 4 tires",
                    info = "Use a gauge; match the PSI on the door jamb sticker (~32–33 PSI) and verify lug nuts are present.",
                    boltSize = "Hand-twist Valve Cap · Ref: 21mm Wheel Lug Nuts (4× per wheel)"
                ),
                ChecklistStep(
                    label = "Inspect tread depth",
                    info = "Use a tread gauge or coin test; replace if worn to 1.6mm wear bars.",
                    boltSize = "No bolts (Tread depth gauge)"
                ),
                ChecklistStep(
                    label = "Look for cracks or bulges",
                    info = "Sidewall damage is dangerous and can lead to a blowout.",
                    boltSize = "21mm Lug Wrench (Torque to 103 Nm / 76 ft-lb if changing wheel)"
                ),
                ChecklistStep(
                    label = "Check spare tire pressure",
                    info = "Don't forget the spare in the trunk! Unscrew the hand-wing hold-down bolt to inspect.",
                    boltSize = "Hand-twist Spare Tire Hold-Down Wing Bolt"
                ),
            ),
            animationStartTime = f(470),
            animationTime = f(500),
            animationDurationMs = 1250L,
            infoTitle = "Tire Maintenance",
            infoItems = listOf(
                MaintenanceInfoItem("What to Use", "Use a reliable tire pressure gauge. Inflate to the PSI listed on the door jamb sticker."),
                MaintenanceInfoItem("What NOT to Use", "Do not inflate to the 'Max PSI' listed on the tire sidewall; that is the tire's burst limit."),
                MaintenanceInfoItem("Proper PSI", "Check the sticker inside the driver's door for the recommended pressure."),
                MaintenanceInfoItem("Tread Depth", "Use a coin to check tread depth. Worn tires are dangerous in wet conditions."),
            ),
        ),
        MaintenanceSlide(
            title = "Engine",
            description = "Inspect for Unusual Engine Behaviors and Sounds",
            eye = MaintenanceVec3(-0.03f, 0.50f, -0.770f),
            lookAt = MaintenanceVec3(0.10f, -0.20f, 0.00f),
            boltSize = "Ref: 12mm/14mm Belt Tensioner · 10mm Cover Bolts",
            steps = listOf(
                ChecklistStep(
                    label = "Listen for unusual sounds",
                    info = "Squealing means belt issues; knocking means serious internal wear.",
                    boltSize = "No bolts (Acoustic idle check)"
                ),
                ChecklistStep(
                    label = "Check for smoke or burning smell",
                    info = "Acrid smoke is oil; sweet smell is coolant; rubber is belts.",
                    boltSize = "Ref: 10mm Valve Cover Bolts (Check perimeter for oil seepage)"
                ),
                ChecklistStep(
                    label = "Inspect belts and hoses",
                    info = "Look for cracks in serpentine belt and soft spots in coolant hoses.",
                    boltSize = "Ref: 12mm Locking & 14mm Pivot Bolts (Alternator belt tension)"
                ),
                ChecklistStep(
                    label = "Check air filter condition",
                    info = "A dirty filter reduces gas mileage and performance.",
                    boltSize = "Spring Clips or 10mm Airbox Housing Bolts"
                ),
            ),
            animationStartTime = f(470),
            animationTime = f(500),
            animationDurationMs = 1850L,
            infoTitle = "Engine Inspection",
            infoItems = listOf(
                MaintenanceInfoItem("What to Do", "Start the engine when cold and listen carefully. Check for smooth idle, no rough sounds, and normal exhaust color."),
                MaintenanceInfoItem("What NOT to Do", "Never touch the engine when running or hot. Do not remove the radiator cap while the engine is warm."),
                MaintenanceInfoItem("Unusual Sounds", "Knocking, pinging, or grinding noises may indicate serious problems. Squealing usually means a worn belt."),
                MaintenanceInfoItem("Fluid Leaks", "Look for oil, coolant, or transmission fluid leaks under the engine. Any puddle warrants immediate attention."),
                MaintenanceInfoItem("Belts & Hoses", "Check for cracks, fraying, or soft spots. Belts should feel firm and hoses should have minimal give.")
            )
        )
    )
)
