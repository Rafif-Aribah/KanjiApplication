package com.rafif.kanjiapp.viewmodel.getExWord

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rafif.kanjiapp.data.retrofit.ApiConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ExWordViewModel: ViewModel() {
    private val _state = MutableStateFlow<ExWordState>(ExWordState.Idle);
    val state: StateFlow<ExWordState> = _state

    fun getExWord(kanji: String) {
        viewModelScope.launch {
            _state.value = ExWordState.Loading
            try {
                 var data = ApiConfig.apiService.getExWordsByKanji(kanji)
                if (data.isSuccessful) {
                    var result = data.body()
                    _state.value = ExWordState.Success(result!!)
                } else {
                    _state.value = ExWordState.Error("Cant found Example Word")
                }
            } catch (e: Exception) {
                _state.value = ExWordState.Error("${e.message}")
            }
        }
    }
}