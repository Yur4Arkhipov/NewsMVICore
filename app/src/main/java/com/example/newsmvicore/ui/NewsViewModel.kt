package com.example.newsmvicore.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.newsmvicore.feature.NewsFeature
import io.reactivex.rxjava3.core.Observer
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.disposables.Disposable
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class NewsViewModel : ViewModel() {

    private val feature = NewsFeature()
    private val disposables = CompositeDisposable()

    private val _state = MutableStateFlow(NewsFeature.State())
    val state: StateFlow<NewsFeature.State> = _state

    init {
        feature.subscribe(object : Observer<NewsFeature.State> {

            override fun onSubscribe(d: Disposable) {
                disposables.add(d)
            }

            override fun onNext(newState: NewsFeature.State) {
                _state.value = newState
            }


            override fun onError(e: Throwable) {
                Log.e("NewsViewModel", "Feature error", e)
            }

            override fun onComplete() {}
        })
    }

    fun loadData() {
        feature.accept(NewsFeature.Wish.LoadNews)
    }

    override fun onCleared() {
        disposables.clear()
        feature.dispose()
    }
}