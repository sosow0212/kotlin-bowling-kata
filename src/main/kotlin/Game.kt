package com.study

import com.study.bowling.Frames
import com.study.bowling.Pins
import com.study.bowling.Rolls

class Game {

    private val rolls = Rolls()
    private val frames = Frames()

    fun roll(downedPins: Int) {
        rolls.add(Pins(downedPins))
    }

    fun score(): Int {
        return frames.calculateTotalScore(rolls).value
    }
}
