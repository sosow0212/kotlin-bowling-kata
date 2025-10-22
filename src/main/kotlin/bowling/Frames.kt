package com.study.bowling

class Frames {

    fun calculateTotalScore(rolls: Rolls): Score {
        var totalScore = Score.createZeroScore()
        var rollIndex = 0

        repeat(MAX_FRAMES) {
            val frame = Frame.of(rolls, rollIndex)
            val result = frame.calculateScore(rolls, rollIndex)
            totalScore += result.score
            rollIndex += result.spendRolls
        }

        return totalScore
    }

    companion object {
        private const val MAX_FRAMES = 10
    }
}
