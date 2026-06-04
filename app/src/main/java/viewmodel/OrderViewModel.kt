package com.example.shoelutionist

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.ListenerRegistration

class OrderViewModel : ViewModel() {

    val orders    = MutableLiveData<List<Order>>(emptyList())
    val isLoading = MutableLiveData<Boolean>(false)
    val errorMsg  = MutableLiveData<String>("")

    private var listenerReg: ListenerRegistration? = null

    init {
        listenOrders()
    }

    private fun listenOrders() {
        listenerReg = OrderRepository.listenOrders { list ->
            orders.postValue(list)
        }
    }

    fun loadOrders() {
        // Tidak perlu manual, listenOrders() di init sudah realtime
    }

    fun addOrder(order: Order) {
        isLoading.value = true
        OrderRepository.addOrder(
            order     = order,
            onSuccess = {
                isLoading.postValue(false)
            },
            onError   = { msg ->
                isLoading.postValue(false)
                errorMsg.postValue(msg)
            }
        )
    }

    override fun onCleared() {
        super.onCleared()
        listenerReg?.remove()
    }
}