package com.example.justdoit.ui


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.justdoit.AddReminderCardWithPicker
import com.example.justdoit.CurrentWeekRow
import com.example.justdoit.CurrentWeekSection
import com.example.justdoit.MonthStreakView
import com.example.justdoit.RealMonthCalendar
import com.example.justdoit.ui.theme.DeepElectricBlue


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreakTopBar(
    navController: NavController,
    streakDays: Int
) {
    Surface(
        color = Color(0xFF0D47A1),
        shadowElevation = 6.dp
    ) {
        TopAppBar(
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            },
            title = {
                Column {
                    Text("Keep Going 🔥", style = MaterialTheme.typography.titleLarge)
                    Text("$streakDays days streak", style = MaterialTheme.typography.bodySmall)
                }
            },
            actions = {
                Surface(
                    shape = CircleShape,
                    color = Color(0xFFFF9800)
                ) {
                    Text(
                        text = "🔥",
                        modifier = Modifier.padding(10.dp),
                        color = Color.White
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent
            )
        )
    }
}


@Composable
fun StreakScreen(navController: NavController) {

    val streakDays = 10
    var reminderDates by remember { mutableStateOf(setOf<java.time.LocalDate>()) }

    Column(modifier = Modifier.fillMaxSize()) {

        StreakTopBar(navController, streakDays)

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            CurrentWeekSection(streakDays)

            RealMonthCalendar(
                streakDays = streakDays,
                reminderDates = reminderDates
            )

            AddReminderCardWithPicker { date ->
                reminderDates = reminderDates + date
            }
        }
    }
}




@Composable
fun StreakContent(modifier: Modifier = Modifier) {

    val streakDays = 7

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        Text(
            text = "🔥 Keep Going",
            style = MaterialTheme.typography.headlineSmall
        )

        CurrentWeekRow(streakDays)

        MonthStreakView(streakDays)

        AddReminderCardWithPicker { date ->

        }
    }
}
