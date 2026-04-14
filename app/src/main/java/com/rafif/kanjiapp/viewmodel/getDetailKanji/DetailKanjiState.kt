package com.rafif.kanjiapp.viewmodel.getDetailKanji

import com.rafif.kanjiapp.data.model.DetailKanjiResponse

sealed class DetailKanjiState {
    object Idle: DetailKanjiState()
    object Loading: DetailKanjiState()
    data class Error(var message: String): DetailKanjiState()
    data class Success(var data: DetailKanjiResponse?): DetailKanjiState()
}