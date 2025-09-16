package com.example.cs501_ia2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.cs501_ia2.ui.theme.CS501_IA2Theme
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CS501_IA2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // red box size + background + border + padding
                        Box(
                            modifier = Modifier
                                .size(120.dp)
                        ) {
                            ColorCard(color = Color(0xFFFF0000), label = "RED")
                        }

                        // green box size + border + padding
                        Box(
                            modifier = Modifier
                                .size(100.dp)
                        ) {
                            ColorCard(color = Color(0xFF00FF00), label = "GREEN")
                        }

                        // blue box padding + size + background + border
                        Box(
                            modifier = Modifier
                                .padding(10.dp)
                                .size(90.dp)
                        ) {
                            ColorCard(color = Color(0xFF0000FF), label = "BLUE")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ColorCard(
    color: Color,
    label: String
) {
    val shape = RoundedCornerShape(16.dp)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color, shape)            // background
            .border(3.dp, Color.Black, shape)    // border
            .padding(10.dp),                     // inner padding
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = Color.Black,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ThreeColorCardsPreview() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(120.dp)) {
            ColorCard(color = Color(0xFFEF476F), label = "Crimson")
        }
        Box(modifier = Modifier.size(100.dp)) {
            ColorCard(color = Color(0xFF06D6A0), label = "Mint")
        }
        Box(modifier = Modifier.padding(4.dp).size(90.dp)) {
            ColorCard(color = Color(0xFF118AB2), label = "Azure")
        }
    }
}