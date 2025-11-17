package com.example.tripapp.Adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.tripapp.Model.Place
import com.example.tripapp.databinding.ViewholderRecommendedBinding
import android.content.Context

class RecommendedAdapter(private val places: List<Place>):
RecyclerView.Adapter<RecommendedAdapter.ViewHolder>(){
    private lateinit var context: Context
    class ViewHolder(val binding: ViewholderRecommendedBinding):
            RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecommendedAdapter.ViewHolder {
        context=parent.context
        val binding=ViewholderRecommendedBinding.inflate(
            LayoutInflater.from(context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecommendedAdapter.ViewHolder, position: Int) {
        val trip=places[position]
        Glide.with(context)
            .load(trip.picUrl)
            .into(holder.binding.img)
        holder.binding.titleTxt.text=trip.title
    }

    override fun getItemCount(): Int =places.size
}