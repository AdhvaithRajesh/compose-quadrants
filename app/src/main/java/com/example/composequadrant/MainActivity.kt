package com.example.composequadrant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composequadrant.ui.theme.ComposeQuadrantTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeQuadrantTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Quadrants(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Quadrants(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = modifier.fillMaxWidth()
                .weight(0.5f)
        ) {
            Card(
                modifier = modifier
                    // .padding(16.dp)
                    .weight(0.5f)
                    .fillMaxSize(),
                shape = RectangleShape
            ) {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = modifier.fillMaxSize()
                        .background(Color(0xFFEADDFF))
                        .padding(16.dp)
                ) {
                    Text(
                        text = stringResource(R.string.text_composable_title),
                        fontWeight = FontWeight.Bold,
                        modifier = modifier.padding(bottom = 16.dp),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = stringResource(R.string.text_composable_description),
                        textAlign = TextAlign.Justify
                    )
                }
            }

            Card(
                modifier = modifier
                    // .padding(16.dp)
                    .weight(0.5f)
                    .fillMaxSize(),
                shape = RectangleShape
                    // .background(color = Color(0xFFD0BCFF))
            ) {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = modifier.fillMaxSize()
                        .background(Color(0xFFD0BCFF))
                        .padding(16.dp)
                ) {
                    Text(
                        text = stringResource(R.string.image_composable_title),
                        fontWeight = FontWeight.Bold,
                        modifier = modifier.padding(bottom = 16.dp),
                        textAlign = TextAlign.Justify
                    )
                    Text(
                        text = stringResource(R.string.image_composable_description),
                        textAlign = TextAlign.Justify
                    )
                }
            }
        }

        Row(
            modifier = modifier.fillMaxWidth()
                .weight(0.5f)
        ) {
            Card(
                modifier = modifier
                    //.padding(16.dp)
                    .weight(0.5f)
                    .fillMaxSize(),
                shape = RectangleShape

            ) {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = modifier.fillMaxSize()
                        .background(color = Color(0xFFB69DF8))
                        .padding(16.dp)
                ) {
                    Text(
                        text = stringResource(R.string.row_composable_title),
                        fontWeight = FontWeight.Bold,
                        modifier = modifier.padding(bottom = 16.dp),
                        textAlign = TextAlign.Justify
                    )
                    Text(
                        text = stringResource(R.string.row_composable_description),
                        textAlign = TextAlign.Justify
                    )
                }
            }

            Card(
                modifier = modifier
                    // .padding(16.dp)
                    .weight(0.5f)
                    .fillMaxSize(),
                shape = RectangleShape
            ) {
                Column(
                    modifier.fillMaxSize().background(Color(0xFFF6EDFF)).padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(R.string.column_composable_title),
                        fontWeight = FontWeight.Bold,
                        modifier = modifier.padding(bottom = 16.dp),
                        textAlign = TextAlign.Justify
                    )
                    Text(
                        text = stringResource(R.string.column_composable_description),
                        textAlign = TextAlign.Justify
                    )
                }
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun QuadrantsPreview() {
    ComposeQuadrantTheme {
        Quadrants()
    }
}
