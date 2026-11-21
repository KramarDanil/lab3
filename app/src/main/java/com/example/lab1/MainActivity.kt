package com.example.lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab1.ui.theme.Lab1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab1Theme {
                MainNavigationApp()
            }
        }
    }
}

// 5. Власні елементи навігації в AppDestinations
enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    REMEMBER_TAB("Remember", Icons.Default.Home),
    SAVEABLE_TAB("Saveable", Icons.Default.Build),
    VIEWMODEL_TAB("ViewModel", Icons.Default.Info),
}

// 8. ViewModel для збереження стану
class CounterViewModel : ViewModel() {
    var statusText by mutableStateOf("Початковий стан (ViewModel)")
        private set
    private var clickCount = 0

    fun updateText() {
        clickCount++
        statusText = "Натиснуто разів: $clickCount (Збережеться при повороті)"
    }
}

@Composable
fun MainNavigationApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.REMEMBER_TAB) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach { destination ->
                item(
                    icon = { Icon(destination.icon, contentDescription = destination.label) },
                    label = { Text(destination.label) },
                    selected = destination == currentDestination,
                    onClick = { currentDestination = destination }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                when (currentDestination) {
                    AppDestinations.REMEMBER_TAB -> RememberScreen()
                    AppDestinations.SAVEABLE_TAB -> SaveableScreen()
                    AppDestinations.VIEWMODEL_TAB -> ViewModelScreen()
                }
            }
        }
    }
}

// 6 і 7. Екран 1: Вирівнювання по центру, звичайний remember
@Composable
fun RememberScreen() {
    var labelText by remember { mutableStateOf("Текст до натискання (remember)") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = labelText,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { labelText = "Змінено! (Поверніть екран, щоб перевірити скидання)" },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Змінити текст (remember)")
        }
    }
}

// 6 & 7. Екран 2: Вирівнювання зліва зверху, rememberSaveable
@Composable
fun SaveableScreen() {
    var labelText by rememberSaveable { mutableStateOf("Початковий текст (rememberSaveable)") }
    var counter by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Екран налаштувань",
            fontSize = 28.sp,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = labelText,
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(24.dp))
        OutlinedButton(
            onClick = {
                counter++
                labelText = "Оновлено $counter раз(ів). При повороті не зникне!"
            },
            modifier = Modifier.wrapContentWidth()
        ) {
            Text("Оновити мітку")
        }
    }
}

// 6 & 8. Екран 3: Вирівнювання справа знизу, ViewModel
@Composable
fun ViewModelScreen(viewModel: CounterViewModel = viewModel()) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = viewModel.statusText,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium
        )
        Spacer(modifier = Modifier.height(20.dp))
        FilledTonalButton(
            onClick = { viewModel.updateText() },
            modifier = Modifier.height(56.dp)
        ) {
            Text("Оновити через ViewModel", fontSize = 16.sp)
        }
    }
}