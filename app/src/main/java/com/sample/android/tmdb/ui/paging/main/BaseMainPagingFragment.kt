package com.sample.android.tmdb.ui.paging.main

import com.sample.android.tmdb.domain.model.SortType
import com.sample.android.tmdb.ui.paging.BasePagingFragment
import com.sample.android.tmdb.util.Constants.EXTRA_SORT_TYPE

abstract class BaseMainPagingFragment : BasePagingFragment() {

    protected val sortType: SortType
        get() = arguments?.getParcelable(EXTRA_SORT_TYPE)!!
}