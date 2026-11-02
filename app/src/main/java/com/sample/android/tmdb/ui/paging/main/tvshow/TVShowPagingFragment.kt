package com.sample.android.tmdb.ui.paging.main.tvshow

import android.os.Bundle
import androidx.fragment.app.viewModels
import com.sample.android.tmdb.domain.model.SortType
import com.sample.android.tmdb.ui.paging.main.BaseMainPagingFragment
import com.sample.android.tmdb.util.Constants.EXTRA_SORT_TYPE
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.lifecycle.withCreationCallback

@AndroidEntryPoint
class TVShowPagingFragment : BaseMainPagingFragment() {

    override val viewModel: TVShowPagingViewModel by viewModels(
        extrasProducer = {
            defaultViewModelCreationExtras.withCreationCallback<TVShowPagingViewModel.Factory> { factory ->
                factory.create(sortType)
            }
        })

    companion object {
        fun newInstance(sortType: SortType): TVShowPagingFragment {
            return TVShowPagingFragment().apply {
                arguments = Bundle().apply {
                    putParcelable(EXTRA_SORT_TYPE, sortType)
                }
            }
        }
    }
}