package cz.utb.fai.mvvm_counter_demo

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.math.max

class MainViewModel : ViewModel() {

    val name = MutableLiveData("")

    private val _count = MutableLiveData(0)
    val count: LiveData<Int> = _count


    fun increment() {
        _count.value = (_count.value ?: 0) + 1
    }

    fun decrement() {
        _count.value = max(0, (_count.value ?: 0) - 1) // držíme minimum 0
    }

    fun reset() {
        _count.value = 0
    }
}