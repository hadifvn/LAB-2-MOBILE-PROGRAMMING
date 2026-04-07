package com.example.a211590_hadif_drnazatul_lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            GrammarlyStyleApp()
        }
    }
}

@Composable
fun GrammarlyStyleApp() {
    var currentScreen by remember { mutableStateOf("home") }

    MaterialTheme {
        if (currentScreen == "home") {
            Scaffold(
                containerColor = Color(0xFF0D1B2A),
                bottomBar = { BottomNavBar() }
            ) { padding ->
                MainContent(
                    modifier = Modifier.padding(padding),
                    onWriteClick = { currentScreen = "write" }
                )
            }
        }
    }
}

@Composable
fun MainContent(modifier: Modifier = Modifier, onWriteClick: () -> Unit) {

    // ✅ STATE (IMPORTANT FOR LAB 2)
    var titleInput by remember { mutableStateOf("") }
    var generatedText by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("ThesiSmart", color = Color.White, style = MaterialTheme.typography.titleLarge)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Documents",
            color = Color.White,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ✅ TEXTFIELD (USER INPUT)
        OutlinedTextField(
            value = titleInput,
            onValueChange = { titleInput = it },
            label = { Text("Enter Thesis Title") },
            placeholder = { Text("e.g. AI in Education") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color(0xFF00E676),
                unfocusedBorderColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        // ✅ BUTTON (TRIGGER ACTION)
        Button(
            onClick = {
                generatedText = generateThesis(titleInput)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Generate Thesis")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ✅ DYNAMIC UI OUTPUT
        if (generatedText.isNotEmpty()) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1B3B5F)),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = generatedText,
                    color = Color.White,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Bottom Action Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1B3B5F), RoundedCornerShape(30.dp))
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.Edit, contentDescription = null, tint = Color(0xFF00E676))
                Text("Write", color = Color(0xFF00E676))
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.Add, contentDescription = null, tint = Color(0xFF00E676))
                Text("Import", color = Color(0xFF00E676))
            }
        }
    }
}

// ✅ FUNCTION TO GENERATE CONTENT
fun generateThesis(title: String): String {
    if (title.isBlank()) return "Please enter a title."

    return """
CHAPTER 1: INTRODUCTION

1.1 Background of Study
This study focuses on "$title". The purpose of this research is to explore and analyze the topic.

1.2 Problem Statement
Students often face difficulties understanding "$title", which affects their academic performance.

1.3 Objectives
- To study "$title"
- To identify challenges
- To propose solutions
    """.trimIndent()
}

@Composable
fun BottomNavBar() {
    NavigationBar(containerColor = Color(0xFF1B3B5F)) {

        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text("Home") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Edit, contentDescription = null) },
            label = { Text("Keyboard") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Search, contentDescription = null) },
            label = { Text("Insights") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Person, contentDescription = null) },
            label = { Text("Account") }
        )
    }
}
