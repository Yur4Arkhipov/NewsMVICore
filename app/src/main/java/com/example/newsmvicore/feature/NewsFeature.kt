package com.example.newsmvicore.feature

import com.badoo.mvicore.android.AndroidMainThreadFeatureScheduler
import com.badoo.mvicore.element.Actor
import com.badoo.mvicore.element.Reducer
import com.badoo.mvicore.feature.ActorReducerFeature
import com.example.newsmvicore.data.dto.toNewsItem
import com.example.newsmvicore.data.model.NewsItem
import com.example.newsmvicore.data.network.NewsApiService
import io.reactivex.rxjava3.core.Observable

class NewsFeature : ActorReducerFeature<NewsFeature.Wish, NewsFeature.Effect, NewsFeature.State, Nothing>(
    initialState = State(),
    actor = ActorImpl(),
    reducer = ReducerImpl(),
    featureScheduler = AndroidMainThreadFeatureScheduler
) {

    data class State(
        val isLoading: Boolean = false,
        val news: List<NewsItem> = emptyList()
    )

    sealed class Wish {
        object LoadNews : Wish()
    }

    sealed class Effect {
        object StartedLoading : Effect()
        data class FinishedWithSuccess(val news: List<NewsItem>) : Effect()
        data class FinishedWithError(val throwable: Throwable) : Effect()
    }

    class ActorImpl : Actor<State, Wish, Effect> {

        private val service = NewsApiService.service

        override fun invoke(state: State, wish: Wish): Observable<Effect> =
            when (wish) {
                Wish.LoadNews -> {
                    service.getTopHeadlines()
                        .map { response ->
                            val newsItems = response.articles.map { it.toNewsItem() }
                            Effect.FinishedWithSuccess(newsItems) as Effect
                        }
                        .startWithItem(Effect.StartedLoading)
                        .onErrorReturn { Effect.FinishedWithError(it) }
                }
            }
    }

    class ReducerImpl : Reducer<State, Effect> {

        override fun invoke(state: State, effect: Effect): State =
            when (effect) {
                Effect.StartedLoading -> state.copy(
                    isLoading = true
                )

                is Effect.FinishedWithSuccess -> state.copy(
                    isLoading = false,
                    news = effect.news
                )

                is Effect.FinishedWithError -> state.copy(
                    isLoading = false
                )
            }
    }
}