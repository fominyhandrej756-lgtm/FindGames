
package com.example.findgames.data

object CompatibilityChecker {

    private val gpuScore = mapOf(
        "rtx 4090" to 100,
        "rtx 4080" to 95,
        "rtx 4070 ti" to 90,
        "rtx 4070" to 85,
        "rtx 4060 ti" to 80,
        "rtx 4060" to 75,
        "rtx 3090" to 94,
        "rtx 3080" to 89,
        "rtx 3070" to 82,
        "rtx 3060 ti" to 77,
        "rtx 3060" to 70,
        "rtx 2080 ti" to 83,
        "rtx 2080" to 78,
        "rtx 2070" to 72,
        "rtx 2060" to 65,

        "gtx 1080 ti" to 80,
        "gtx 1080" to 70,
        "gtx 1070" to 62,
        "gtx 1060" to 50,
        "gtx 1050 ti" to 38,
        "gtx 1050" to 32,
        "gtx 1660 ti" to 60,
        "gtx 1660" to 55,
        "gtx 1650" to 45,
        "gtx 780" to 35,
        "gtx 770" to 30,
        "gtx 660" to 20,

        "rx 7900 xtx" to 98,
        "rx 7900 xt" to 93,
        "rx 7800 xt" to 88,
        "rx 7700 xt" to 82,
        "rx 7600" to 76,
        "rx 6900 xt" to 90,
        "rx 6800 xt" to 85,
        "rx 6700 xt" to 78,
        "rx 6600" to 68,

        "intel iris xe" to 18,
        "intel uhd" to 12,
        "intel hd graphics 4000" to 8,
        "nvidia 9800 gt" to 10
    )

    private val cpuScore = mapOf(
        "i9-14900" to 100,
        "i9-13900" to 95,
        "i7-14700" to 92,
        "i7-13700" to 88,
        "i5-14600" to 85,
        "i5-13600" to 82,
        "i5-12400" to 75,
        "i5-11400" to 70,
        "i5-10400" to 65,
        "i3-12100" to 62,
        "i5-8400" to 55,
        "i5-3570" to 35,
        "i5-2500" to 30,

        "ryzen 9 7950" to 100,
        "ryzen 9 7900" to 95,
        "ryzen 7 7800" to 92,
        "ryzen 7 7700" to 88,
        "ryzen 5 7600" to 85,
        "ryzen 5 5600" to 78,
        "ryzen 5 5500" to 72,
        "ryzen 5 3600" to 68,
        "ryzen 5 2600" to 58,
        "ryzen 3" to 40,

        "core 2" to 10,
        "i9" to 50,
        "i7" to 40,
        "i5" to 25,
        "i3" to 20
    )

    fun check(game: Game, pc: PcSpecs): Compatibility {

        if (
            pc.gpu.isBlank() ||
            pc.cpu.isBlank() ||
            pc.ram.isBlank() ||
            pc.storage.isBlank()
        ) {
            return Compatibility.UNKNOWN
        }

        val userGpu = getScore(pc.gpu, gpuScore)
        val needGpu = getScore(game.minGpu, gpuScore)

        val userCpu = getScore(pc.cpu, cpuScore)
        val needCpu = getScore(game.minCpu, cpuScore)

        if (
            userGpu == null ||
            needGpu == null ||
            userCpu == null ||
            needCpu == null
        ) {
            return Compatibility.UNKNOWN
        }

        val userRam = extractNumber(pc.ram)
        val needRam = extractNumber(game.minRam)

        val userStorage = extractNumber(pc.storage)
        val needStorage = extractNumber(game.minStorage)

        if (
            userRam <= 0 ||
            needRam <= 0 ||
            userStorage <= 0 ||
            needStorage <= 0
        ) {
            return Compatibility.UNKNOWN
        }

        val gpuOk = userGpu >= needGpu
        val cpuOk = userCpu >= needCpu
        val ramOk = userRam >= needRam
        val storageOk = userStorage >= needStorage

        return if (gpuOk && cpuOk && ramOk && storageOk) {
            Compatibility.WILL_RUN
        } else {
            Compatibility.WONT_RUN
        }
    }

    private fun getScore(
        text: String,
        scores: Map<String, Int>
    ): Int? {

        val normalized = text.lowercase().trim()

        return scores.entries
            .filter { normalized.contains(it.key) }
            .maxByOrNull { it.key.length }
            ?.value
    }

    private fun extractNumber(text: String): Int {

        val number = Regex("""\d+""")
            .find(text)
            ?.value
            ?.toIntOrNull() ?: return 0

        return if (text.contains("tb", ignoreCase = true)) {
            number * 1024
        } else {
            number
        }
    }
}
