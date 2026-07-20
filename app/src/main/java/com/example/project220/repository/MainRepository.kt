package com.example.project220.repository

import com.example.project220.domain.FilmItemModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class MainRepository {
    private val firebaseDatabase = FirebaseDatabase.getInstance()

    fun loadUpcoming(): Flow<List<FilmItemModel>> = callbackFlow{

        val ref = firebaseDatabase.getReference("Upcoming")
        val listener = object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val listData = mutableListOf<FilmItemModel>()
                for (childSnapshot in snapshot.children){
                    val item = childSnapshot.getValue(FilmItemModel::class.java)
                    item?.let { listData.add(it) }
                }
                trySend(listData)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        ref.addValueEventListener(listener)
        awaitClose {
            ref.removeEventListener(listener)
        }
    }

    fun loadItems(): Flow<List<FilmItemModel>> = callbackFlow{

        val ref = firebaseDatabase.getReference("Item")
        val listener = object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val listData = mutableListOf<FilmItemModel>()
                for (childSnapshot in snapshot.children){
                    val item = childSnapshot.getValue(FilmItemModel::class.java)
                    item?.let { listData.add(it) }
                }
                trySend(listData)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        ref.addValueEventListener(listener)
        awaitClose {
            ref.removeEventListener(listener)
        }
    }
}