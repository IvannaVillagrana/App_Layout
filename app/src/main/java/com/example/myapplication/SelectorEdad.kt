package com.example.myapplication

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AgeSelector(currentAge: Int, onAgeChange: (Int) -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp)
    ) {
        Text(
            text = "Your Age",
            color = Color(0xFF757575),
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(15.dp))

        Box(
            modifier = Modifier.fillMaxWidth().height(140.dp),
            contentAlignment = Alignment.Center
        ) {
            val listState = rememberLazyListState()

            LazyRow(
                state = listState,
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,

                horizontalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(horizontal = 150.dp)
            ) {
                items((1..100).toList()) { age ->
                    val isSelected = age == currentAge

                    Box(
                        modifier = Modifier
                            .width(110.dp)
                            .clickable { onAgeChange(age) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = age.toString(),
                            fontSize = if (isSelected) 85.sp else 38.sp,
                            fontWeight = if (isSelected) FontWeight.Black else FontWeight.Bold,
                            color = if (isSelected) Color(0xFF212121) else Color(0xFFE0E0E0),
                            textAlign = TextAlign.Center,
                            softWrap = false
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.width(220.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "▶",
                    fontSize = 30.sp,
                    color = Color(0xFF4FC3F7)
                )
                Text(
                    text = "◀",
                    fontSize = 30.sp,
                    color = Color(0xFF4FC3F7)
                )
            }
        }
    }
}