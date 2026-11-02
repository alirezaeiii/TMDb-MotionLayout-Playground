package com.sample.android.tmdb.ui.paging.main.tvshow

import android.app.Application
import android.content.Context
import com.sample.android.tmdb.data.network.TVShowService
import com.sample.android.tmdb.data.paging.tvshow.TVShowsPageKeyRepository
import com.sample.android.tmdb.domain.model.SortType
import com.sample.android.tmdb.domain.paging.BasePageKeyRepository
import com.sample.android.tmdb.ui.paging.main.BaseMainPagingViewModel
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext

@HiltViewModel(assistedFactory = TVShowPagingViewModel.Factory::class)
class TVShowPagingViewModel @AssistedInject constructor(
    api: TVShowService,
    @ApplicationContext context: Context,
    @Assisted sortType: SortType
) : BaseMainPagingViewModel(app = context.applicationContext as Application) {

    override val mainRepoResult: BasePageKeyRepository = TVShowsPageKeyRepository(
        api = api,
        sortType = sortType,
        retryExecutor = networkIO,
        context = context.applicationContext
    )

    @AssistedFactory
    interface Factory {
        fun create(sortType: SortType): TVShowPagingViewModel
    }
}