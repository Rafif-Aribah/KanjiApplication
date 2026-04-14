package com.rafif.kanjiapp.data.model

data class DetailKanjiResponse(
    val freq_mainichi_shinbun: Int,
    val grade: Int,
    val heisig_en: String,
    val jlpt: String?,
    val kanji: String,
    val kun_readings: List<String?>,
    val meanings: List<String>,
    val name_readings: List<String?>,
    val notes: List<String?>,
    val on_readings: List<String?>,
    val stroke_count: Int,
    val unicode: String
)