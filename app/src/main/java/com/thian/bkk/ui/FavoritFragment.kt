package com.thian.bkk.ui

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.thian.bkk.R
import com.thian.bkk.data.FavoritStore

class FavoritFragment : Fragment(R.layout.fragment_favorit) {

    private lateinit var adapter: LowonganAdapter

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(
            R.id.rvFavorit
        )

        adapter = LowonganAdapter(
            onClick = {
                DetailActivity.open(
                    requireContext(),
                    DetailActivity.TYPE_JOB,
                    it.id
                )
            },
            onFavoriteClick = {
                FavoritStore.toggle(requireContext(), it)
                tampilkanFavorit()
            },
            isFavorite = {
                FavoritStore.isFavorite(requireContext(), it)
            }
        )

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        tampilkanFavorit()
    }

    override fun onResume() {
        super.onResume()

        if (::adapter.isInitialized) {
            tampilkanFavorit()
        }
    }

    private fun tampilkanFavorit() {
        val daftar = FavoritStore.getAll(requireContext())

        adapter.submitList(daftar)

        view?.findViewById<TextView>(R.id.tvKosong)
            ?.visibility = if (daftar.isEmpty()) {
            View.VISIBLE
        } else {
            View.GONE
        }
    }
}