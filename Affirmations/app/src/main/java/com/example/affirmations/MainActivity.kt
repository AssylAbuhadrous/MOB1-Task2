package com.example.affirmations

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.affirmations.ui.theme.AffirmationsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AffirmationsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AffirmationsApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

data class Affirmation(val text: String, val imageRes: Int)

val affirmations = listOf(
    Affirmation("All skills are learnable.", R.drawable.image1),
    Affirmation("Keep learning, keep enjoying, keep dreaming.", R.drawable.image2),
    Affirmation("Be proud of how far you have come.", R.drawable.image3),
    Affirmation("If it doesn't open, it's not your door.", R.drawable.image4),
    Affirmation("Don't worry about what you can't control, just chill.", R.drawable.image5),
    Affirmation("Trust that good things are coming.", R.drawable.image6),
    Affirmation("Dreams can come true.", R.drawable.image7),
    Affirmation("Grateful for everything. الحمد لله دائماً وأبداً", R.drawable.image8)
)

@Composable
fun AffirmationsApp(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(affirmations) { affirmation ->
            AffirmationCard(affirmation)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun AffirmationCard(affirmation: Affirmation) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column {
            Image(
                painter = painterResource(id = affirmation.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(194.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = affirmation.text,
                modifier = Modifier.padding(16.dp),
                fontFamily = FontFamily.Serif,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AffirmationsPreview() {
    AffirmationsTheme {
        AffirmationsApp()
    }
}