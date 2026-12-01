package com.monarch.sistema.domain

data class Quest(
    val id: Int,
    val title: String,
    val description: String,
    val rewardXp: Int,
    val completed: Boolean = false
) {
    fun complete(): Quest = copy(completed = true)
}
