package com.study.bowling

data class Score(val value: Int) {

    operator fun plus(other: Score): Score {
        return Score(value + other.value)
    }

    companion object {
        fun createZeroScore(): Score {
            return Score(0)
        }
    }
}

