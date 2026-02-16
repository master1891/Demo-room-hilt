package com.nels.master.nav3example.ui.home

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nels.master.nav3example.data.local.database.User
import com.nels.master.nav3example.data.local.database.UserDao
import com.nels.master.nav3example.data.network.MoviesRepository
import com.nels.master.nav3example.domain.Movie
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val userDao: UserDao,
    private val repository: MoviesRepository
)  : ViewModel(){

    var uiState: HomeUiState by mutableStateOf(HomeUiState())
        private set

    init {
        getMovies()
    }




    fun insertUser(user: User){
        viewModelScope.launch {
            userDao.insertUser(user)
        }
    }


    fun getMovies(){
        viewModelScope.launch {
            uiState = HomeUiState(isLoading = true)

            val movies = repository.fetchMovies()
            uiState = HomeUiState(
                isLoading = false,
                users = movies
            )

        }
    }

}
data class HomeUiState(
    val users: List<Movie> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)

