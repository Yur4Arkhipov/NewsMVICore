package com.example.newsmvicore.data.network

import com.example.newsmvicore.data.dto.NewsResponse
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.schedulers.Schedulers
import retrofit2.Retrofit
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {

    @GET("v2/top-headlines")
    fun getTopHeadlines(
        @Query("sources") sources: String = "techcrunch",
        @Query("apiKey") apiKey: String = Api.API_KEY
    ): Observable<NewsResponse>

    companion object {

        private val retrofit = Retrofit.Builder()
            .baseUrl(Api.BASE_URL)
            .addCallAdapterFactory(
                RxJava3CallAdapterFactory.createWithScheduler(
                    Schedulers.io()
                )
            )
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()

        val service: NewsApiService = retrofit.create(NewsApiService::class.java)
    }
}