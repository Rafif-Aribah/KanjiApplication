package com.rafif.kanjiapp.ui.page

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rafif.kanjiapp.viewmodel.getExWord.ExWordState
import com.rafif.kanjiapp.viewmodel.getExWord.ExWordViewModel

@Composable
fun ExWordPage(
    modifier: Modifier,
    selectedKanji: String?,
    exWordViewModel: ExWordViewModel = viewModel()
) {
    val state by exWordViewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        exWordViewModel.getExWord(selectedKanji!!)
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when(val currentState = state) {
            is ExWordState.Loading -> {
                CircularProgressIndicator(
                    strokeWidth = 1.dp,
                    color = MaterialTheme.colorScheme.primary,
                )
            } is ExWordState.Success -> {
                LazyColumn() {
                    items(currentState.data.size) {index ->
                        val variant = currentState.data[index]
                        val written = variant.variants.firstOrNull()?.written ?: "-"
                        val pronounced = variant.variants.firstOrNull()?.pronounced ?: "-"
                        val meaning = variant.meanings.firstOrNull()?.glosses?.joinToString(", ") ?: "-"
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp)
                                .border(
                                    width = 1.dp,
                                    color = MaterialTheme.colorScheme.primary,
                                    shape = RoundedCornerShape(4.dp)
                                ),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(128.dp)
                                    .padding(8.dp)
                                    .background(
                                        color = MaterialTheme.colorScheme.secondary,
                                        shape = RoundedCornerShape(4.dp)
                                    ),
                                contentAlignment = Alignment.Center,
                            ) {
                               Text(
                                   written,
                                   color = MaterialTheme.colorScheme.background,
                                   style = TextStyle(
                                       fontWeight = FontWeight.SemiBold,
                                       fontSize = 18.sp
                                   )
                               )
                            }
                            Column(modifier = Modifier.padding(end = 8.dp)) {
                                Text(
                                    pronounced,
                                    style = TextStyle(
                                        color = MaterialTheme.colorScheme.primary,
                                        fontSize = 16.sp
                                    )
                                )
                                Text(
                                    meaning,
                                    style = TextStyle(
                                        color = MaterialTheme.colorScheme.primary,
                                        fontSize = 14.sp
                                    )
                                )
                            }
                        }
                    }
                }
            } is ExWordState.Error -> {

            } else -> {}
        }
    }
}