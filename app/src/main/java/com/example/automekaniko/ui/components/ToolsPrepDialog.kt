package com.example.automekaniko.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.automekaniko.R
import com.example.automekaniko.ui.theme.AutoMekanikoTheme
import com.example.automekaniko.ui.theme.ThemeRed

data class ToolDetailInfo(
    val name: String,
    val usage: String,
    val tip: String,
    val recommendedBrand: String? = null,
    val replacementMileage: String? = null
)

@DrawableRes
private fun getToolImageRes(toolName: String): Int? {
    val lower = toolName.lowercase()
    return when {
        lower.contains("c-clamp") || lower.contains("c clamp") || lower.contains("clamp") -> R.drawable.ic_tool_c_clamp
        lower.contains("lug wrench") || lower.contains("wheel wrench") -> R.drawable.ic_tool_lug_wrench
        lower.contains("jack stand") || lower.contains("jack stands") -> R.drawable.ic_tool_jack_stands
        lower.contains("hydraulic jack") || lower.contains("bottle jack") || lower.contains("car jack") || lower.contains("jack") -> R.drawable.ic_tool_bottle_jack
        lower.contains("wire brush") || lower.contains("terminal brush") -> R.drawable.ic_tool_wire_brush
        lower.contains("gloves") || lower.contains("safety gloves") || lower.contains("goggles") -> R.drawable.ic_tool_safety_gloves
        lower.contains("battery") -> R.drawable.ic_part_car_battery
        lower.contains("air filter") || (lower.contains("filter") && lower.contains("air")) -> R.drawable.ic_part_air_filter
        lower.contains("towel") || lower.contains("shop towel") -> R.drawable.ic_tool_shop_towel
        lower.contains("oil filter wrench") || lower.contains("filter cup") || lower.contains("strap wrench") -> R.drawable.ic_tool_oil_filter_wrench
        lower.contains("drain pan") || lower.contains("oil pan") -> R.drawable.ic_tool_oil_drain_pan
        lower.contains("funnel") -> R.drawable.ic_tool_oil_funnel
        lower.contains("filter") && !lower.contains("air") -> R.drawable.ic_part_oil_filter
        lower.contains("engine oil") || lower.contains("fresh oil") || lower.contains("motor oil") -> R.drawable.ic_part_engine_oil
        lower.contains("brake pad") || lower.contains("brake pads") || lower.contains("break pad") || lower.contains("break pads") || lower.contains("brembo") || lower.contains("advics") -> R.drawable.ic_part_brake_pads
        lower.contains("coolant") || lower.contains("prestone") -> R.drawable.ic_supply_coolant
        lower.contains("tire pressure") || lower.contains("pressure gauge") -> R.drawable.ic_tool_tire_pressure_gauge
        lower.contains("tread") -> R.drawable.ic_tool_tread_depth_gauge
        lower.contains("rag") || lower.contains("microfiber") -> R.drawable.ic_tool_microfiber_rag
        lower.contains("flashlight") || lower.contains("penlight") -> R.drawable.ic_tool_flashlight
        lower.contains("cleaner") -> R.drawable.ic_tool_throttle_cleaner
        lower.contains("toothbrush") || lower.contains("cleaning brush") -> R.drawable.ic_tool_toothbrush
        lower.contains("gasket") -> R.drawable.ic_part_throttle_gasket
        lower.contains("multimeter") -> R.drawable.ic_tool_multimeter
        lower.contains("screwdriver") -> R.drawable.ic_tool_screwdriver
        lower.contains("gap") || lower.contains("feeler") || lower.contains("gapper") -> R.drawable.ic_tool_gap_gauge
        lower.contains("spark plug socket") -> R.drawable.ic_tool_spark_plug_socket
        lower.contains("spark plug") && !lower.contains("socket") -> R.drawable.ic_tool_spark_plug
        lower.contains("socket") || lower.contains("ratchet") -> R.drawable.ic_tool_sockets
        lower.contains("torque wrench") -> R.drawable.ic_tool_torque_wrench
        lower.contains("universal") || lower.contains("swivel") || lower.contains("extension") -> R.drawable.ic_tool_universal_joint
        lower.contains("dielectric") || lower.contains("grease") -> R.drawable.ic_tool_dielectric_grease
        else -> null
    }
}

private fun getToolDetailInfo(toolName: String): ToolDetailInfo {
    val lower = toolName.lowercase()
    return when {
        lower.contains("c-clamp") || lower.contains("c clamp") || lower.contains("clamp") -> ToolDetailInfo(
            name = "6-Inch C-Clamp Tool",
            usage = "Heavy-duty 6-inch C-Clamp tool used to press and retract the brake caliper hydraulic piston back into its cylinder bore before installing thick new ceramic brake pads.",
            tip = "Place the old brake pad against the caliper piston face before applying the C-Clamp screw to distribute pressure evenly without marring the piston surface.",
            recommendedBrand = "Toptul / Stanley / King Tony / Flyman USA (Ace Hardware, Handyman, Blade PH)",
            replacementMileage = "C-Clamp Tool Brands & Estimated Prices (Best to Budget):\n" +
                    "🥇 BEST / PREMIUM: Toptul / King Tony 6-Inch Malleable Iron C-Clamp (₱1,200–₱1,800)\n" +
                    "🥈 MID-RANGE: Stanley 6-Inch Heavy-Duty C-Clamp (₱550–₱850)\n" +
                    "🥉 ON A BUDGET: Flyman USA / Eagle 6-Inch C-Clamp (₱280–₱450)"
        )
        lower.contains("lug wrench") || lower.contains("wheel wrench") -> ToolDetailInfo(
            name = "21mm L-Type Lug Wrench",
            usage = "L-shaped heavy steel socket wrench used to loosen and torque 21mm wheel lug nuts on Toyota Vios and Toyota Wigo. Always break lug nuts loose 1/2 turn counter-clockwise while vehicle is still resting on the ground before jacking up.",
            tip = "Tighten lug nuts in a criss-cross star pattern to 103 Nm (76 ft-lb) torque to ensure even wheel hub clamping pressure.",
            recommendedBrand = "Toptul / Stanley / King Tony / Flyman USA (Ace Hardware, Handyman, Blade PH)",
            replacementMileage = "Lug Wrench Brands & Estimated Prices (Best to Budget):\n" +
                    "🥇 BEST / PREMIUM: Toptul / King Tony Telescoping 1/2\" Wheel Wrench (₱850–₱1,400)\n" +
                    "🥈 MID-RANGE: Stanley 21mm L-Type Heavy-Duty Wrench (₱450–₱750)\n" +
                    "🥉 ON A BUDGET: Flyman USA / OEM Emergency Wheel Wrench (₱250–₱400)"
        )
        lower.contains("jack stand") || lower.contains("jack stands") -> ToolDetailInfo(
            name = "Heavy-Duty Steel Jack Stands",
            usage = "Mechanical ratchet-type steel safety stands placed under vehicle frame pinch welds after jacking up to hold the vehicle weight 100% securely while changing tires.",
            tip = "Always use jack stands in matching pairs on a flat, solid concrete surface with safety locking pins engaged.",
            recommendedBrand = "Toptul / Big Red Torin / Stanley / Omni (Ace Hardware, Handyman, Blade PH)",
            replacementMileage = "Jack Stand Brands & Estimated Prices (Best to Budget):\n" +
                    "🥇 BEST / PREMIUM: Toptul / Big Red Torin 3-Ton Ratchet Jack Stands (₱2,400–₱3,500 / pair)\n" +
                    "🥈 MID-RANGE: Stanley / Omni 3-Ton Heavy Duty Jack Stands (₱1,500–₱2,200 / pair)\n" +
                    "🥉 ON A BUDGET: Flyman USA 3-Ton Jack Stands (₱950–₱1,400 / pair)"
        )
        lower.contains("hydraulic jack") || lower.contains("bottle jack") || lower.contains("car jack") || lower.contains("jack") -> ToolDetailInfo(
            name = "Hydraulic Bottle Jack",
            usage = "Heavy-duty 2-Ton hydraulic jack placed underneath reinforced frame pinch welds or jacking points to raise the vehicle safely off the ground.",
            tip = "NEVER place any body part under a vehicle supported ONLY by a hydraulic jack! Always lower the car onto heavy-duty steel jack stands before working.",
            recommendedBrand = "Würth / Toptul / Stanley / Omni / Flyman USA (Ace Hardware, Handyman, Blade PH)",
            replacementMileage = "Hydraulic Jack Brands & Estimated Prices (Best to Budget):\n" +
                    "🥇 BEST / PREMIUM: Würth 2-Ton Hydraulic Bottle Jack / Toptul (₱2,800–₱4,500)\n" +
                    "🥈 MID-RANGE: Stanley / Omni 2-Ton Hydraulic Jack (₱1,600–₱2,400)\n" +
                    "🥉 ON A BUDGET: Flyman USA / Daiso 2T Jack (₱900–₱1,400)"
        )
        lower.contains("battery") -> ToolDetailInfo(
            name = "12V Automotive Car Battery",
            usage = "Provides high cold cranking amps (CCA) to turn over the starter motor, power ECM engine computers, headlights, and electrical accessories. Ensure battery size and terminal orientation match original.",
            tip = "Always disconnect NEGATIVE (-) terminal FIRST during removal and reconnect POSITIVE (+) FIRST during installation to prevent accidental frame short circuits.",
            recommendedBrand = "Motolite / Amaron / Bosch / ACDelco (Motolite Express / Ace Hardware / Blade PH)",
            replacementMileage = "Recommended Battery Brands (Best to Budget):\n" +
                    "🥇 BEST / PREMIUM (21–24 Mos Warranty & Max Lifespan): Motolite Gold / Motolite Excel (₱4,800–₱6,500) / Amaron Hi-Life Pro Green (₱4,500–₱6,200) / Bosch AGM (₱5,000–₱7,200)\n" +
                    "🥈 MID-RANGE (15–18 Mos Warranty - Daily Commuters): Motolite Enduro 18 (₱3,600–₱4,500) / ACDelco MF / GS Yuasa / Panasonic (₱3,400–₱4,400)\n" +
                    "🥉 ON A BUDGET (12 Mos Warranty - Economical Option): Motolite Champion (₱2,800–₱3,400) / Outlast Battery (₱2,600–₱3,200) / Mega Force (₱2,400–₱3,000)\n" +
                    "🚗 Battery Sizes: Toyota Vios (NS40ZL / 38B20L / 44B19L), Toyota Wigo (40B19L / B19L), Fortuner/Innova Diesel (N70Z / 95D31L)"
        )
        lower.contains("wire brush") || lower.contains("terminal brush") -> ToolDetailInfo(
            name = "Wire Terminal Brush",
            usage = "Double-ended brass wire cleaning tool used to scrub white lead-sulfate corrosion off battery terminal posts and cable clamps for 100% metal contact.",
            tip = "Scrub inside cable clamp loops and tapered posts until bare metal shines before reconnecting.",
            recommendedBrand = "Toptul / Stanley / Lisle Battery Terminal Cleaner Brush (Ace Hardware, Handyman PH)"
        )
        lower.contains("gloves") || lower.contains("safety gloves") || lower.contains("goggles") -> ToolDetailInfo(
            name = "Heavy-Duty Safety Work Gloves",
            usage = "Leather and canvas protective gloves protecting hands against battery acid residue, sharp sheet metal edges, and hot engine components.",
            tip = "Always wear gloves and safety goggles when handling lead-acid batteries.",
            recommendedBrand = "Stanley / Toptul / Toughbuilt Heavy Duty Work Gloves (Ace Hardware, Handyman PH)"
        )
        lower.contains("air filter") || (lower.contains("filter") && lower.contains("air")) -> ToolDetailInfo(
            name = "New Engine Air Filter",
            usage = "Traps dust, road dirt, sand, and leaves before intake air enters the engine cylinders. Drop new filter element squarely into lower airbox housing with perimeter rubber seal facing flush.",
            tip = "Inspect air filter pleats every 5,000 km; replace every 10,000 – 15,000 km (or sooner if driving in dusty city traffic).",
            recommendedBrand = "Vic / Toyota Genuine / Bosch / Works Engineering (EasyParts PH, Blade, Ace Hardware, & PH Auto Supply)",
            replacementMileage = "Compatible Air Filters by Vehicle Model:\n" +
                    "🚗 Toyota Vios (1.3L / 1.5L 1NZ-FE / 2NR-FE): Vic A-1019 / Toyota Genuine 17801-0M020 / 17801-21050 / Bosch AF-1019 / Works Engineering Washable Drop-In Filter\n" +
                    "🚗 Toyota Wigo (1.0L 1KR-VE): Vic A-1025 / Toyota Genuine 17801-BZ080 / 17801-B0010 / Bosch AF-1025 / Works Engineering High-Flow Filter"
        )
        lower.contains("towel") || lower.contains("shop towel") -> ToolDetailInfo(
            name = "Clean Shop Towel",
            usage = "Plush gray microfiber towel used to wipe away dust, sand, and debris from the lower air filter box interior and surrounding intake seal lips.",
            tip = "Do NOT use compressed air to blow dust inside the airbox; loose sand can enter the open throttle body intake tube!",
            recommendedBrand = "Microtex Microfiber Shop Towel / 3M Cloth (Ace Hardware, Handyman, Blade PH)"
        )
        lower.contains("oil filter wrench") || lower.contains("filter cup") || lower.contains("strap wrench") -> ToolDetailInfo(
            name = "Oil Filter Wrench",
            usage = "Band/Strap or 65mm 14-Flute cup wrench used to loosen stuck or overtightened oil filters counter-clockwise during an oil change.",
            tip = "Use wrench for REMOVAL only; install new filter hand-tight to avoid damaging the rubber O-ring gasket.",
            recommendedBrand = "Toptul / Stanley / King Tony 65mm Filter Cup & Band Wrench (Ace Hardware, Handyman, Blade PH)"
        )
        lower.contains("drain pan") || lower.contains("oil pan") -> ToolDetailInfo(
            name = "Oil Drain Pan",
            usage = "Low-profile 7L–10L plastic basin with pouring spout positioned under the engine oil pan drain plug to catch and contain hot used motor oil.",
            tip = "Position pan slightly forward of the drain bolt to account for the initial outward oil stream arc.",
            recommendedBrand = "Toptul / Stanley 10L Waste Oil Drain Basin (Ace Hardware, Handyman, PH Auto Supply)"
        )
        lower.contains("funnel") -> ToolDetailInfo(
            name = "Oil Pouring Funnel",
            usage = "Wide-mouth funnel inserted into the valve cover oil filler neck to pour fresh engine oil cleanly without spilling onto hot engine manifolds.",
            tip = "Ensure interior walls of funnel are wiped completely clean of dust before pouring fresh oil.",
            recommendedBrand = "Toptul / Stanley Flexible Spout Funnel (Ace Hardware, Handyman PH)"
        )
        lower.contains("filter") && !lower.contains("air") -> ToolDetailInfo(
            name = "New Engine Oil Filter",
            usage = "Filters out microscopic metal shavings, carbon soot, and debris from engine oil. Always lubricate new rubber O-ring with clean oil and hand-tighten 3/4 turn after gasket contact.",
            tip = "Verify old rubber gasket came off with old filter before installing new one to prevent double-gasket blowout leaks.",
            recommendedBrand = "Vic / Toyota Genuine / Bosch / Honda Genuine Filters (EasyParts PH, Blade, Ace Hardware, & PH Auto Supply)",
            replacementMileage = "Recommended Filters by Engine Type:\n" +
                    "• Toyota 1NZ-FE / 2NR-FE (Vios), 1KR-VE (Wigo), Fortuner: Vic C-110 / Toyota Genuine 90915-YZZD2 / YZZE1 / Bosch O1182\n" +
                    "• Honda L15 / R18 (City, Civic, CR-V): Vic C-809 / Honda Genuine 15400-PLM-A02\n" +
                    "• Nissan HR16 / QR25 (Almera, Navara, Terra): Vic C-224 / Nissan Genuine OEM\n" +
                    "• Mitsubishi 4A91 / 4N15 (Xpander, Montero): Vic C-415 / Mitsubishi Genuine OEM"
        )
        lower.contains("engine oil") || lower.contains("fresh oil") || lower.contains("motor oil") -> ToolDetailInfo(
            name = "New Engine Oil",
            usage = "Lubricates internal engine bearings, pistons, and camshafts. Top up to FULL dipstick mark using correct viscosity grade specified for your engine.",
            tip = "Check oil level on dipstick after running engine for 1 minute; top up if needed as new filter fills with oil.",
            recommendedBrand = "Shell Helix / Castrol / Mobil 1 / Toyota Genuine Oil (Ace Hardware, Handyman, Blade, PH Gas Stations)",
            replacementMileage = "Recommended Oil Viscosity by Engine Type:\n" +
                    "• 0W-20 Full Synthetic (3-Cyl & Hybrids - Toyota Wigo 1KR-VE, Raize 1WA, Honda City): Shell Helix Ultra 0W-20 / Castrol EDGE 0W-20 / Toyota Genuine 0W-20 (10,000 km / 1 Yr)\n" +
                    "• 5W-30 Full Synthetic (4-Cyl Gasoline - Toyota Vios 1NZ/2NR, Altis, Mitsubishi Xpander): Shell Helix HX8 5W-30 / Castrol Magnatec 5W-30 / Mobil 1 5W-30 (10,000 km / 1 Yr)\n" +
                    "• 10W-40 Semi-Synthetic (High-Mileage >100,000 km Engines): Shell Helix HX7 10W-40 / Castrol Magnatec 10W-40 (5,000–7,000 km / 6 Mos)\n" +
                    "• 5W-40 / 15W-40 CRDi Diesel (Fortuner/Hilux 1GD/2GD, Montero 4N15): Shell Helix Ultra Diesel 5W-40 / Mobil Delvac 1 5W-40 (10,000 km / 1 Yr)"
        )
        lower.contains("brake pad") || lower.contains("brake pads") || lower.contains("break pad") || lower.contains("break pads") || lower.contains("brembo") || lower.contains("advics") -> ToolDetailInfo(
            name = "Ceramic Brake Pads",
            usage = "High-friction ceramic pads installed inside front/rear brake calipers. When brake pedal is pressed, hydraulic pressure squeezes pads against rotor discs to decelerate the vehicle safely.",
            tip = "Always replace brake pads in complete axle pairs (both left and right wheels). Apply a thin coat of high-temp anti-squeal brake paste to metal backings (NEVER on friction material).",
            recommendedBrand = "Brembo Ceramic (Red Shim) / Advics (Toyota Japan OEM) / Akebono / Bendix General CT (EasyParts PH, Blade, Ace Hardware, & PH Auto Supply)",
            replacementMileage = "Safe Replacement & Inspection:\n" +
                    "• Inspection Interval: Check pad thickness every 10,000 km\n" +
                    "• Minimum Safe Thickness: Replace immediately when friction lining wears below 3.0mm (1/8 in)\n" +
                    "• Typical Lifespan: 30,000 – 50,000 km (20,000 – 30,000 mi) depending on PH city traffic and braking habits"
        )
        lower.contains("coolant") || lower.contains("prestone") -> ToolDetailInfo(
            name = "Prestone Ready-to-Use Coolant",
            usage = "Pre-mixed 50/50 ethylene glycol coolant used to top up the translucent plastic reservoir to the FULL line, preventing engine overheating, rust, and scale in radiator passages.",
            tip = "NEVER open the radiator cap or reservoir cap when the engine is warm or hot; extreme pressure can cause boiling spray and severe burns.",
            recommendedBrand = "Prestone Coolant Ready To Use (Yellow Bottle) / Toyota Genuine SLLC Pink (Ace Hardware, Handyman, Blade, & True Value PH)",
            replacementMileage = "Coolant Colors & Engine Compatibility:\n" +
                    "🌸 Pink (OAT / SLLC): Toyota (Vios 1NZ/2NR, Wigo 1KR-VE, Fortuner, Innova), Lexus, Daihatsu (160,000 km / 5 Yrs)\n" +
                    "🟢 Green (IAT / Conventional): Pre-2004 Asian & Universal engines (Nissan, Mitsubishi, Isuzu, Hyundai, Kia) (30,000–45,000 km / 2 Yrs)\n" +
                    "🔵 Blue (Asian HOAT): Honda (Type 2), Nissan (Blue SLLC), Subaru, Mitsubishi (100,000 km / 5 Yrs)\n" +
                    "🟡 Yellow / Orange (Dex-Cool / OAT): GM (Chevrolet, Opel), Ford, & All-Makes Universal Top-Up (240,000 km / 5 Yrs)"
        )
        lower.contains("tire pressure") || lower.contains("pressure gauge") -> ToolDetailInfo(
            name = "Tire Pressure Gauge & Inflator",
            usage = "Measures compressed air pressure inside all 4 tires (plus spare). Match cold inflation pressure to the driver door-jamb sticker specification (typically 32–35 PSI).",
            tip = "Always measure tire pressure when tires are COLD (parked at least 3 hours) for accurate readings.",
            recommendedBrand = "Toptul / Stanley / Michelin Tire Pressure Gauge (Ace Hardware, Handyman, Blade PH)"
        )
        lower.contains("tread") -> ToolDetailInfo(
            name = "Tire Tread Depth Gauge",
            usage = "Measures remaining tire tread depth in 32nds of an inch or millimeters. Push probe into main tread grooves; replacing tires when tread wears down to 1.6mm (2/32\") wear bar indicators.",
            tip = "Check inner, center, and outer tread grooves across each tire to detect uneven wheel alignment wear early.",
            recommendedBrand = "Toptul / Stanley / Lisle Tread Depth Gauge (Blade Auto Center, Concorde, PH Auto Supply)"
        )
        lower.contains("rag") || lower.contains("microfiber") -> ToolDetailInfo(
            name = "Microfiber Shop Rag",
            usage = "Plush lint-free microfiber towel used to wipe engine oil dipsticks clean during level checks, wipe fluid reservoir caps, and clean battery terminal dust.",
            tip = "Use clean, lint-free towels to prevent introducing fibers or dirt into open dipstick tubes or fluid reservoirs.",
            recommendedBrand = "Microtex Microfiber Towel / 3M Microfiber Cloth (Ace Hardware, Handyman, Blade, Supermarkets PH)"
        )
        lower.contains("flashlight") || lower.contains("penlight") -> ToolDetailInfo(
            name = "LED Inspection Flashlight",
            usage = "High-intensity beam illuminates dark engine bay crevices, lower undercarriage, brake calipers, and behind body panels during 360° walkaround inspection.",
            tip = "Look for wet fluid sheen on hose fittings, cracked serpentine belts, or battery case swelling in dark engine corners.",
            recommendedBrand = "Olight / Nitecore / Philips Penlight / Energizer LED Flashlight (Ace Hardware, Handyman, Shopee/Lazada PH)"
        )
        lower.contains("cleaner") -> ToolDetailInfo(
            name = "WD-40 Specialist Throttle Body Cleaner",
            usage = "Fast-acting aerosol cleaner formulated to dissolve carbon, gum, and varnish buildup around the throttle body valve plate and bore without damaging sensor coatings.",
            tip = "Spray onto a clean microfiber cloth or toothbrush first; NEVER spray aerosol directly into the electronic ETCS motor wiring connector housing!",
            recommendedBrand = "WD-40 Specialist Throttle Body, Carb & Choke Cleaner / CRC Clean-R-Carb (Ace Hardware, Handyman, True Value, & Blade PH)"
        )
        lower.contains("toothbrush") || lower.contains("cleaning brush") -> ToolDetailInfo(
            name = "Soft Toothbrush / Cleaning Brush",
            usage = "Soft nylon bristles allow gentle scrubbing of stubborn carbon crust around the throttle valve perimeter without scratching precision-machined aluminum bore surfaces.",
            tip = "Gently push the throttle valve plate open with fingers while brushing; do NOT force the internal motor gears abruptly.",
            recommendedBrand = "Soft Nylon Toothbrush / Detail Brush Set (Supermarkets & Hardware Stores PH)"
        )
        lower.contains("gasket") -> ToolDetailInfo(
            name = "Toyota Genuine Throttle Body Gasket",
            usage = "Single-use molded rubber/mesh gasket placed between throttle body flange and intake manifold to prevent vacuum leaks, erratic high idling, or lean DTC codes.",
            tip = "Always clean manifold mating surface thoroughly before seating new gasket. Torque mounting bolts in cross-pattern to 10 Nm (7 ft-lb).",
            recommendedBrand = "Toyota Genuine Parts (22271-0M030 / 22271-21020) (Toyota PH Dealerships / Saiko Automotive PH)"
        )
        lower.contains("multimeter") -> ToolDetailInfo(
            name = "Digital Multimeter",
            usage = "Measures ETCS throttle actuator motor coil resistance (spec: 0.3 – 10.0 Ω across terminals 1 & 2) and checks 12.4V+ battery power supply before teardown.",
            tip = "Turn ignition OFF and disconnect 6-pin harness connector before measuring motor coil resistance across pins.",
            recommendedBrand = "Sanwa (Japan) / Uni-T / Fluke / Aneng Digital Multimeter (Ace Hardware, Handyman, Deeco Electronics PH)"
        )
        lower.contains("screwdriver") -> ToolDetailInfo(
            name = "Flathead Screwdriver",
            usage = "Used to loosen air intake duct hose clamps, pry plastic beauty cover retaining clips, and safely disconnect wiring harness locking tabs.",
            tip = "Never force plastic clips when cold; push the release tab firmly before pulling.",
            recommendedBrand = "Stanley / Toptul / Vessel (Available in Ace Hardware, Handyman, & True Value PH)"
        )
        lower.contains("gap") || lower.contains("feeler") || lower.contains("gapper") -> ToolDetailInfo(
            name = "Spark Plug Gap Gauge",
            usage = "Measures the precise distance between the center electrode and ground strap (typically 1.1mm / 0.044 in for Vios). Use the gap adjustment slot to carefully bend the ground strap if needed.",
            tip = "Avoid putting pressure against delicate Iridium or Platinum center electrode tips during measurement.",
            recommendedBrand = "Toptul / Stanley / Lisle (Available in Blade Auto Center, Concorde, & PH Auto Supply)"
        )
        lower.contains("spark plug socket") -> ToolDetailInfo(
            name = "5/8\" (16mm) Spark Plug Socket",
            usage = "Deep socket equipped with an internal rubber grommet or magnet that securely grips the ceramic spark plug body, allowing safe removal and installation down deep cylinder head wells.",
            tip = "Ensure the socket is fully seated vertically over the spark plug hex before unthreading.",
            recommendedBrand = "Toptul / Stanley / King Tony 3/8\" Drive Magnetic Deep Socket"
        )
        lower.contains("spark plug") && !lower.contains("socket") -> ToolDetailInfo(
            name = "Spark Plug",
            usage = "Ignites the compressed air-fuel mixture in the cylinder. Inspect electrode color for oil soot or wear, and hand-thread new plug clockwise into aluminum cylinder head.",
            tip = "Hand-thread first to prevent stripping aluminum threads.",
            recommendedBrand = "NGK Laser Iridium (ILKAR7B11) or Denso Iridium Power (OEM Toyota PH Spec)",
            replacementMileage = "Safe Replacement Intervals:\n" +
                    "• Copper / Nickel: 30,000 – 45,000 km (20,000 – 30,000 mi)\n" +
                    "• Single Platinum: 80,000 – 100,000 km (50,000 – 60,000 mi)\n" +
                    "• Double Iridium / OEM Laser Iridium: 100,000 – 160,000 km (60,000 – 100,000 mi)"
        )
        lower.contains("socket") || lower.contains("ratchet") -> ToolDetailInfo(
            name = "8mm & 10mm Sockets & Ratchet",
            usage = "Used to remove the plastic engine top cover (10mm bolts) and coil pack retaining flange bolts (8mm/10mm).",
            tip = "Turn counter-clockwise to loosen. Store removed fasteners in a magnetic tray.",
            recommendedBrand = "Toptul / King Tony / Stanley 1/4\" or 3/8\" Socket Set (CR-V Chrome Vanadium)"
        )
        lower.contains("torque wrench") -> ToolDetailInfo(
            name = "Torque Wrench",
            usage = "Tightens new spark plugs to factory torque specifications (18–25 Nm / 13–18 lb-ft). Click mechanism prevents over-tightening into soft aluminum cylinder heads.",
            tip = "Always torque on a completely cold engine to avoid thread stripping.",
            recommendedBrand = "Toptul / King Tony / Stanley Micrometer Torque Wrench (3/8\" Drive)"
        )
        lower.contains("universal") || lower.contains("swivel") || lower.contains("extension") -> ToolDetailInfo(
            name = "Universal Joint / Swivel Extension",
            usage = "Provides flexible angling between socket and ratchet extension bar when working in tight engine bay spaces near the firewall.",
            tip = "Maintain a steady upward pull aligned with the spark plug axis.",
            recommendedBrand = "Toptul / King Tony 3/8\" Drive Universal Joint Adapter"
        )
        lower.contains("dielectric") || lower.contains("grease") -> ToolDetailInfo(
            name = "Dielectric Grease",
            usage = "Silicone-based non-conductive grease applied in a thin bead inside the rubber ignition coil boot opening before reinstalling onto spark plug terminal.",
            tip = "Seals out moisture and dirt, prevents rubber boot tearing, and stops high-voltage flashover. Do NOT coat electrical metal contacts.",
            recommendedBrand = "Permatex Dielectric Tune-Up Grease / Versachem (Available in Ace Hardware, True Value, & Blade PH)"
        )
        else -> ToolDetailInfo(
            name = toolName,
            usage = "Required tool / supply for completing this maintenance procedure safely.",
            tip = "Refer to the step-by-step checklist for specific usage moments."
        )
    }
}

@Composable
fun ToolsPrepDialog(
    difficultyText: String,
    estTimeText: String,
    toolsList: List<String>,
    safetyChecklist: List<String>,
    showSafetyChecklist: Boolean = true,
    onReadyStart: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val checkedMap = remember { mutableStateMapOf<Int, Boolean>() }
    val allChecked = safetyChecklist.isEmpty() || safetyChecklist.indices.all { checkedMap[it] == true }
    var selectedToolForInfo by remember { mutableStateOf<String?>(null) }
    val maxDialogHeight = (LocalConfiguration.current.screenHeightDp * 0.88f).dp

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = modifier
                .fillMaxWidth(0.94f)
                .heightIn(max = maxDialogHeight),
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.5.dp, ThemeRed),
            shadowElevation = 12.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_check_white),
                        contentDescription = "Prep Icon",
                        tint = ThemeRed,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (showSafetyChecklist) "🧰 Before You Begin" else "🧰 Required Tools & Supplies",
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back_red),
                            contentDescription = "Close",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .size(20.dp)
                                .rotate(270f)
                        )
                    }
                }

                // Difficulty & Est. Time Status Badge
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(1.dp, ThemeRed)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Difficulty: $difficultyText",
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "⏱ Est. Time: $estTimeText",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                // Section 1: Required Tools & Supplies
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "REQUIRED TOOLS & SUPPLIES",
                        color = ThemeRed,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.08.sp
                    )
                    Text(
                        text = "Tap tool for instructions",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Tool Cards Grid
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    toolsList.chunked(2).forEach { pair ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            pair.forEach { tool ->
                                ToolCard(
                                    text = tool,
                                    onClick = { selectedToolForInfo = tool },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (pair.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }

                if (showSafetyChecklist) {
                    HorizontalDivider(
                        modifier = Modifier.padding(bottom = 16.dp),
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                    )

                    // Section 2: Safety & Pre-Repair Checklist
                    Text(
                        text = "SAFETY & PRE-REPAIR CHECKLIST",
                        color = ThemeRed,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.08.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    safetyChecklist.forEachIndexed { index, safetyItem ->
                        val isChecked = checkedMap[index] ?: false
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { checkedMap[index] = !isChecked }
                                .padding(bottom = 8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Checkbox(
                                checked = isChecked,
                                onCheckedChange = { checkedMap[index] = it },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = ThemeRed,
                                    uncheckedColor = MaterialTheme.colorScheme.outline
                                ),
                                modifier = Modifier.padding(top = 0.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = safetyItem,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 13.5.sp,
                                lineHeight = 19.sp,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Ready Button
                    Button(
                        onClick = {
                            onReadyStart()
                            onDismiss()
                        },
                        enabled = allChecked,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ThemeRed,
                            disabledContainerColor = ThemeRed.copy(alpha = 0.4f),
                            contentColor = Color.White,
                            disabledContentColor = Color.White.copy(alpha = 0.6f)
                        )
                    ) {
                        Text(
                            text = "I'm Ready — Start Guide",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.height(8.dp))

                    // Back to Guide Button
                    Button(
                        onClick = onDismiss,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ThemeRed,
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = "Back to Guide",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }

    // Tool Detail Info Popup Dialog
    if (selectedToolForInfo != null) {
        ToolInfoDetailDialog(
            toolName = selectedToolForInfo!!,
            onDismiss = { selectedToolForInfo = null }
        )
    }
}

@Composable
private fun ToolCard(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val imageRes = getToolImageRes(text)
    Surface(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (imageRes != null) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = text,
                    modifier = Modifier
                        .size(52.dp)
                        .padding(bottom = 6.dp)
                )
            } else {
                Icon(
                    painter = painterResource(id = R.drawable.ic_checklist),
                    contentDescription = text,
                    tint = ThemeRed,
                    modifier = Modifier
                        .size(36.dp)
                        .padding(bottom = 6.dp)
                )
            }
            Text(
                text = text,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 15.sp
            )
        }
    }
}

@Composable
private fun ToolInfoDetailDialog(
    toolName: String,
    onDismiss: () -> Unit
) {
    val info = getToolDetailInfo(toolName)
    val imageRes = getToolImageRes(toolName)
    val maxDialogHeight = (LocalConfiguration.current.screenHeightDp * 0.88f).dp

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.5.dp, ThemeRed),
            shadowElevation = 12.dp,
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .heightIn(max = maxDialogHeight)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                // Header (Title + Close Button)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = info.name,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(30.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back_red),
                            contentDescription = "Close",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .size(20.dp)
                                .rotate(270f)
                        )
                    }
                }

                // Inner Scrollable Body
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState())
                ) {
                    // Image Thumbnail
                    if (imageRes != null) {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
                            modifier = Modifier
                                .align(Alignment.CenterHorizontally)
                                .padding(bottom = 16.dp)
                        ) {
                            Image(
                                painter = painterResource(id = imageRes),
                                contentDescription = info.name,
                                modifier = Modifier
                                    .size(110.dp)
                                    .padding(14.dp)
                            )
                        }
                    }

                    // Recommended PH Brand Section
                    if (info.recommendedBrand != null) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            border = BorderStroke(1.dp, ThemeRed),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 14.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = "🇵🇭 RECOMMENDED BRANDS (PH)",
                                    color = ThemeRed,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.5.sp,
                                    modifier = Modifier.padding(bottom = 6.dp)
                                )
                                Text(
                                    text = info.recommendedBrand,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontSize = 13.5.sp,
                                    lineHeight = 19.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }

                    // How to Use Section
                    Text(
                        text = "HOW TO USE",
                        color = ThemeRed,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )

                    Text(
                        text = info.usage,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 14.sp,
                        lineHeight = 21.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 14.dp)
                    )

                    // Safe Replacement Interval / Color Guide Section
                    if (info.replacementMileage != null) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            border = BorderStroke(1.dp, ThemeRed.copy(alpha = 0.5f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 14.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = "⏱ SAFE REPLACEMENT & COLOR GUIDE",
                                    color = ThemeRed,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.5.sp,
                                    modifier = Modifier.padding(bottom = 8.dp)
                                )

                                val lines = info.replacementMileage.split("\n").filter { it.isNotBlank() }
                                lines.forEach { line ->
                                    if (line.contains(":")) {
                                        val parts = line.split(":", limit = 2)
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 4.dp)
                                        ) {
                                            Text(
                                                text = parts[0].trim(),
                                                color = MaterialTheme.colorScheme.onSurface,
                                                fontSize = 13.5.sp,
                                                fontWeight = FontWeight.Bold,
                                                lineHeight = 18.sp
                                            )
                                            Text(
                                                text = parts[1].trim(),
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                fontSize = 13.sp,
                                                lineHeight = 18.sp,
                                                modifier = Modifier.padding(top = 2.dp)
                                            )
                                        }
                                    } else {
                                        Text(
                                            text = line.trim(),
                                            color = MaterialTheme.colorScheme.onSurface,
                                            fontSize = 13.5.sp,
                                            lineHeight = 19.sp,
                                            fontWeight = FontWeight.Medium,
                                            modifier = Modifier.padding(vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Pro Tip Section
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(
                                text = "💡 Tip: ",
                                color = ThemeRed,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = info.tip,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 13.sp,
                                lineHeight = 19.sp,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Got it Button
                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ThemeRed)
                ) {
                    Text(
                        text = "Got it",
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ToolsPrepDialogPreview() {
    AutoMekanikoTheme {
        ToolsPrepDialog(
            difficultyText = "Moderate",
            estTimeText = "30–40 mins",
            toolsList = listOf(
                "Stanley / Toptul Screwdriver",
                "Toptul / Stanley Gap Gauge",
                "Toptul / King Tony 8mm & 10mm Sockets",
                "NGK / Denso Spark Plug",
                "Toptul 5/8\" (16mm) Spark Plug Socket",
                "Toptul / Stanley Torque Wrench",
                "Toptul Universal Joint & Extension",
                "Permatex Dielectric Grease"
            ),
            safetyChecklist = listOf(
                "Allow engine to cool down to ambient temperature to prevent thread damage",
                "Disconnect negative battery cable before touching ignition harness",
                "Keep area around spark plug wells free of dirt and debris"
            ),
            onReadyStart = {},
            onDismiss = {}
        )
    }
}
