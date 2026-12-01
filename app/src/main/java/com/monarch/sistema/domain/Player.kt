package com.monarch.sistema.domain

data class PlayerStats(
    val strength: Int = 10,
    val intelligence: Int = 10,
    val discipline: Int = 10,
    val selfControl: Int = 10,
    val presence: Int = 10,
    val stability: Int = 10,
    val wisdom: Int = 10
)

data class Player(
    val name: String = "PLAYER",
    val level: Int = 1,
    val experience: Int = 0,
    val stats: PlayerStats = PlayerStats()
) {
    val experienceToNextLevel: Int
        get() = level * 100

    val experienceProgress: Float
        get() = (experience.toFloat() / experienceToNextLevel).coerceIn(0f, 1f)

    fun addExperience(amount: Int): Player {
        require(amount >= 0) { "Experience cannot be negative" }
        var nextLevel = level
        var remainingXp = experience + amount
        while (remainingXp >= nextLevel * 100) {
            remainingXp -= nextLevel * 100
            nextLevel++
        }
        return copy(level = nextLevel, experience = remainingXp)
    }

    val rank: String
        get() = when {
            level >= 100 -> "S"
            level >= 70 -> "A"
            level >= 50 -> "B"
            level >= 30 -> "C"
            level >= 15 -> "D"
            else -> "E"
        }
}
