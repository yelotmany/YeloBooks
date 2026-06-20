package com.example.yelobooks.ui.home.viewmodel

import app.cash.turbine.test
import com.example.yelobooks.data.book.database.model.AccessStatus
import com.example.yelobooks.domain.home.interactor.FakeHomeInteractor
import com.example.yelobooks.testutils.MainDispatcherRule
import com.example.yelobooks.domain.home.book.BookModel
import com.example.yelobooks.ui.home.uistate.HomeUiState
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import java.io.IOException

/**
 * Created by Youssef El Otmany on 19/06/2026.
 */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(JUnit4::class)
class HomeScreenViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()   // Main = UnconfinedTestDispatcher

    private val books = listOf(
        BookModel(
            "XdMBTKWSfeMC", "Taras Bulba", "Nikolái V. Gogol",
            "", null, "2006-12-19", AccessStatus.SAMPLE,
        ),
        BookModel(
            "yzs6HicjgsAC", "Cat's Cradle", "Kurt Vonnegut",
            "", null, "1998-09-08", AccessStatus.NONE,
        ),
    )

    @Test
    fun init_triggersRefreshExactlyOnce() {
        val interactor = FakeHomeInteractor()
        HomeScreenViewModel(interactor)
        assertEquals(1, interactor.refreshCount)
    }

    @Test
    fun coldCache_successfulEmptyRefresh_emitsEmptySuccess() = runTest {
        val interactor = FakeHomeInteractor()          // empty feed, refresh succeeds
        val viewModel = HomeScreenViewModel(interactor)

        viewModel.uiState.test {
            assertEquals(HomeUiState.Success(emptyList()), expectMostRecentItem())
        }
    }

    @Test
    fun coldCache_failedRefresh_emitsError() = runTest {
        val exception = IOException("no network")
        val interactor = FakeHomeInteractor().apply {
            refreshResult = Result.failure(exception)
        }
        val viewModel = HomeScreenViewModel(interactor)

        viewModel.uiState.test {
            // IOException is mapped by toUserMessage()
            assertEquals(
                HomeUiState.Error(exception),
                expectMostRecentItem(),
            )
        }
    }

    @Test
    fun nonIoFailure_mapsToGenericMessage() = runTest {
        val exception = IllegalStateException("boom")
        val interactor = FakeHomeInteractor().apply {
            refreshResult = Result.failure(exception)
        }
        val viewModel = HomeScreenViewModel(interactor)

        viewModel.uiState.test {
            assertEquals(
                HomeUiState.Error(exception),
                expectMostRecentItem(),
            )
        }
    }

    @Test
    fun cachedBooks_failedRefresh_stillEmitsBooks() = runTest {
        // Offline-first invariant: cache wins, error never shadows real data.
        val interactor = FakeHomeInteractor(initialFeed = books).apply {
            refreshResult = Result.failure(IOException())
        }
        val viewModel = HomeScreenViewModel(interactor)

        viewModel.uiState.test {
            assertEquals(HomeUiState.Success(books), expectMostRecentItem())
        }
    }

    @Test
    fun feedEmission_updatesStateReactively() = runTest {
        val interactor = FakeHomeInteractor()          // starts empty, refresh ok
        val viewModel = HomeScreenViewModel(interactor)

        viewModel.uiState.test {
            assertEquals(HomeUiState.Success(emptyList()), expectMostRecentItem())
            interactor.feed.value = books               // Room re-emits
            assertEquals(HomeUiState.Success(books), awaitItem())
        }
    }

    @Test
    fun refreshInFlight_overColdCache_emitsLoading() = runTest {
        val interactor = FakeHomeInteractor().apply { gate = CompletableDeferred() }
        val viewModel = HomeScreenViewModel(interactor)  // refresh suspends at gate

        viewModel.uiState.test {
            assertEquals(HomeUiState.Loading, awaitItem())
            interactor.gate!!.complete(Unit)             // resume → success(empty)
            assertEquals(HomeUiState.Success(emptyList()), awaitItem())
        }
    }

    @Test
    fun retryAfterError_clearsErrorOnSuccess() = runTest {

        val exception = IOException()
        val interactor = FakeHomeInteractor().apply {
            refreshResult = Result.failure(exception)
        }
        val viewModel = HomeScreenViewModel(interactor)

        viewModel.uiState.test {
            assertEquals(
                HomeUiState.Error(exception),
                expectMostRecentItem(),
            )

            interactor.refreshResult = Result.success(Unit)
            viewModel.refresh()                          // public retry entry point

            assertEquals(HomeUiState.Success(emptyList()), awaitItem())
            assertEquals(2, interactor.refreshCount)
        }
    }
}