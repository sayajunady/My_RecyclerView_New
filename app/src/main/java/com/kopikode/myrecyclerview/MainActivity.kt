package com.kopikode.myrecyclerview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rvVertical: RecyclerView
    private lateinit var rvHorizontal: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvVertical = findViewById(R.id.rv_vertical)
        rvHorizontal = findViewById(R.id.rv_horizontal)

        // 1. Persiapan Data
        val horizontalData = arrayListOf("Aksi", "Komedi", "Drama", "Horor", "Fiksi", "Dokumenter", "Thriller")
        val verticalData = arrayListOf("Film 1", "Film 2", "Film 3", "Film 4", "Film 5")

        // --- KONFIGURASI DAFTAR VERTIKAL (LINEAR LAYOUT MANAGER) ---

        rvVertical.layoutManager = LinearLayoutManager(
            this,
            LinearLayoutManager.VERTICAL, // Orientasi VERTICAL
            false
        )
        // Gunakan adapter lama
        rvVertical.adapter = MyListAdapter(verticalData)


        // --- KONFIGURASI GRID HORIZONTAL (GRID LAYOUT MANAGER) ---

        val spanCount = 2 // Jumlah baris yang Anda inginkan (karena orientasi horizontal)

        // 👈 KEY: LayoutManager adalah GridLayoutManager
        val gridLayoutManager = GridLayoutManager(this, spanCount)

        // 👈 KEY: Secara eksplisit tentukan orientasi Horizontal
        gridLayoutManager.orientation = RecyclerView.HORIZONTAL

        rvHorizontal.layoutManager = gridLayoutManager

        // 👈 KEY: Gunakan Adapter yang baru
        rvHorizontal.adapter = MyGridHorizontalAdapter(horizontalData)
    }
}