package com.rafif.kanjiapp.viewmodel.getAllJoyo

sealed class JoyoState {
    object Idle : JoyoState()
    object Loading : JoyoState()
    data class Error(val message: String): JoyoState()
    data class Success(val data: List<String>): JoyoState()
}