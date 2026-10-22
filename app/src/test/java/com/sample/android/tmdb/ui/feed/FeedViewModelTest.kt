package com.sample.android.tmdb.ui.feed

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.sample.android.tmdb.R
import com.sample.android.tmdb.TestCoroutineRule
import com.sample.android.tmdb.domain.model.FeedWrapper
import com.sample.android.tmdb.domain.model.Movie
import com.sample.android.tmdb.domain.model.SortType
import com.sample.android.tmdb.domain.repository.BaseFeedRepository
import com.sample.android.tmdb.util.Resource
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestRule
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.junit.MockitoJUnitRunner

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(MockitoJUnitRunner::class)
class FeedViewModelTest {

    @get:Rule
    val rule: TestRule = InstantTaskExecutorRule()

    @get:Rule
    val testCoroutineRule = TestCoroutineRule()

    @Mock
    private lateinit var repository: BaseFeedRepository<Movie>

    @Test
    fun testStateFlowEmitsSuccessWhenRepositorySucceeds() = runTest {
        val movie = Movie(1, "Overview", "2023-01-01", null, null, "Test Movie", 8.0)
        val feedWrappers = listOf(
            FeedWrapper(listOf(movie), R.string.text_trending, SortType.TRENDING)
        )
        `when`(repository.result).thenReturn(flowOf(Resource.Success(feedWrappers)))

        val viewModel = FeedViewModel(repository)

        assertThat(viewModel.stateFlow.value, `is`(Resource.Success(feedWrappers)))
    }

    @Test
    fun testStateFlowEmitsErrorWhenRepositoryFails() = runTest {
        val errorMessage = "An error occurred"
        `when`(repository.result).thenReturn(flowOf(Resource.Error(errorMessage)))

        val viewModel = FeedViewModel(repository)

        assertThat(viewModel.stateFlow.value, `is`(Resource.Error(errorMessage)))
    }

    @Test
    fun testRefreshUpdatesStateFlow() = runTest {
        val flow = MutableStateFlow<Resource<List<FeedWrapper>>>(Resource.Loading)
        `when`(repository.result).thenReturn(flow)

        val viewModel = FeedViewModel(repository)
        assertThat(viewModel.stateFlow.value, `is`(Resource.Loading))

        val movie = Movie(1, "Overview", "2023-01-01", null, null, "Test Movie", 8.0)
        val feedWrappers = listOf(
            FeedWrapper(listOf(movie), R.string.text_trending, SortType.TRENDING)
        )
        flow.value = Resource.Success(feedWrappers)

        assertThat(viewModel.stateFlow.value, `is`(Resource.Success(feedWrappers)))
    }

    @Test
    fun testExplicitRefresh() = runTest {
        val flow = MutableStateFlow<Resource<List<FeedWrapper>>>(Resource.Error("Initial Error"))
        `when`(repository.result).thenReturn(flow)

        val viewModel = FeedViewModel(repository)
        assertThat(viewModel.stateFlow.value, `is`(Resource.Error("Initial Error")))

        val movie = Movie(1, "Overview", "2023-01-01", null, null, "Test Movie", 8.0)
        val feedWrappers = listOf(
            FeedWrapper(listOf(movie), R.string.text_trending, SortType.TRENDING)
        )
        flow.value = Resource.Success(feedWrappers)
        viewModel.refresh()

        assertThat(viewModel.stateFlow.value, `is`(Resource.Success(feedWrappers)))
    }
}
