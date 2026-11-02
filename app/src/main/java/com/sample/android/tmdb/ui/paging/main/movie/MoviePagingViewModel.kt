package com.sample.android.tmdb.ui.paging.main.movie

import android.app.Application
import android.content.Context
import com.sample.android.tmdb.data.network.MovieService
import com.sample.android.tmdb.data.paging.movie.MoviePageKeyRepository
import com.sample.android.tmdb.domain.model.SortType
import com.sample.android.tmdb.domain.paging.BasePageKeyRepository
import com.sample.android.tmdb.ui.paging.main.BaseMainPagingViewModel
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext

@HiltViewModel(assistedFactory = MoviePagingViewModel.Factory::class)
class MoviePagingViewModel @AssistedInject constructor(
    api: MovieService,
    @ApplicationContext context: Context,
    @Assisted sortType: SortType
) : BaseMainPagingViewModel(app = context.applicationContext as Application) {

        override val mainRepoResult: BasePageKeyRepository = MoviePageKeyRepository(
            api = api,
            sortType = sortType,
            retryExecutor = networkIO,
            context = context.applicationContext
        )

    @AssistedFactory
    interface Factory {
        fun create(sortType: SortType): MoviePagingViewModel
    }
}