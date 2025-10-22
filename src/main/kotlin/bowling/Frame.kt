package com.study.bowling

sealed class Frame {

    abstract fun calculateScore(rolls: Rolls, rollIndex: Int): FrameResult

    data object Strike : Frame() {
        override fun calculateScore(rolls: Rolls, rollIndex: Int): FrameResult {
            val baseScore = Score(10)
            val bonus = rolls.calculateStrikeBonus(rollIndex)
            return FrameResult(baseScore + bonus, 1)
        }
    }

    data object Spare : Frame() {
        override fun calculateScore(rolls: Rolls, rollIndex: Int): FrameResult {
            val baseScore = Score(10)
            val bonus = rolls.calculateSpareBonus(rollIndex)
            return FrameResult(baseScore + bonus, 2)
        }
    }

    data object Normal : Frame() {
        override fun calculateScore(rolls: Rolls, rollIndex: Int): FrameResult {
            val score = rolls.getFrameScore(rollIndex)
            return FrameResult(score, 2)
        }
    }

    companion object {
        fun of(rolls: Rolls, rollIndex: Int): Frame {
            return when {
                rolls.isStrike(rollIndex) -> Strike
                rolls.isSpare(rollIndex) -> Spare
                else -> Normal
            }
        }
    }
}
