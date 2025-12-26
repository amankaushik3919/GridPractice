package com.example.gridpractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gridpractice.data.DataSource
import com.example.gridpractice.model.Topic
import com.example.gridpractice.ui.theme.GridPracticeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GridPracticeTheme {
                Surface(modifier = Modifier
                    .background(color = MaterialTheme.colorScheme.onPrimaryContainer)
                ) {
                    CourseTopicLayout()
                }
            }
        }
    }
}

@Composable
fun CourseTopicLayout() {
    val layOutDirection = LocalLayoutDirection.current
    Surface(modifier = Modifier.background(color = MaterialTheme.colorScheme.secondary)
        .fillMaxSize()
        .statusBarsPadding()
        .padding(
            start = WindowInsets.safeDrawing.asPaddingValues()
                .calculateStartPadding(layOutDirection),
            end = WindowInsets.safeDrawing.asPaddingValues().calculateEndPadding(layOutDirection)
        )
    ) {
        CourseTopic(topicList = DataSource.topics)
    }
}

@Composable
fun CourseCard(modifier: Modifier = Modifier, topicName: Int, image: Int, number: Int) {
    Card(modifier = modifier.padding(8.dp)) {
        Row(modifier = Modifier) {
            Image(
                painter = painterResource(image),
                contentDescription = stringResource(topicName),
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(68.dp)
            )
            Column(modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = stringResource(topicName),
                    modifier = Modifier.align(Alignment.Start),
                    style = MaterialTheme.typography.bodyMedium
                ) //.padding(start = 16.dp)
                Row(modifier=Modifier.align(Alignment.Start),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_grain),
                        contentDescription = null,
                        modifier = Modifier
                    )
                    Text(
                        text = number.toString(),
                        modifier = Modifier, //.padding(start = 8.dp, top = 8.dp)
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
        }
    }
}

@Composable
fun CourseTopic(topicList: List<Topic>) {
    LazyVerticalGrid(
        modifier= Modifier,
        columns = GridCells.Fixed(2),
        state = rememberLazyGridState()
    ) {
        items(topicList) { topics ->
            CourseCard(
                modifier = Modifier,
                topicName = topics.name,
                image = topics.image,
                number = topics.number,
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GridPracticePreview() {
    GridPracticeTheme {
        CourseTopicLayout()
    }
}