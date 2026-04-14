package com.rafif.kanjiapp.ui.page

import android.provider.CalendarContract
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rafif.kanjiapp.viewmodel.getAllJoyo.JoyoState
import com.rafif.kanjiapp.viewmodel.getAllJoyo.JoyoViewModel

@Composable
fun KanjiPage(
    modifier: Modifier,
    joyoViewModel: JoyoViewModel = viewModel(),
    onItemClick: (String) -> Unit
) {
    val itemPerPage = 20

    var search by remember {mutableStateOf("")}
    var jlptExpanded by remember {mutableStateOf(false)}
    var displayedCount by remember { mutableStateOf(itemPerPage) }
    val state by joyoViewModel.state.collectAsState()


    LaunchedEffect(Unit) {
        joyoViewModel.getAllJoyo()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextField(
            value = search,
            onValueChange = {search = it},
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Search
            ),
            keyboardActions = KeyboardActions(
                onSearch = {joyoViewModel.getBySearch(search)}
            ),
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = MaterialTheme.colorScheme.background) },
            placeholder = { Text("Search Kanji", color = MaterialTheme.colorScheme.background) },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.secondary,
                focusedTextColor = MaterialTheme.colorScheme.secondary,
                unfocusedContainerColor = MaterialTheme.colorScheme.secondary,
                cursorColor = MaterialTheme.colorScheme.background,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            textStyle = TextStyle(
                color = MaterialTheme.colorScheme.background,
                fontSize = 18.sp
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
        )
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            var selectedTest by remember { mutableStateOf("JLPT") }
            Box{
                TextButton(
                    {jlptExpanded = !jlptExpanded},
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.textButtonColors(
                        containerColor = if (selectedTest != "JLPT") MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.background,
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
                ) {
                    Text(selectedTest, color = if (selectedTest != "JLPT") MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.secondary)
                }
                DropdownMenu(
                    expanded = jlptExpanded,
                    onDismissRequest = {jlptExpanded = false
                        selectedTest = "JLPT"
                        joyoViewModel.getAllJoyo()
                    }
                ) {
                    DropdownMenuItem(
                        text = {Text("JLPT N5")},
                        onClick = { jlptExpanded = false
                            joyoViewModel.getKanjiJlpt5()
                            selectedTest = "JLPT N5"
                        },
                    )
                    DropdownMenuItem(
                        text = {Text("JLPT N4")},
                        onClick = {jlptExpanded = false
                            joyoViewModel.getKanjiJlpt4()
                            selectedTest = "JLPT N4"
                        }
                    )
                    DropdownMenuItem(
                        text = {Text("JLPT N3")},
                        onClick = {jlptExpanded = false
                            joyoViewModel.getKanjiJlpt3()
                            selectedTest = "JLPT N3"
                        }
                    )
                    DropdownMenuItem(
                        text = {Text("JLPT N2")},
                        onClick = {jlptExpanded = false
                            joyoViewModel.getKanjiJlpt2()
                            selectedTest = "JLPT N2"
                        }
                    )
                    DropdownMenuItem(
                        text = {Text("JLPT N1")},
                        onClick = {
                            jlptExpanded = false
                            joyoViewModel.getKanjiJlpt1()
                            selectedTest = "JLPT N1"
                        }
                    )
                }
            }
        }

        when(val currentState = state) {
            is JoyoState.Loading -> {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary, strokeWidth = 1.dp)
            }
            is JoyoState.Success -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    contentPadding = PaddingValues(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(currentState.data.take(displayedCount)) { kanji ->
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.height(90.dp)
                                .border(
                                    width = 1.dp,
                                    color = MaterialTheme.colorScheme.primary,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .clickable{
                                    onItemClick(kanji)
                                }
                            ) {
                            Text(
                                text = kanji,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }

                    if (displayedCount < currentState.data.size) {
                        item(span = { GridItemSpan(maxLineSpan)}) {
                            TextButton(
                                onClick = {displayedCount += itemPerPage},
                                modifier = modifier.fillMaxWidth()
                            ) {
                                Text("Load More", color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
            is JoyoState.Error -> {
                Text("${currentState.message}")
            }
            else -> {}
        }
    }
}