package com.sddnytsh.body_buildingsystem

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BottomViewModel: ViewModel() {
    var selectedTab:Int by mutableStateOf(0)
}