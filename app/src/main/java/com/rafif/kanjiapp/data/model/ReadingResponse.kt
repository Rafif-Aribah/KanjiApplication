package com.rafif.kanjiapp.data.model

data class ReadingResponse(
    val main_kanji: List<String>,
    val name_kanji: List<String?>,
    val reading: String
)