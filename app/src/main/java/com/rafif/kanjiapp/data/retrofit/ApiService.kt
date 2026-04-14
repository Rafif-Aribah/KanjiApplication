package com.rafif.kanjiapp.data.retrofit

import com.rafif.kanjiapp.data.model.DetailKanjiResponse
import com.rafif.kanjiapp.data.model.ExWordModel
import com.rafif.kanjiapp.data.model.ReadingResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @GET("kanji/joyo")
    suspend fun getAllKaniJoyo(): List<String>

    @GET("kanji/jlpt-5")
    suspend fun getKanjiJlpt5(): List<String>
    @GET("kanji/jlpt-4")
    suspend fun getKanjiJlpt4(): List<String>
    @GET("kanji/jlpt-3")
    suspend fun getKanjiJlpt3(): List<String>
    @GET("kanji/jlpt-2")
    suspend fun getKanjiJlpt2(): List<String>
    @GET("kanji/jlpt-1")
    suspend fun getKanjiJlpt1(): List<String>

    @GET("reading/{reading}")
    suspend fun getKanjiByReading(@Path("reading") reading: String): Response<ReadingResponse>
    @GET("kanji/{kanji}")
    suspend fun getDetailKanjiByKanji(@Path("kanji") kanji: String): Response<DetailKanjiResponse>
    @GET("words/{kanji}")
    suspend fun getExWordsByKanji(@Path("kanji") kanji: String): Response<List<ExWordModel>>
}
