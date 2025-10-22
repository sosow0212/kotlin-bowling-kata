package com.study.bowling

data class Roll(val pins: Pins) {

    fun score(): Score = Score(pins.count)
}
