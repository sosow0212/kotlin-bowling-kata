package com.study.bowling

class Game {

    private val rolls = IntArray(TOTAL_ROUND_COUNT)
    private var currentRound = 0

    fun roll(downedPins: Int) {
        rolls[currentRound] = downedPins
        currentRound++
    }

    fun score(): Int {
        var totalScore = 0
        var rollIndex = 0

        for (frame in 1..MAX_GAME_FRAME) {
            if (isStrike(rollIndex)) {
                totalScore += MAX_SCORE_OF_ROUND + calculateStrikeBonus(rollIndex)
                rollIndex += 1
            } else if (isSpare(rollIndex)) {
                totalScore += MAX_SCORE_OF_ROUND + calculateSpareBonus(rollIndex)
                rollIndex += 2
            } else {
                totalScore += rolls[rollIndex] + rolls[rollIndex + 1]
                rollIndex += 2
            }
        }
        return totalScore
    }

    private fun isStrike(rollIndex: Int): Boolean {
        return rolls[rollIndex] == MAX_SCORE_OF_ROUND
    }

    private fun isSpare(rollIndex: Int): Boolean {
        return rolls[rollIndex] + rolls[rollIndex + 1] == MAX_SCORE_OF_ROUND
    }

    private fun calculateStrikeBonus(rollIndex: Int): Int {
        return rolls[rollIndex + 1] + rolls[rollIndex + 2]
    }

    private fun calculateSpareBonus(rollIndex: Int): Int {
        return rolls[rollIndex + 2]
    }

    companion object {
        private const val TOTAL_ROUND_COUNT = 21
        private const val MAX_GAME_FRAME = 10
        private const val MAX_SCORE_OF_ROUND = 10
    }
}
