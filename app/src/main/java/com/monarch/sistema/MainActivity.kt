package com.monarch.sistema

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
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

private val Background = Color(0xFF0C111A)
private val Panel = Color(0xFF172232)
private val Accent = Color(0xFF67B7FF)
private val Muted = Color(0xFF9AAFC8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Accent,
                background = Background,
                surface = Panel
            )) {
                MonarchHome()
            }
        }
    }
}

@Composable
private fun MonarchHome() {
    var player by remember { mutableStateOf(Player()) }
    var quests by remember {
        mutableStateOf(listOf(
            Quest(1, "Missão de aprendizagem", "Estudar ou praticar durante 20 minutos.", 25),
            Quest(2, "Missão de movimento", "Fazer uma atividade física adequada e segura.", 20),
            Quest(3, "Missão de organização", "Organizar uma tarefa ou espaço.", 15)
        ))
    }

    Surface(modifier = Modifier.fillMaxSize(), color = Background) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("MONARCH SYSTEM", color = Accent, style = MaterialTheme.typography.labelLarge)
                Spacer(Modifier.height(6.dp))
                Text("STATUS", color = Color.White, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
            }
            item {
                Column(
                    modifier = Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(20.dp)).padding(18.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(player.name, color = Color.White, fontWeight = FontWeight.Bold)
                            Text("Rank ${player.rank}  •  Nível ${player.level}", color = Muted)
                        }
                        Text("LV. ${player.level}", color = Accent, style = MaterialTheme.typography.titleLarge)
                    }
                    Spacer(Modifier.height(18.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("EXPERIÊNCIA", color = Muted)
                        Text("${player.experience} / ${player.experienceToNextLevel} XP", color = Color.White)
                    }
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { player.experienceProgress },
                        modifier = Modifier.fillMaxWidth().height(8.dp),
                        color = Accent,
                        trackColor = Color(0xFF29394D)
                    )
                }
            }
            item {
                Text("ATRIBUTOS", color = Accent, fontWeight = FontWeight.Bold)
                Column(
                    modifier = Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    listOf(
                        "FOR" to player.stats.strength,
                        "INT" to player.stats.intelligence,
                        "DIS" to player.stats.discipline,
                        "AUT" to player.stats.selfControl,
                        "PRE" to player.stats.presence,
                        "EST" to player.stats.stability,
                        "SAB" to player.stats.wisdom
                    ).forEach { (label, value) ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(label, color = Muted)
                            Text(value.toString(), color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            item { Text("MISSÕES", color = Accent, fontWeight = FontWeight.Bold) }
            items(quests, key = { it.id }) { quest ->
                Column(
                    Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(14.dp)
                ) {
                    Text(quest.title, color = Color.White, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(4.dp))
                    Text(quest.description, color = Muted, style = MaterialTheme.typography.bodySmall)
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("+${quest.rewardXp} XP", color = Accent, modifier = Modifier.weight(1f))
                        Button(
                            enabled = !quest.completed,
                            onClick = {
                                quests = quests.map { if (it.id == quest.id) it.complete() else it }
                                player = player.addExperience(quest.rewardXp)
                            }
                        ) {
                            Text(if (quest.completed) "Concluída" else "Concluir")
                        }
                    }
                }
            }
            item {
                Text("Protótipo inicial • Progresso ainda não persistido", color = Muted, style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
