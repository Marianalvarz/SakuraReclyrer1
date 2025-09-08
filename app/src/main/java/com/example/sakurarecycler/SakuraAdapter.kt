package com.example.sakurarecycler

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.sakurarecycler.databinding.ItemSakuraBinding


class SakuraAdapter(private val sakuras: List<Sakura>) :
    RecyclerView.Adapter<SakuraAdapter.SakuraViewHolder>(){

    private lateinit var context: Context

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SakuraAdapter.SakuraViewHolder {
        context= parent.context
        val view = LayoutInflater.from(context).inflate(R.layout.item_sakura, parent, false)
        return SakuraViewHolder(view)
    }

    override fun onBindViewHolder(holder: SakuraAdapter.SakuraViewHolder, position: Int) {
        val sakura = sakuras[position]

        with(holder) {
            binding.nombreSakura.text = sakura.cartasakura
            binding.numeroSakura.text = sakura.id.toString()
            binding.descripcionSakura.text = sakura.descripcion

            // Icono decorativo al lado del nombre
            binding.vectorSakura.setImageResource(sakura.vector)

            // Imagen central
            Glide.with(context)
                .load(sakura.image)
                .fitCenter()
                .override(700, 350)
                .error(R.drawable.ic_launcher_foreground)
                .placeholder(R.drawable.ic_launcher_foreground)
                .into(binding.imagenSakura)
        }
    }



    override fun getItemCount(): Int {
        return sakuras.size
    }

    inner class SakuraViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val binding = ItemSakuraBinding.bind(view)
    }

}