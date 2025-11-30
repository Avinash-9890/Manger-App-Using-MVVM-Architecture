package com.example.managerapp.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.managerapp.R
import com.example.managerapp.data.local.itemDatabase
import com.example.managerapp.data.repository.itemRepository
import com.example.managerapp.ui.add.AdditemActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.managerapp.utils.ViewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: MainViewModel
    private lateinit var adapter: itemAdapter   // item hi rakha

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Database → DAO → Repo
        val dao = itemDatabase.getDatabase(this).itemDao()
        val repo = itemRepository(dao)

        // ViewModel factory
        viewModel = ViewModelFactory.MainViewModelFactory(repo)
            .create(MainViewModel::class.java)

        // Adapter
        adapter = itemAdapter()

        val rv = findViewById<RecyclerView>(R.id.rvItems)
        val emptyView = findViewById<TextView>(R.id.tvEmpty)

        rv.adapter = adapter
        rv.layoutManager = LinearLayoutManager(this)

        // Observe items
        viewModel.items.observe(this) { list ->
            adapter.submitList(list)
            emptyView.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }

        // Add item button
        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            startActivity(Intent(this, AdditemActivity::class.java))
        }
    }
}
