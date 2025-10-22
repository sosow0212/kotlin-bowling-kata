package com.study.bowling

data class Pins(val count: Int) {

    init {
        require(count in 0..MAX_PINS) { "핀 개수는 0에서 $MAX_PINS 사이여야 합니다." }
    }

    operator fun plus(other: Pins): Pins {
        return Pins(count + other.count)
    }

    fun isStrike(): Boolean = count == MAX_PINS

    companion object {
        private const val MAX_PINS = 10
    }
}
