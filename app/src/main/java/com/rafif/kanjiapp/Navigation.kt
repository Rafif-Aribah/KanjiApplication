package com.rafif.kanjiapp

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.rafif.kanjiapp.ui.page.DetailPage
import com.rafif.kanjiapp.ui.page.ExWordPage
import com.rafif.kanjiapp.ui.page.HomePage
import com.rafif.kanjiapp.ui.page.KanjiPage

@Composable
fun Navigation(modifier: Modifier, selectedItem: Int, navController: NavHostController) {
    val navController = navController

    NavHost(
        navController = navController,
        startDestination = "lesson",
        modifier = modifier,
    ) {
        composable("lesson") {
            HomePage(
                modifier = Modifier,
                selectedItem = selectedItem
            )
        }
        composable("kanji") {
            KanjiPage(
                modifier = Modifier,
                onItemClick = { selectedKanji ->
                    navController.navigate("detail_kanji/$selectedKanji")
                }
            )
        }
        composable("detail_kanji/{kanji}") { backStackEntry ->
            val selectedKanji = backStackEntry.arguments?.getString("kanji")
            DetailPage(
                modifier = Modifier,
                selectedKanji = selectedKanji,
                onExWordClick = {selectedKanji ->
                    navController.navigate("example_word/${selectedKanji}")
                }
            )
        }
        composable("example_word/{kanji}") {backStackEntry ->
            val selectedKanji = backStackEntry.arguments!!.getString("kanji")
            ExWordPage(
                selectedKanji = selectedKanji,
                modifier = Modifier
            )
        }
    }
}