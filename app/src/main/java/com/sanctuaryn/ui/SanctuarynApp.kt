package com.sanctuaryn.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val NeonRed = Color(0xFFFF2438)
private val Muted = Color(0xFF969AA5)

@Composable
fun SanctuarynApp() {
    var selected by remember { mutableStateOf("DASHBOARD") }
    var sensitivityX by remember { mutableFloatStateOf(1f) }
    var sensitivityY by remember { mutableFloatStateOf(1f) }
    var acceleration by remember { mutableFloatStateOf(0f) }

    Row(
        modifier = Modifier.fillMaxSize().background(Color(0xFF090A0D))
    ) {
        Column(
            modifier = Modifier.width(220.dp).fillMaxHeight()
                .background(Color(0xFF111319)).padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("SANCTUARYN", color = NeonRed, fontSize = 23.sp, fontWeight = FontWeight.Black)
            Text("GAMING CONTROL SYSTEM", color = Muted, fontSize = 9.sp)
            Spacer(Modifier.height(20.dp))
            listOf("DASHBOARD", "GAME LIBRARY", "MAPPING", "SENSITIVITY", "OVERLAY", "SETTINGS").forEach { item ->
                NavigationEntry(item, selected == item) { selected = item }
            }
            Spacer(Modifier.weight(1f))
            Text("BUILD 0.1.0  •  ANDROID", color = Muted, fontSize = 9.sp)
        }

        Column(
            modifier = Modifier.fillMaxSize().padding(26.dp)
        ) {
            Text(selected, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Configure your gaming workspace", color = Muted, fontSize = 12.sp)
            Spacer(Modifier.height(22.dp))

            when (selected) {
                "DASHBOARD" -> Dashboard()
                "GAME LIBRARY" -> GameLibrary()
                "MAPPING" -> MappingInfo()
                "SENSITIVITY" -> SensitivityPanel(
                    sensitivityX, { sensitivityX = it },
                    sensitivityY, { sensitivityY = it },
                    acceleration, { acceleration = it }
                )
                "OVERLAY" -> OverlayInfo()
                else -> SettingsInfo()
            }
        }
    }
}

@Composable
private fun NavigationEntry(title: String, active: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        color = if (active) Color(0xFF32151C) else Color.Transparent,
        shape = RoundedCornerShape(9.dp),
        modifier = Modifier.fillMaxWidth().then(
            if (active) Modifier.border(1.dp, NeonRed.copy(alpha = .65f), RoundedCornerShape(9.dp))
            else Modifier
        )
    ) {
        Text(title, modifier = Modifier.padding(horizontal = 13.dp, vertical = 12.dp),
            color = if (active) NeonRed else Color(0xFFD4D5DA),
            fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun Panel(title: String, subtitle: String? = null, content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxWidth().background(Color(0xFF15171D), RoundedCornerShape(14.dp))
            .border(1.dp, Color(0xFF292C35), RoundedCornerShape(14.dp)).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        if (subtitle != null) Text(subtitle, color = Muted, fontSize = 11.sp)
        content()
    }
}

@Composable
private fun Dashboard() {
    Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
        Panel("SYSTEM STATUS", "sanctuaryn is ready for configuration", Modifier.weight(1f)) {
            Text("CORE UI ONLINE", color = NeonRed, fontWeight = FontWeight.Bold)
            Text("Input mapping is not enabled in this starter build.", color = Muted, fontSize = 11.sp)
        }
        Panel("QUICK START", "Set up your workspace") {
            Text("1. Add a game to your library", color = Color.White, fontSize = 12.sp)
            Text("2. Configure your visual layout", color = Color.White, fontSize = 12.sp)
            Text("3. Review permissions and settings", color = Color.White, fontSize = 12.sp)
        }
    }
}


@Composable
private fun Panel(title: String, subtitle: String? = null, modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier.fillMaxWidth().background(Color(0xFF15171D), RoundedCornerShape(14.dp))
            .border(1.dp, Color(0xFF292C35), RoundedCornerShape(14.dp)).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        if (subtitle != null) Text(subtitle, color = Muted, fontSize = 11.sp)
        content()
    }
}

@Composable
private fun GameLibrary() {
    Panel("GAME LIBRARY", "Game discovery and launch flow") {
        Text("Your game library is empty.", color = Muted, fontSize = 12.sp)
        Text("The next implementation step is package discovery and launch intents.", color = Color.White, fontSize = 12.sp)
    }
}

@Composable
private fun MappingInfo() {
    Panel("MAPPING WORKSPACE", "Visual configuration prototype") {
        Text("Create and save visual keybinding layouts for supported test apps.", color = Color.White, fontSize = 12.sp)
        Text("No touch injection or competitive-game automation is included.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun SensitivityPanel(
    x: Float, onX: (Float) -> Unit,
    y: Float, onY: (Float) -> Unit,
    acceleration: Float, onAcceleration: (Float) -> Unit
) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Panel("MOUSE SENSITIVITY", "Saved as local configuration") {
                SensitivitySlider("SENSITIVITY X", x, onX)
                SensitivitySlider("SENSITIVITY Y", y, onY)
                SensitivitySlider("ACCELERATION", acceleration, onAcceleration, 0f, 2f)
            }
        }
        item {
            Text("X: ${"%.2f".format(x)}     Y: ${"%.2f".format(y)}     ACC: ${"%.2f".format(acceleration)}",
                color = NeonRed, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun SensitivitySlider(label: String, value: Float, onValue: (Float) -> Unit, min: Float = 0.1f, max: Float = 3f) {
    Text(label, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    Slider(value = value, onValueChange = onValue, valueRange = min..max, colors = SliderDefaults.colors(
        thumbColor = NeonRed, activeTrackColor = NeonRed
    ))
}

@Composable
private fun OverlayInfo() {
    Panel("EDGE OVERLAY", "Thin edge handle concept") {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.width(5.dp).height(62.dp).background(NeonRed, RoundedCornerShape(4.dp)))
            Column {
                Text("NEON EDGE HANDLE", color = Color.White, fontWeight = FontWeight.Bold)
                Text("Overlay permission must be granted in Android settings before the service is started.", color = Muted, fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun SettingsInfo() {
    Panel("APPLICATION SETTINGS", "Device and permission preferences") {
        Text("Landscape interface: enabled", color = Color.White, fontSize = 12.sp)
        Text("Theme: Cyberpunk Neon Red", color = Color.White, fontSize = 12.sp)
        Text("Overlay permission: not requested yet", color = Muted, fontSize = 12.sp)
    }
}
