package com.example.cardview

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.cardview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val categories = listOf(
            Category("CLOTHES", R.drawable.clothes),
            Category("TV", R.drawable.tv),
            Category("LAPTOPS", R.drawable.laptop),
            Category("SPEAKERS", R.drawable.speakers),
            Category("BAGS", R.drawable.bags),
            Category("FRIDGES", R.drawable.fridge)
        )

        binding.categoryRecyclerView.apply {
            layoutManager = GridLayoutManager(this@MainActivity, 2)
            adapter = CategoryAdapter(categories)
            setHasFixedSize(true)
        }
    }
}
