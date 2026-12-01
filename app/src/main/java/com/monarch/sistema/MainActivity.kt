package com.monarch.sistema

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.monarch.sistema.domain.Player
import com.monarch.sistema.domain.Quest

private val Void = Color(0xFF050B17)
private val Navy = Color(0xFF09182D)
private val Cyan = Color(0xFF63D9FF)
private val Ice = Color(0xFFDCEEFF)
private val Subtle = Color(0xFF91ABC8)
private val Line = Color(0xFF24496B)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(primary = Cyan, background = Void)) {
                MonarchHome()
            }
        }
    }
}

@Composable
private fun MonarchHome() {
    var player by remember { mutableStateOf(Player(name = "CAÇADOR")) }
    var quests by remember {
        mutableStateOf(listOf(
            Quest(1, "Missão de conhecimento", "Estudar ou praticar algo por 20 minutos.", 25),
            Quest(2, "Missão de movimento", "Fazer uma atividade física segura e adequada.", 20),
            Quest(3, "Missão de disciplina", "Concluir uma tarefa que estavas a adiar.", 15)
        ))
    }

    Surface(Modifier.fillMaxSize(), color = Void) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 22.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("MONARCH / PERSONAL SYSTEM", color = Cyan, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(5.dp))
                        Text("STATUS", color = Ice, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Black)
                    }
                    Box(Modifier.border(1.dp, Line, RoundedCornerShape(5.dp)).padding(horizontal = 12.dp, vertical = 7.dp)) {
                        Text("ONLINE", color = Cyan, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                    }
                }
            }
            item {
                HudPanel {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(player.name, color = Ice, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text("CLASSE: CONSTRUTOR DE SI", color = Subtle, style = MaterialTheme.typography.labelSmall)
                            Text("TÍTULO: CAMINHO DO MONARCA", color = Subtle, style = MaterialTheme.typography.labelSmall)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(player.level.toString().padStart(2, '0'), color = Cyan, style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Black)
                            Text("LEVEL", color = Subtle, style = MaterialTheme.typography.labelSmall)
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatusMeter("XP", player.experience.toString() + " / " + player.experienceToNextLevel, player.experienceProgress, Modifier.weight(1f))
                        StatusMeter("RANK", player.rank, (player.level / 100f).coerceIn(0.08f, 1f), Modifier.weight(1f))
                    }
                    Spacer(Modifier.height(8.dp))
                    Text("FADIGA: 0  •  PONTOS DISPONÍVEIS: 0", color = Subtle, style = MaterialTheme.typography.labelSmall)
                }
            }
            item {
                Text("ATRIBUTOS DO JOGADOR", color = Cyan, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                HudPanel {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AttributeCell("FOR", "✦", player.stats.strength, Modifier.weight(1f))
                        AttributeCell("INT", "◈", player.stats.intelligence, Modifier.weight(1f))
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AttributeCell("DISC", "⌁", player.stats.discipline, Modifier.weight(1f))
                        AttributeCell("AUT", "◇", player.stats.selfControl, Modifier.weight(1f))
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AttributeCell("PRE", "◎", player.stats.presence, Modifier.weight(1f))
                        AttributeCell("EST", "⬡", player.stats.stability, Modifier.weight(1f))
                    }
                    Spacer(Modifier.height(10.dp))
                    AttributeCell("SABEDORIA", "△", player.stats.wisdom, Modifier.fillMaxWidth())
                }
            }
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("MISSÕES DIÁRIAS", color = Cyan, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text(quests.count { it.completed }.toString() + "/" + quests.size + " CONCLUÍDAS", color = Subtle, style = MaterialTheme.typography.labelSmall)
                }
            }
            items(quests, key = { it.id }) { quest ->
                HudPanel {
                    Row(verticalAlignment = Alignment.Top) {
                        Column(Modifier.weight(1f)) {
                            Text(quest.title.uppercase(), color = Ice, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(5.dp))
                            Text(quest.description, color = Subtle, style = MaterialTheme.typography.bodySmall)
                            Spacer(Modifier.height(8.dp))
                            Text("+" + quest.rewardXp + " XP", color = Cyan, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        }
                        Button(
                            enabled = !quest.completed,
                            onClick = {
                                quests = quests.map { if (it.id == quest.id) it.complete() else it }
                                player = player.addExperience(quest.rewardXp)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF123D5B), contentColor = Cyan),
                            shape = RoundedCornerShape(6.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(if (quest.completed) "FEITA" else "ACEITAR", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
            item {
                Text("SISTEMA EM DESENVOLVIMENTO • PROGRESSO TEMPORÁRIO", color = Subtle, style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}

@Composable
private fun HudPanel(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth()
            .background(Navy, RoundedCornerShape(8.dp))
            .border(1.dp, Line, RoundedCornerShape(8.dp))
            .padding(15.dp),
        content = content
    )
}

@Composable
private fun StatusMeter(label: String, value: String, progress: Float, modifier: Modifier = Modifier) {
    Column(modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(label, color = Subtle, style = MaterialTheme.typography.labelSmall, modifier = Modifier.weight(1f))
            Text(value, color = Ice, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { progress.coerceIn(0f, 1f) },
            modifier = Modifier.fillMaxWidth().height(5.dp),
            color = Cyan,
            trackColor = Line
        )
    }
}

@Composable
private fun AttributeCell(label: String, symbol: String, value: Int, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.background(Color(0xFF071426), RoundedCornerShape(5.dp))
            .border(1.dp, Line.copy(alpha = 0.65f), RoundedCornerShape(5.dp))
            .padding(horizontal = 10.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(symbol, color = Cyan, fontWeight = FontWeight.Bold)
        Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text(label, color = Subtle, style = MaterialTheme.typography.labelSmall)
            Text(value.toString(), color = Ice, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        }
    }
}
