package com.example.librairie

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class AdapterLivres(private val context: Context, private val livres: MutableList<Livre>) :
    RecyclerView.Adapter<AdapterLivres.LivreViewHolder>() {
    inner class LivreViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgLivre: ImageView = itemView.findViewById(R.id.imgLivre)
        val tvTitre: TextView = itemView.findViewById(R.id.tvTitre)
        val tvPrix: TextView = itemView.findViewById(R.id.tvPrix)
        val cbDisponible: CheckBox = itemView.findViewById(R.id.cbDisponible)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LivreViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.livre_item, parent, false)
        return LivreViewHolder(view)
    }
    override fun onBindViewHolder(holder: LivreViewHolder, position: Int) {
        val livre = livres[position]
        holder.tvTitre.text = livre.titre
        holder.tvPrix.text = "${livre.prix} DH"
        holder.cbDisponible.isChecked = livre.disponible
        Glide.with(context)
            .load(livre.imageUrl)
            .into(holder.imgLivre)
        if (livre.disponible) {
            holder.cbDisponible.text = "Disponible"
            holder.cbDisponible.setTextColor(Color.GREEN)
        } else {
            holder.cbDisponible.text = "Non disponible"
            holder.cbDisponible.setTextColor(Color.RED)
        } }
    override fun getItemCount(): Int = livres.size
}
