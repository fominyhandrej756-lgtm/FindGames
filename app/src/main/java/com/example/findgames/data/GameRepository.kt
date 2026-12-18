package com.example.findgames.data

import com.example.findgames.R

object GameRepository {

    val games = listOf(
        Game(
            id = 1,
            name = "Minecraft",
            imageRes = R.drawable.minecraft,
            minGpu = "Intel HD Graphics 4000",
            minCpu = "Intel Core i3",
            minRam = "4 GB",
            minStorage = "1 GB",
            keywords = listOf("майнкрафт", "майн", "minecraft", "mine")
        ),
        Game(
            id = 2,
            name = "GTA V",
            imageRes = R.drawable.gta_v,
            minGpu = "NVIDIA 9800 GT",
            minCpu = "Intel Core 2 Quad",
            minRam = "4 GB",
            minStorage = "65 GB",
            keywords = listOf("гта", "gta", "гта 5", "gta 5", "gta v")
        ),
        Game(
            id = 3,
            name = "Cyberpunk 2077",
            imageRes = R.drawable.cyberpunk,
            minGpu = "GTX 780",
            minCpu = "Intel Core i5-3570K",
            minRam = "8 GB",
            minStorage = "70 GB",
            keywords = listOf("киберпанк", "cyberpunk", "кибер", "2077")
        ),
        Game(
            id = 4,
            name = "The Witcher 3",
            imageRes = R.drawable.witcher3,
            minGpu = "GTX 660",
            minCpu = "Intel Core i5-2500K",
            minRam = "6 GB",
            minStorage = "35 GB",
            keywords = listOf("ведьмак", "witcher", "ведьмак 3", "witcher 3")
        ),
        Game(
            id = 5,
            name = "Counter-Strike 2",
            imageRes = R.drawable.cs2,
            minGpu = "GTX 1050",
            minCpu = "Intel Core i5",
            minRam = "8 GB",
            minStorage = "30 GB",
            keywords = listOf("кс", "кс 2", "cs", "cs2", "counter", "counter-strike", "контра")
        ),
        Game(
            id = 6,
            name = "Elden Ring",
            imageRes = R.drawable.elden_ring,
            minGpu = "GTX 1060",
            minCpu = "Intel Core i5-8400",
            minRam = "12 GB",
            minStorage = "60 GB",
            keywords = listOf("элден", "elden", "elden ring", "кольцо")
        ),
        Game(
            id = 7,
            name = "Red Dead Redemption 2",
            imageRes = R.drawable.rdr2,
            minGpu = "GTX 770",
            minCpu = "Intel Core i5-2500K",
            minRam = "8 GB",
            minStorage = "150 GB",
            keywords = listOf("ред дед", "rdr", "rdr2", "red dead", "реддед")
        )
    )

    fun search(query: String): List<Game> {
        if (query.isBlank()) return emptyList()

        val q = query.lowercase().trim()

        return games.filter { game ->
            game.name.lowercase().contains(q) ||
                    game.keywords.any { it.contains(q) || q.contains(it) }
        }
    }

    fun getById(id: Int): Game? = games.find { it.id == id }
}