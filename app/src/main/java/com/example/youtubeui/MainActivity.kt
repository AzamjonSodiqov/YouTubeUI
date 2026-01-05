package com.example.youtubeui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.view.menu.MenuAdapter
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.youtubeui.adapter.FeedAdapter
import com.example.youtubeui.data.FeedItem
import com.example.youtubeui.data.FeedMenu
import com.example.youtubeui.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var feedList: MutableList<FeedItem> = ArrayList()
    private var feedMenu: MutableList<FeedMenu> = ArrayList()

    private var feedAdapter: FeedAdapter? = null
    private var menuAdapter: com.example.youtubeui.adapter.MenuAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initData()
        initAdapters()
        initRv()
    }

    private fun initData(){
        feedMenu.add(FeedMenu("All"))
        feedMenu.add(FeedMenu("Music"))
        feedMenu.add(FeedMenu("News"))
        feedMenu.add(FeedMenu("Mixes"))
        feedMenu.add(FeedMenu("Live"))
        feedMenu.add(FeedMenu("Action Thrillers"))
        feedMenu.add(FeedMenu("Android Studio"))
        feedMenu.add(FeedMenu("Science fiction"))
        feedMenu.add(FeedMenu("AI"))


        feedList.add(FeedItem(
            R.drawable.img_1,
            R.drawable.profile_img,
            "Video Title 1",
            "Channel 1",
            234,
            "2 hours ago",
            "45:12"
            ))
        feedList.add(FeedItem(
            R.drawable.img_2,
            R.drawable.profile_img,
            "Video Title 2",
            "Channel 2",
            20,
            "10 mins ago",
            "23:23"
            ))
        feedList.add(FeedItem(
            R.drawable.img_3,
            R.drawable.profile_img,
            "Video Title 3",
            "Channel 3",
            20,
            "20 mins ago",
            "20:56"
            ))
        feedList.add(FeedItem(
            R.drawable.img_4,
            R.drawable.profile_img,
            "Video Title 4",
            "Channel 4",
            40,
            "1 hour ago",
            "12:20"
            ))
        feedList.add(FeedItem(
            R.drawable.img_5,
            R.drawable.profile_img,
            "Video Title 5",
            "Channel 5",
            120,
            "40 mins ago",
            "09:11"
            ))
    }

    private fun initAdapters(){
        feedAdapter = FeedAdapter(feedList)
        menuAdapter = com.example.youtubeui.adapter.MenuAdapter(feedMenu)
    }

    private fun initRv(){
        binding.rvFeedMenu.adapter = menuAdapter
        binding.rvFeedVideos.adapter = feedAdapter
    }
}