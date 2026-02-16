package com.nels.master.nav3example.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nels.master.nav3example.data.local.database.User
import com.nels.master.nav3example.data.local.database.UserDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val userDao: UserDao
)  : ViewModel(){


    fun insertUser(user: User){
        viewModelScope.launch {
            userDao.insertUser(user)
        }
    }


}