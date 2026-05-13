package com.jeevan.kashtakala.data.model

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val experiencePoints: Int = 0,
    val projectsCompleted: Int = 0,
    val quotesGenerated: Int = 0,
    val badges: List<String> = emptyList()
) {
    val level: CarpenterLevel
        get() = CarpenterLevel.fromPoints(experiencePoints)
}

enum class CarpenterLevel(val displayName: String, val minPoints: Int, val nextLevelPoints: Int?) {
    NOVICE("Novice Carpenter", 0, 100),
    APPRENTICE("Apprentice", 100, 300),
    CRAFTSMAN("Craftsman", 300, 700),
    ARTISAN("Artisan", 700, 1500),
    MASTER("Master Crafter", 1500, 3000),
    LEGEND("Woodcraft Legend", 3000, null);

    companion object {
        fun fromPoints(points: Int): CarpenterLevel {
            return entries.findLast { points >= it.minPoints } ?: NOVICE
        }
    }
}
