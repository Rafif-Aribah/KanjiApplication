package com.rafif.kanjiapp.ui.page

import android.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomePage(modifier: Modifier, selectedItem: Int) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement =  Arrangement.SpaceEvenly
        ) {
            Button(onClick = {}, modifier = Modifier.padding(top =16.dp)
            ) {
                Text("Lesson 1")
            }
            Button(onClick = {}, modifier = Modifier.padding(top = 32.dp)) {
                Text("Lesson 2")
            }
            Button(onClick = {}, modifier = Modifier.padding(top = 48.dp)) {
                Text("Lesson 3")
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement =  Arrangement.SpaceEvenly
        ) {
            Button(onClick = {}, modifier = Modifier.padding(top = 48.dp)
            ) {
                Text("Lesson 4")
            }
            Button(onClick = {}, modifier = Modifier.padding(top = 32.dp)) {
                Text("Lesson 5")
            }
            Button(onClick = {}, modifier = Modifier.padding(top = 16.dp)) {
                Text("Lesson 6")
            }
        }

    }
}