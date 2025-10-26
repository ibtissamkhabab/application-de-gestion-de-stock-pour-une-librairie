package com.example.librairie

import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var etTitre: EditText
    private lateinit var etPrix: EditText
    private lateinit var etImageUrl: EditText
    private lateinit var cbDisponible: CheckBox
    private lateinit var btnAjouter: Button
    private lateinit var recyclerLivres: RecyclerView

    // Dark/Light Mode
    private lateinit var switchDarkMode: Switch
    private lateinit var tvMode: TextView
    private lateinit var mainLayout: LinearLayout

    private val listeLivres = mutableListOf<Livre>()
    private lateinit var adapter: AdapterLivres

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialiser les vues
        mainLayout = findViewById(R.id.mainLayout) // ton root layout doit avoir cet id
        etTitre = findViewById(R.id.etTitre)
        etPrix = findViewById(R.id.etPrix)
        etImageUrl = findViewById(R.id.etImageUrl)
        cbDisponible = findViewById(R.id.cbDisponible)
        btnAjouter = findViewById(R.id.btnAjouter)
        recyclerLivres = findViewById(R.id.recyclerLivres)

        switchDarkMode = findViewById(R.id.switchDarkMode)
        tvMode = findViewById(R.id.tvMode)

        setDarkMode(true)

        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            setDarkMode(!isChecked) // inversé pour que OFF = Dark, ON = Light
        }

        adapter = AdapterLivres(this, listeLivres)
        recyclerLivres.layoutManager = LinearLayoutManager(this)
        recyclerLivres.adapter = adapter

        // Ajouter un livre

        btnAjouter.setOnClickListener {
            val titre = etTitre.text.toString()
            val prixTexte = etPrix.text.toString()
            val imageUrl = etImageUrl.text.toString()
            val disponible = cbDisponible.isChecked
            if (titre.isEmpty() || prixTexte.isEmpty() || imageUrl.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs",
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener }
            val prix = prixTexte.toDoubleOrNull()
            if (prix == null || prix <= 0) {
                Toast.makeText(this, "Le prix doit être supérieur à 0",
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener }
            val livre = Livre(titre, prix, imageUrl, disponible)
            listeLivres.add(livre)
            adapter.notifyItemInserted(listeLivres.size - 1)

            etTitre.text.clear()
            etPrix.text.clear()
            etImageUrl.text.clear()
            cbDisponible.isChecked = false
        }
    }

    // Fonction pour appliquer Dark ou Light Mode
    private fun setDarkMode(isDark: Boolean) {
        if (isDark) {
            mainLayout.setBackgroundColor(Color.BLACK)
            tvMode.text = "Dark Mode"
            tvMode.setTextColor(Color.WHITE)
            etTitre.setTextColor(Color.WHITE)
            etPrix.setTextColor(Color.WHITE)
            etImageUrl.setTextColor(Color.WHITE)
            cbDisponible.setTextColor(Color.WHITE)
            btnAjouter.setTextColor(Color.WHITE)
            recyclerLivres.setBackgroundColor(Color.BLACK)
            switchDarkMode.isChecked = false
        } else {
            mainLayout.setBackgroundColor(Color.WHITE)
            tvMode.text = "Light Mode"
            tvMode.setTextColor(Color.BLACK)
            etTitre.setTextColor(Color.BLACK)
            etPrix.setTextColor(Color.BLACK)
            etImageUrl.setTextColor(Color.BLACK)
            cbDisponible.setTextColor(Color.BLACK)
            btnAjouter.setTextColor(Color.BLACK)
            recyclerLivres.setBackgroundColor(Color.WHITE)
            switchDarkMode.isChecked = true
        }
    }
}
