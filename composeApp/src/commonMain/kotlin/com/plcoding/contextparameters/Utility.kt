package com.plcoding.contextparameters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MyState(
    val counter: Int = 0
)

class MyViewModel: ViewModel() {

    private val _state = MutableStateFlow(MyState())
    val state = _state
        .onStart {

        }
        .stateInWhileSubscribed(MyState())

    init {
        viewModelScope.launch {
            val myList = listOf(1, 2, 3)
            val squared = myList.mapAsync { it * it }
        }
    }
}

context(viewModel: ViewModel)
fun <T> Flow<T>.stateInWhileSubscribed(initialValue: T): StateFlow<T> {
    return this.stateIn(
        viewModel.viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        initialValue
    )
}