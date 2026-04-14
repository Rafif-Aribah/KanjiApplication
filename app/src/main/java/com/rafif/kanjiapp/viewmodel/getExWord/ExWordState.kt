package com.rafif.kanjiapp.viewmodel.getExWord

import com.rafif.kanjiapp.data.model.ExWordModel

sealed class ExWordState {
    object Idle : ExWordState()
    object Loading: ExWordState()
    data class Error(val message: String): ExWordState()
    data class Success(val data: List<ExWordModel>) : ExWordState()
}