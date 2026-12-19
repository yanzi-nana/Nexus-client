package org.nexus.client

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.nexus.client.core.FeatureModule
import org.nexus.client.core.ModuleRegistry

private val Background = Color(0xFF080D18)
private val Panel = Color(0xCC111C2D)
private val Accent = Color(0xFF42C8FF)
private val Muted = Color(0xFF91A5BA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { NexusApp() } }
    }
}

@Composable
private fun NexusApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    Scaffold(
        containerColor = Background,
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF0C1422)) {
                NavigationBarItem(selectedTab == 0, { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Dashboard, contentDescription = "Dashboard") }, label = { Text("Home") })
                NavigationBarItem(selectedTab == 1, { selectedTab = 1 },
                    icon = { Icon(Icons.Default.Extension, contentDescription = "Módulos") }, label = { Text("Módulos") })
                NavigationBarItem(selectedTab == 2, { selectedTab = 2 },
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Configurações") }, label = { Text("Ajustes") })
            }
        }
    ) { padding ->
        Box(
            Modifier.fillMaxSize().background(
                Brush.linearGradient(listOf(Color(0xFF102C49), Background, Color(0xFF101629)))
            ).padding(padding)
        ) {
            when (selectedTab) {
                0 -> DashboardScreen { selectedTab = 1 }
                1 -> ModulesScreen()
                else -> SettingsScreen()
            }
        }
    }
}

@Composable
private fun DashboardScreen(onOpenModules: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)) {
        item {
            Spacer(Modifier.height(22.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("NEXUS", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Black)
                    Text("CONTROL CENTER", color = Accent, fontSize = 10.sp, letterSpacing = 3.sp)
                }
                Box(Modifier.size(42.dp).background(Accent.copy(alpha = .14f), CircleShape)
                    .border(1.dp, Accent.copy(alpha = .6f), CircleShape), contentAlignment = Alignment.Center) {
                    Text("N", color = Accent, fontWeight = FontWeight.Bold, fontSize = 22.sp)
                }
            }
        }
        item {
            GlassPanel {
                Text("BEM-VINDO AO NEXUS", color = Muted, fontSize = 11.sp, letterSpacing = 1.5.sp)
                Text("Seu espaço. Seu controle.", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                Text("A fundação do aplicativo está pronta para receber os próximos componentes.",
                    color = Muted, fontSize = 13.sp)
                Button(onClick = onOpenModules,
                    colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Background),
                    shape = RoundedCornerShape(12.dp)) {
                    Text("Explorar módulos", fontWeight = FontWeight.Bold)
                }
            }
        }
        item {
            Text("STATUS DO PROJETO", color = Muted, fontSize = 11.sp, letterSpacing = 1.5.sp)
            GlassPanel {
                StatusLine("App Android", "Estrutura inicial", true)
                StatusLine("Interface Compose", "Dashboard inicial", true)
                StatusLine("Integração de conta", "Pendente", false)
                StatusLine("Monitoramento", "Próxima etapa", false)
            }
        }
        item {
            Text("DESTAQUE", color = Muted, fontSize = 11.sp, letterSpacing = 1.5.sp)
            GlassPanel {
                Text("Performance Monitor", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                Text("Painel de métricas do dispositivo e do próprio aplicativo, sem alterar outros processos.",
                    color = Muted, fontSize = 13.sp)
            }
        }
        item { Spacer(Modifier.height(12.dp)) }
    }
}

@Composable
private fun ModulesScreen() {
    val modules = ModuleRegistry.modules
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Spacer(Modifier.height(24.dp))
            Text("MÓDULOS", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
            Text("Recursos independentes do NEXUS", color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(10.dp))
        }
        items(modules, key = { it.id }) { module -> ModuleCard(module) }
        item { Spacer(Modifier.height(12.dp)) }
    }
}

@Composable
private fun ModuleCard(module: FeatureModule) {
    GlassPanel {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(module.title, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Text(module.description, color = Muted, fontSize = 12.sp)
            }
            Text(if (module.isAvailable) "READY" else "SOON",
                color = if (module.isAvailable) Accent else Muted,
                fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun SettingsScreen() {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Spacer(Modifier.height(12.dp))
        Text("AJUSTES", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text("Preferências do aplicativo", color = Muted, fontSize = 13.sp)
        GlassPanel {
            Text("Versão", color = Muted, fontSize = 12.sp)
            Text("NEXUS 0.1.0 · Foundation", color = Color.White, fontSize = 16.sp)
        }
        GlassPanel {
            Text("Conta e licença", color = Muted, fontSize = 12.sp)
            Text("A integração com o serviço de Keys será conectada após definirmos o contrato da API.",
                color = Color.White, fontSize = 13.sp)
        }
        GlassPanel {
            Text("Privacidade", color = Muted, fontSize = 12.sp)
            Text("Sem coleta de dados nesta versão inicial.", color = Color.White, fontSize = 13.sp)
        }
    }
}

@Composable
private fun GlassPanel(content: @Composable () -> Unit) {
    Surface(Modifier.fillMaxWidth().border(1.dp, Color(0x334FCBFF), RoundedCornerShape(20.dp)),
        color = Panel, shape = RoundedCornerShape(20.dp), tonalElevation = 0.dp, shadowElevation = 8.dp) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp), content = content)
    }
}

@Composable
private fun StatusLine(label: String, value: String, ready: Boolean) {
    Row(Modifier.fillMaxWidth().padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(7.dp).background(if (ready) Accent else Muted, CircleShape))
        Text(label, Modifier.weight(1f).padding(start = 10.dp), color = Color.White, fontSize = 13.sp)
        Text(value, color = Muted, fontSize = 11.sp)
    }
}
