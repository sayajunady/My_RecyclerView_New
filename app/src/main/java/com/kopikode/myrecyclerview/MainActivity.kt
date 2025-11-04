package com.kopikode.myrecyclerview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    // Ganti dengan data model yang sesuai, misalnya Data Item
    private lateinit var dataList: ArrayList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.my_recycler_view)

        // 1. Persiapkan data
        dataList = arrayListOf(
            "Item Daftar Pertama",
            "Item Daftar Kedua",
            "Item Daftar Ketiga",
            "Item Daftar Keempat",
            "Item Daftar Kelima",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat",
            "Item Daftar Keempat"
            // Tambahkan data lainnya
        )

        // 2. Atur LayoutManager sebagai LinearLayoutManager (Daftar Vertikal)
        // Untuk daftar horizontal, ganti LinearLayoutManager.VERTICAL menjadi LinearLayoutManager.HORIZONTAL
        val linearLayoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        recyclerView.layoutManager = linearLayoutManager

        // 3. Atur Adapter
        val adapter = MyListAdapter(dataList) // Gunakan Adapter di bawah
        recyclerView.adapter = adapter
    }
}