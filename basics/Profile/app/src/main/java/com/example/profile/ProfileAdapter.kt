package com.example.profile

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProfileAdapter():RecyclerView.Adapter<ProfileAdapter.ProfileViewHolder>() {
    private var profiles : List<Profile> = emptyList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProfileViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_profile,parent,false)
        return  ProfileViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProfileViewHolder, position: Int) {
        holder.bind(profiles[position])
    }

    override fun getItemCount(): Int = profiles.size
    fun setProfiles(it: List<Profile>) {
        this.profiles = it
        notifyDataSetChanged()
    }

    inner class ProfileViewHolder(itemView : View):RecyclerView.ViewHolder(itemView)
    {
        private val userName:TextView = itemView.findViewById(R.id.tvProfile)

        fun bind(profile: Profile) {

            userName.text = profile.name

        }

    }
}