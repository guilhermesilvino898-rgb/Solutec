package br.com.solutec.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF071326)
private val Panel = Color(0xFF10213B)
private val Cyan = Color(0xFF00D9F5)
private val Purple = Color(0xFF8B5CF6)
private val Green = Color(0xFF10D6A0)
private val White = Color(0xFFF4F8FF)
private val Muted = Color(0xFF9FB2CC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SolutecApp() }
    }
}

@Composable
fun SolutecApp() {
    var selected by remember { mutableStateOf("Dashboard") }
    var dark by remember { mutableStateOf(true) }
    val background = if (dark) Navy else Color(0xFFF1F5F9)
    val foreground = if (dark) White else Color(0xFF10213B)
    val panel = if (dark) Panel else Color.White

    MaterialTheme(colorScheme = if (dark) darkColorScheme(
        background = Navy, surface = Panel, primary = Cyan, secondary = Purple
    ) else lightColorScheme(
        background = Color(0xFFF1F5F9), surface = Color.White, primary = Color(0xFF087E9B)
    )) {
        Row(Modifier.fillMaxSize().background(background)) {
            NavigationRail(
                containerColor = panel,
                contentColor = foreground,
                header = {
                    Text("S", color = Cyan, fontSize = 34.sp, fontWeight = FontWeight.Black,
                        modifier = Modifier.padding(16.dp))
                }
            ) {
                val items = listOf(
                    "Dashboard" to Icons.Default.Dashboard,
                    "Chamados" to Icons.Default.ConfirmationNumber,
                    "Técnicos" to Icons.Default.Groups,
                    "Clientes" to Icons.Default.People,
                    "Equipamentos" to Icons.Default.Devices,
                    "Agenda" to Icons.Default.CalendarMonth,
                    "Relatórios" to Icons.Default.BarChart,
                    "ORION AI" to Icons.Default.AutoAwesome,
                    "Configurações" to Icons.Default.Settings
                )
                items.forEach { (label, icon) ->
                    NavigationRailItem(
                        selected = selected == label,
                        onClick = { selected = label },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label, fontSize = 9.sp) },
                        alwaysShowLabel = false
                    )
                }
            }
            Column(Modifier.fillMaxSize().padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("SOLUTEC", color = Cyan, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text(selected, color = foreground, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    }
                    IconButton(onClick = { dark = !dark }) {
                        Icon(Icons.Default.DarkMode, contentDescription = "Alternar tema", tint = foreground)
                    }
                }
                Spacer(Modifier.height(16.dp))
                when (selected) {
                    "Dashboard" -> DashboardContent(panel, foreground)
                    "Chamados" -> TicketsContent(panel, foreground)
                    "ORION AI" -> OrionContent(panel, foreground)
                    "Configurações" -> SettingsContent(panel, foreground, dark) { dark = it }
                    else -> PlaceholderContent(selected, panel, foreground)
                }
            }
        }
    }
}

@Composable
fun DashboardContent(panel: Color, fg: Color) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Visão geral do sistema", color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricCard("128", "Total", Cyan, panel, Modifier.weight(1f))
                MetricCard("72", "Concluídos", Green, panel, Modifier.weight(1f))
            }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricCard("38", "Em andamento", Purple, panel, Modifier.weight(1f))
                MetricCard("18", "Abertos", Color(0xFFFFB547), panel, Modifier.weight(1f))
            }
            Spacer(Modifier.height(10.dp))
            MetricCard("7", "Urgentes", Color(0xFFFF5874), panel, Modifier.fillMaxWidth())
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = panel), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(16.dp)) {
                    Text("Atividade recente", color = fg, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))
                    ActivityLine("Chamado #1284 resolvido", "Técnico: Carlos", Green)
                    ActivityLine("Chamado #1283 em andamento", "Técnica: Ana Souza", Color(0xFFFFB547))
                    ActivityLine("Novo chamado #1285", "Solicitante: Maria Oliveira", Cyan)
                }
            }
        }
        item {
            Text("Os números apresentados são demonstrativos.", color = Muted, fontSize = 11.sp)
        }
    }
}

@Composable
fun MetricCard(value: String, label: String, accent: Color, panel: Color, modifier: Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = panel),
        shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(14.dp)) {
            Text(value, color = accent, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text(label, color = White, fontSize = 12.sp)
        }
    }
}

@Composable
fun ActivityLine(title: String, subtitle: String, color: Color) {
    Row(Modifier.padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(9.dp).background(color, RoundedCornerShape(50)))
        Spacer(Modifier.width(10.dp))
        Column {
            Text(title, color = White, fontSize = 13.sp, fontWeight = FontWeight.Medium)
            Text(subtitle, color = Muted, fontSize = 11.sp)
        }
    }
}

@Composable
fun TicketsContent(panel: Color, fg: Color) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf("Normal") }
    var created by remember { mutableStateOf(listOf("Falha de conexão — Alta", "Computador não inicia — Normal")) }
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Novo chamado", color = fg, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            OutlinedTextField(title, { title = it }, label = { Text("Título") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(description, { description = it }, label = { Text("Descreva o problema") }, modifier = Modifier.fillMaxWidth())
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Prioridade:", color = fg)
                Spacer(Modifier.width(8.dp))
                listOf("Baixa", "Normal", "Alta", "Urgente").forEach {
                    FilterChip(selected = priority == it, onClick = { priority = it },
                        label = { Text(it, fontSize = 10.sp) })
                    Spacer(Modifier.width(3.dp))
                }
            }
            Button(onClick = {
                if (title.isNotBlank()) {
                    created = listOf("$title — $priority") + created
                    title = ""; description = ""; priority = "Normal"
                }
            }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF087E9B))) {
                Icon(Icons.Default.Add, contentDescription = null)
                Text(" Criar chamado")
            }
        }
        item { Text("Chamados recentes", color = fg, fontWeight = FontWeight.Bold) }
        items(created.size) { index ->
            Card(colors = CardDefaults.cardColors(containerColor = panel)) {
                Text(created[index], color = fg, modifier = Modifier.padding(14.dp))
            }
        }
    }
}

@Composable
fun OrionContent(panel: Color, fg: Color) {
    var question by remember { mutableStateOf("") }
    var messages by remember { mutableStateOf(listOf("Olá! Sou ORION, assistente da SOLUTEC. Minha conexão com IA será ativada após configurar uma API.")) }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(colors = CardDefaults.cardColors(containerColor = panel)) {
            Column(Modifier.padding(16.dp)) {
                Text("✦ ORION AI", color = Cyan, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text("Assistente operacional • modo local", color = Muted, fontSize = 12.sp)
            }
        }
        messages.forEach { msg -> Text(msg, color = fg, modifier = Modifier.fillMaxWidth()
            .background(panel, RoundedCornerShape(14.dp)).padding(14.dp)) }
        Spacer(Modifier.weight(1f))
        OutlinedTextField(question, { question = it }, modifier = Modifier.fillMaxWidth(),
            label = { Text("Digite sua pergunta") })
        Button(onClick = {
            if (question.isNotBlank()) {
                messages = messages + "Você: $question" +
                    "ORION: Ainda estou em modo local. A integração com IA será configurada no backend."
                question = ""
            }
        }, modifier = Modifier.fillMaxWidth()) { Text("Enviar mensagem") }
    }
}

@Composable
fun SettingsContent(panel: Color, fg: Color, dark: Boolean, onDarkChange: (Boolean) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Aparência", color = fg, fontWeight = FontWeight.Bold)
        Card(colors = CardDefaults.cardColors(containerColor = panel)) {
            Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("Tema escuro", color = fg, modifier = Modifier.weight(1f))
                Switch(checked = dark, onCheckedChange = onDarkChange)
            }
        }
        Text("Temas adicionais (em preparação): Black & Gold e Grafite Neon.", color = Muted)
    }
}

@Composable
fun PlaceholderContent(name: String, panel: Color, fg: Color) {
    Card(colors = CardDefaults.cardColors(containerColor = panel)) {
        Column(Modifier.padding(18.dp)) {
            Text(name, color = fg, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text("Módulo estrutural criado. Próxima etapa: implementar cadastro, edição, filtros e persistência.", color = Muted)
        }
    }
}
