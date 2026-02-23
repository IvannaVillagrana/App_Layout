package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen() {
    var selectedGender by remember { mutableStateOf("Boy") }
    var selectedAge by remember { mutableIntStateOf(5) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Create Profile", fontWeight = FontWeight.ExtraBold) },
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = Color(0xFF4FC3F7))
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                GenderButton(
                    label = "Boy",
                    color = Color(0xFF8BC34A),
                    isSelected = selectedGender == "Boy",
                    modifier = Modifier.weight(1f),
                    onSelect = { selectedGender = "Boy" }
                )
                GenderButton(
                    label = "Girl",
                    color = Color(0xFFF48FB1),
                    isSelected = selectedGender == "Girl",
                    modifier = Modifier.weight(1f),
                    onSelect = { selectedGender = "Girl" }
                )
            }


            Box(
                modifier = Modifier
                    .weight(1.2f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.lion),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(0.9f)
                )
            }

             AgeSelector(currentAge = selectedAge, onAgeChange = { selectedAge = it })

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth().height(60.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4FC3F7))
            ) {
                Text("Save", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}