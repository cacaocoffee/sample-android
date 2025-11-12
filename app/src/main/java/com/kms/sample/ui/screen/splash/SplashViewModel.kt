package com.kms.sample.ui.screen.splash

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    // private val authRepository: AuthRepository
) : ViewModel() {
    
    suspend fun checkLogin(): Boolean {
        // 로그인 체크 로직
        return false
    }
}