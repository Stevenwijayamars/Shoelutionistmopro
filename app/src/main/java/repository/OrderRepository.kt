package com.example.shoelutionist

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration

object OrderRepository {

    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("orders")

    fun addOrder(
        order: Order,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val data = hashMapOf(
            "id"       to order.id,
            "shoeName" to order.shoeName,
            "service"  to order.service,
            "status"   to order.status,
            "price"    to order.price,
            "date"     to order.date,
            "notes"    to order.notes
        )
        collection.document(order.id)
            .set(data)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError(it.message ?: "Gagal menyimpan") }
    }

    fun listenOrders(onChange: (List<Order>) -> Unit): ListenerRegistration {
        return collection
            .addSnapshotListener { snapshot, error ->
                if (error != null) return@addSnapshotListener
                if (snapshot != null) {
                    val list = snapshot.documents.mapNotNull { doc ->
                        Order(
                            id       = doc.getString("id") ?: "",
                            shoeName = doc.getString("shoeName") ?: "",
                            service  = doc.getString("service") ?: "",
                            status   = doc.getString("status") ?: "",
                            price    = (doc.getLong("price") ?: 0L).toInt(),
                            date     = doc.getString("date") ?: "",
                            notes    = doc.getString("notes") ?: ""
                        )
                    }
                    onChange(list)
                }
            }
    }
}