package com.example.courseslist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.courseslist.ui.theme.CoursesListTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoursesListTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CoursesApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

data class Course(
    val name: String,
    val lessons: Int,
    val icon: ImageVector,
    val imageRes: Int
)

val courses = listOf(
    Course("Photography", 12, Icons.Filled.Star, R.drawable.image1),
    Course("Video Editing", 20, Icons.Filled.Star, R.drawable.image2),
    Course("Graphic Design", 15, Icons.Filled.Star, R.drawable.image3),
    Course("Languages", 30, Icons.Filled.Star, R.drawable.image4),
    Course("Programming", 25, Icons.Filled.Star, R.drawable.image5),
    Course("Drawing", 10, Icons.Filled.Star, R.drawable.image6),
    Course("Music", 18, Icons.Filled.Star, R.drawable.image7),
    Course("Cooking", 14, Icons.Filled.Star, R.drawable.image8),
    Course("Writing", 16, Icons.Filled.Star, R.drawable.image9),
    Course("Marketing", 22, Icons.Filled.Star, R.drawable.image10),
    Course("Photoshop", 28, Icons.Filled.Star, R.drawable.image11),
    Course("Animation", 19, Icons.Filled.Star, R.drawable.image12),
    Course("Finance", 35, Icons.Filled.Star, R.drawable.image13),
    Course("Business", 24, Icons.Filled.Star, R.drawable.image14)
)

@Composable
fun CoursesApp(modifier: Modifier = Modifier) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(courses) { course ->
            CourseCard(course)
        }
    }
}

@Composable
fun CourseCard(course: Course) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column {
            Image(
                painter = painterResource(id = course.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = course.name,
                    fontFamily = FontFamily.Serif,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 6.dp)
                ) {
                    Icon(
                        imageVector = course.icon,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "  ${course.lessons} lessons",
                        fontFamily = FontFamily.Serif,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CoursesPreview() {
    CoursesListTheme {
        CoursesApp()
    }
}
