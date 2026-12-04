
package com.thian.bkk.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object FavoritStore {

    private const val PREF_NAME = "bkk_favorit"
    private const val KEY_FAVORIT = "daftar_favorit"
    private const val KEY_PERUSAHAAN = "daftar_perusahaan_favorit"

    private fun pref(context: Context) =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    // ======================================
    // FAVORIT LOWONGAN
    // ======================================

    fun getAll(context: Context): List<Lowongan> {
        val json = pref(context).getString(KEY_FAVORIT, null)
            ?: return emptyList()

        val type = object : TypeToken<List<Lowongan>>() {}.type

        return try {
            Gson().fromJson<List<Lowongan>>(json, type)
                ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun isFavorite(context: Context, id: Int): Boolean {
        return getAll(context).any { it.id == id }
    }

    fun toggle(context: Context, lowongan: Lowongan) {
        val daftar = getAll(context).toMutableList()

        if (daftar.any { it.id == lowongan.id }) {
            daftar.removeAll { it.id == lowongan.id }
        } else {
            daftar.add(lowongan)
        }

        pref(context).edit()
            .putString(KEY_FAVORIT, Gson().toJson(daftar))
            .apply()
    }

    // ======================================
    // FAVORIT PERUSAHAAN
    // ======================================

    fun getAllPerusahaan(context: Context): List<Perusahaan> {
        val json = pref(context).getString(KEY_PERUSAHAAN, null)
            ?: return emptyList()

        val type = object : TypeToken<List<Perusahaan>>() {}.type

        return try {
            Gson().fromJson<List<Perusahaan>>(json, type)
                ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun isFavoritePerusahaan(context: Context, id: Int): Boolean {
        return getAllPerusahaan(context).any { it.id == id }
    }

    fun togglePerusahaan(context: Context, perusahaan: Perusahaan) {
        val daftar = getAllPerusahaan(context).toMutableList()

        if (daftar.any { it.id == perusahaan.id }) {
            daftar.removeAll { it.id == perusahaan.id }
        } else {
            daftar.add(perusahaan)
        }

        pref(context).edit()
            .putString(KEY_PERUSAHAAN, Gson().toJson(daftar))
            .apply()
    }
}
