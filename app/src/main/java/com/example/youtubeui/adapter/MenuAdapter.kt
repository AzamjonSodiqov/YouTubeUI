package com.example.youtubeui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.youtubeui.data.FeedMenu
import com.example.youtubeui.databinding.MenuItemBinding

class MenuAdapter(private val list: List<FeedMenu>) : RecyclerView.Adapter<MenuAdapter.ViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = MenuItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.onBind(list[position])
    }

    override fun getItemCount(): Int = list.size

    inner class ViewHolder(private val binding: MenuItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun onBind(feedMenu: FeedMenu){
            binding.menuName.text = feedMenu.menuName
        }
    }
}