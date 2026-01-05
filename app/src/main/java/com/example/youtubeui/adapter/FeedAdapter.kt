package com.example.youtubeui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.youtubeui.data.FeedItem
import com.example.youtubeui.databinding.FeedItemBinding

class FeedAdapter(private val list: List<FeedItem>) : RecyclerView.Adapter<FeedAdapter.ViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = FeedItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.onBind(list[position])
    }

    override fun getItemCount(): Int = list.size

    inner class ViewHolder(private val binding: FeedItemBinding) : RecyclerView.ViewHolder(binding.root){
        fun onBind(feedItem: FeedItem){
            binding.ivBigImage.setImageResource(feedItem.thumbnailImg)
            binding.circleImageView.setImageResource(feedItem.channelImg)
            binding.textView.text = feedItem.videoTitle
            binding.videoInfo.text = "${feedItem.channelName} * ${feedItem.viewsCount} * ${feedItem.postedHours}"
            binding.videoDuration.text = feedItem.videoDuration
        }
    }

}