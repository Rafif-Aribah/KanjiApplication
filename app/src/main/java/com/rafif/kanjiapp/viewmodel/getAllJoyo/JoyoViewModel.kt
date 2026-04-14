package com.rafif.kanjiapp.viewmodel.getAllJoyo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rafif.kanjiapp.data.retrofit.ApiConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class JoyoViewModel: ViewModel() {
    private val _state = MutableStateFlow<JoyoState>(JoyoState.Idle);
    val state: StateFlow<JoyoState> = _state

    fun getAllJoyo() {
        viewModelScope.launch {
            _state.value = JoyoState.Loading
            try {
                val data = ApiConfig.apiService.getAllKaniJoyo()

                if (data.isEmpty()) {
                    _state.value = JoyoState.Error("Data tidak ada")
                } else {
                    _state.value = JoyoState.Success(data)
                }

            } catch (e: Exception) {
                _state.value = JoyoState.Error("${e.message}")
            }
        }
    }

    fun getKanjiJlpt5() {
        viewModelScope.launch {
            _state.value = JoyoState.Loading
            try {
                var result = ApiConfig.apiService.getKanjiJlpt5()
                _state.value = JoyoState.Success(result);
            } catch (e: Exception) {
                _state.value = JoyoState.Error("${e.message}")
            }
        }
    }
    fun getKanjiJlpt4() {
        viewModelScope.launch {
            _state.value = JoyoState.Loading
            try {
                var result = ApiConfig.apiService.getKanjiJlpt4()
                _state.value = JoyoState.Success(result);

            } catch (e: Exception) {
                _state.value = JoyoState.Error("${e.message}")
            }
        }
    }
    fun getKanjiJlpt3() {
        viewModelScope.launch {
            _state.value = JoyoState.Loading
            try {
                var result = ApiConfig.apiService.getKanjiJlpt3()
                _state.value = JoyoState.Success(result);
            } catch (e: Exception) {
                _state.value = JoyoState.Error("${e.message}")
            }
        }
    }
    fun getKanjiJlpt2() {
        viewModelScope.launch {
            _state.value = JoyoState.Loading
            try {
                var result = ApiConfig.apiService.getKanjiJlpt2()
                _state.value = JoyoState.Success(result);
            } catch (e: Exception) {
                _state.value = JoyoState.Error("${e.message}")
            }
        }
    }
    fun getKanjiJlpt1() {
        viewModelScope.launch {
            _state.value = JoyoState.Loading
            try {
                var result = ApiConfig.apiService.getKanjiJlpt1()
                _state.value = JoyoState.Success(result);
            } catch (e: Exception) {
                _state.value = JoyoState.Error("${e.message}")
            }
        }
    }


    fun getBySearch(search: String) {
        viewModelScope.launch {
            _state.value = JoyoState.Loading
            try {
                var result = ApiConfig.apiService.getKanjiByReading(reading = search);
                if (result.isSuccessful) {
                    _state.value = JoyoState.Success(result.body()!!.main_kanji)
                } else {
                    _state.value = JoyoState.Error("Kanji not found, Please use Hiragana to search")
                }
            } catch (e: Exception) {
                _state.value = JoyoState.Error(e.message.toString())
            }
        }
    }
}