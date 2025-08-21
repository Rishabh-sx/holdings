package com.example.holdings

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.holdings.databinding.ActivityMainBinding
import com.example.holdings.feature.holdings.ui.HoldingsFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container, HoldingsFragment())
                .commit()
        }
    }
}
