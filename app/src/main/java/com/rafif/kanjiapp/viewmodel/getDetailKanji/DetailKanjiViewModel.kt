package com.rafif.kanjiapp.viewmodel.getDetailKanji

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rafif.kanjiapp.data.retrofit.ApiConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailKanjiViewModel: ViewModel() {
    private val _state = MutableStateFlow<DetailKanjiState>(DetailKanjiState.Idle)
    val state: StateFlow<DetailKanjiState> = _state

    fun getDetailKanji(kanji: String) {
        viewModelScope.launch {
            _state.value = DetailKanjiState.Loading
            try {
                var data = ApiConfig.apiService.getDetailKanjiByKanji(kanji)
                if (data.isSuccessful) {
                    _state.value = DetailKanjiState.Success(data.body())
                }
            }catch (e: Exception) {
                _state.value = DetailKanjiState.Error("${e.message}")
            }
        }
    }
}