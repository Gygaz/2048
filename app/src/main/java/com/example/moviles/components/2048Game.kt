package com.example.moviles.components

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviles.R

val AppBackground = Color(0xFFFAF8EF)
val EmptyCell = Color(0xFFCDC1B4)
val GridBorder = Color(0xFFBBADA0)

@Composable
fun MainGameScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopBar()

        Spacer(modifier = Modifier.height(14.dp))

        ScoreSection()

        Spacer(modifier = Modifier.height(18.dp))

        GridSection()

        Spacer(modifier = Modifier.height(26.dp))

        ActionControls()
    }
}

@Composable
fun TopBar() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(R.drawable.menu),
            contentDescription = null,
            modifier = Modifier.size(30.dp)
        )

        Text(
            text = "2048",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold
        )

        Icon(
            painter = painterResource(R.drawable.refresh),
            contentDescription = null,
            modifier = Modifier.size(30.dp)
        )
    }
}

@Composable
fun ScoreSection() {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        ScoreCard("SCORE", "1692")
        ScoreCard("BEST", "7000")
    }
}

@Composable
fun ScoreCard(label: String, amount: String) {
    Column(
        modifier = Modifier
            .background(Color(0xFFEDE7DD), RoundedCornerShape(8.dp))
            .padding(horizontal = 18.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(label, fontSize = 12.sp, color = Color.Gray)
        Text(amount, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun GridSection() {
    Column(
        modifier = Modifier
            .background(GridBorder, RoundedCornerShape(10.dp))
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        repeat(4) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                repeat(4) {
                    CellTile(listOf(4, 8, 16, 32, 64, 128).random())
                }
            }
        }
    }
}

@Composable
fun CellTile(number: Int?) {
    Box(
        modifier = Modifier
            .size(72.dp)
            .background(resolveTileColor(number), RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center
    ) {
        number?.let {
            Text(
                text = it.toString(),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

fun resolveTileColor(number: Int?): Color = when (number) {
    2 -> Color(0xFFEEE4DA)
    4 -> Color(0xFFEDE0C8)
    8 -> Color(0xFFF2B179)
    16 -> Color(0xFFF59563)
    32 -> Color(0xFFF67C5F)
    64 -> Color(0xFFF65E3B)
    128 -> Color(0xFFEDCF72)
    else -> EmptyCell
}

@Composable
fun ActionControls() {
    Row(
        modifier = Modifier
            .background(Color(0xFFEDE7DD), RoundedCornerShape(18.dp))
            .padding(14.dp),
        horizontalArrangement = Arrangement.spacedBy(26.dp)
    ) {
        Icon(
            painter = painterResource(R.drawable.prev),
            contentDescription = null,
            modifier = Modifier.size(30.dp)
        )
        Icon(
            painter = painterResource(R.drawable.blocks),
            contentDescription = null,
            modifier = Modifier.size(30.dp)
        )
        Icon(
            painter = painterResource(R.drawable.shuffle),
            contentDescription = null,
            modifier = Modifier.size(30.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EndGameScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Game Over", fontSize = 30.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "7000 points scored in 476 moves.\n2 powerups used:",
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            Icon(
                painter = painterResource(R.drawable.returnicon),
                contentDescription = null,
                modifier = Modifier.size(30.dp)
            )
            Icon(
                painter = painterResource(R.drawable.swap),
                contentDescription = null,
                modifier = Modifier.size(30.dp)
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        GridSection()

        Spacer(modifier = Modifier.height(26.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            Button(onClick = {}) {
                Text("Play Again")
            }
            OutlinedButton(onClick = {}, enabled = false) {
                Text("Undo")
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text("You're out of undos!", color = Color.Gray)
    }
}
