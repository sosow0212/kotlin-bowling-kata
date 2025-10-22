package com.study.bowling

class Rolls(
    private val rolls: MutableList<Roll> = mutableListOf()
) {

    fun add(pins: Pins) {
        rolls.add(Roll(pins))
    }

    fun isStrike(index: Int): Boolean {
        return rolls[index].pins
            .isStrike()
    }

    fun isSpare(index: Int): Boolean {
        return (rolls[index].pins + rolls[index + 1].pins).count == MAX_PINS_ON_FRAME
    }

    fun calculateStrikeBonus(index: Int): Score {
        val nextTwoRollsScore = rolls[index + 1].score() + rolls[index + 2].score()
        return nextTwoRollsScore
    }

    fun calculateSpareBonus(index: Int): Score {
        return rolls[index + 2].score()
    }

    fun getFrameScore(index: Int): Score {
        return rolls[index].score() + rolls[index + 1].score()
    }

    fun get(index: Int): Roll = rolls[index]

    companion object {
        private const val MAX_PINS_ON_FRAME = 10
    }
}
