package com.example.findgames.data

data class PcSpecs(
    val gpu: String = "",
    val cpu: String = "",
    val ram: String = "",
    val storage: String = ""
)

data class Game(
    val id: Int,
    val name: String,
    val imageRes: Int,
    val minGpu: String,
    val minCpu: String,
    val minRam: String,
    val minStorage: String,
    val keywords: List<String> = emptyList()
)

enum class Compatibility {
    WILL_RUN,
    WONT_RUN,
    UNKNOWN
}