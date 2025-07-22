package com.example.nefis

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.leanback.app.BrowseSupportFragment
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter
import androidx.leanback.widget.OnItemViewClickedListener

class MainFragment: BrowseSupportFragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        title = "Alien TV"

        val categories = ArrayObjectAdapter(ListRowPresenter())

        // 1. Warzone
        val warzoneAdapter = ArrayObjectAdapter(Card())
        warzoneAdapter.addAll(0, listOf(
            Video("Warzone Clip 1", "Corriendo like bob esponja xd", R.mipmap.warzone1, "Wz", R.raw.warzone1),
            Video("Warzone Clip 2", "NUNCA ME DEN UN SNIPER PLIS xd", R.mipmap.warzone2, "Wz", R.raw.warzone2),
            Video("Warzone Clip 3", "El duo de mancozzz", R.mipmap.warzone3, "Wz", R.raw.warzone3),
            Video("Warzone Clip 4", "Iralo, iralo xd", R.mipmap.warzone4, "Wz", R.raw.warzone4),
            Video("Warzone Clip 5", "El qlo me empezaba a sudar... xd", R.mipmap.warzone5, "Wz", R.raw.warzone5)
        ))
        categories.add(ListRow(HeaderItem(1, "Warzone"), warzoneAdapter))

        // 2. Halo
        val haloAdapter = ArrayObjectAdapter(Card())
        haloAdapter.addAll(0, listOf(
            Video("Halo Clip 1", "HaloGOD", R.mipmap.halo1, "Sci-Fi", R.raw.halo1),
            Video("Halo Clip 2", "Porque WTF con eso xd", R.mipmap.halo2, "Sci-Fi", R.raw.halo2),
            Video("Halo Clip 3", "Bruuuuuh UnU", R.mipmap.halo3, "Sci-Fi", R.raw.halo3),
            Video("Halo Clip 4", "Papi HaloGOD", R.mipmap.halo4, "Sci-Fi", R.raw.halo4),
            Video("Halo Clip 5", "Fuck You cortana", R.mipmap.halo5, "Sci-Fi", R.raw.halo5)
        ))
        categories.add(ListRow(HeaderItem(2, "Halo"), haloAdapter))

        // 3. Roblox
        val robloxAdapter = ArrayObjectAdapter(Card())
        robloxAdapter.addAll(0, listOf(
            Video("Roblox Clip 1", "RobloxGOOOD", R.mipmap.roblox1, "SandBox", R.raw.roblox1),
            Video("Roblox Clip 2", "Cantina Robloxxx", R.mipmap.roblox2, "SandBox", R.raw.roblox2),
            Video("Roblox Clip 3", "Roblox Sinaloa xdn't", R.mipmap.roblox3, "SandBox", R.raw.roblox3),
            Video("Roblox Clip 4", "Jugando a chambear con robloxd", R.mipmap.roblox4, "SandBox", R.raw.roblox4),
            Video("Roblox Clip 5", "Este video es de la ama celeste", R.mipmap.mishito, "SandBox", R.raw.nutella)
        ))
        categories.add(ListRow(HeaderItem(3, "Roblox"), robloxAdapter))

        // 4. Midnight Club
        val midnightAdapter = ArrayObjectAdapter(Card())
        midnightAdapter.addAll(0, listOf(
            Video("Midnight Club Clip 1", "Intro chidota del juego mas chidote", R.mipmap.mnc1, "Carreras", R.raw.mnc1),
            Video("Midnight Club Clip 2", "Interfaz de inicio remake ", R.mipmap.mnc2, "Carreras", R.raw.mnc2),
            Video("Midnight Club Clip 3", "Inicio de carrera de mnc3", R.mipmap.mnc3, "Carreras", R.raw.mnc3),
            Video("Midnight Club Clip 4", "Tuneando los mamalones desde mc3", R.mipmap.mnc4, "Carreras", R.raw.mnc4),
            Video("Midnight Club Clip 5", "Personajes GOD del mnc3", R.mipmap.mnc5, "Carreras", R.raw.mnc5)
        ))
        categories.add(ListRow(HeaderItem(4, "Midnight Club"), midnightAdapter))

        // 5. Minecraft
        val minecraftAdapter = ArrayObjectAdapter(Card())
        minecraftAdapter.addAll(0, listOf(
            Video("Minecraft Clip 1", "This is minecraft bro :')", R.mipmap.minecraft1, "Sobrevive la primera noche", R.raw.minecraft1),
            Video("Minecraft Clip 2", "Biomas bellisimos del bello maincra", R.mipmap.minecraft2, "Castillo medieval en survival", R.raw.minecraft2),
            Video("Minecrafblot Clip 3", "Minecraft con Shaders Broo", R.mipmap.minecraft3, "Shaders chulos mi bro", R.raw.minecraft3),
            Video("Minecraft Clip 4", "Minecraft Crackeado xd", R.mipmap.minecraft4, "Tunning en minecraft", R.raw.minecraft4),
            Video("Minecraft Clip 5", "Minecraft dejando de ser minecraft", R.mipmap.minecraft5, "Castillo medieval en survival", R.raw.minecraft5)


        ))
        categories.add(ListRow(HeaderItem(5, "Minecraft"), minecraftAdapter))

        adapter = categories

        onItemViewClickedListener = OnItemViewClickedListener { _, video, _, _ ->
            val intent = Intent(requireContext(), PlayActivity::class.java).apply {
                putExtra(PlayActivity.MOVIE_EXTRA, video as Video)
            }
            startActivity(intent)
        }
    }
}
