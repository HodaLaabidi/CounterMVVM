package com.example.countermvvm

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class CounterViewModel(private val repository: CounterRepository) : ViewModel() {

    private val _count = mutableStateOf(repository.getCounter().count)

    // Expose the count as an immutable state

    val count : MutableState<Int> = _count

    fun increment(){
        repository.incrementCounter()
        _count.value = repository.getCounter().count
    }

    fun decrement(){
        repository.decrementCounter()
        _count.value = repository.getCounter().count
    }

    class Factory(private val repository: CounterRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return CounterViewModel(repository) as T
        }
    }
}
