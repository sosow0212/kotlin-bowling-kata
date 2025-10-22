package bowling

import com.study.bowling.Game
import kotlin.test.Test
import kotlin.test.assertEquals

class GameTest {

    @Test
    fun `스페어 이후 다음 프레임에서 점수를 얻는다면 스페어 프레임 점수는 다음 프레임 점수를 같이 포함한다`() {
        // given
        val game = Game()

        // when
        game.roll(5) // 첫 프레임: 5
        game.roll(5) // 스페어 (5+5=10)
        game.roll(3) // 다음 프레임 첫 볼링
        game.roll(0) // 다음 프레임 두 번째 볼링
        repeat(16) { game.roll(0) } // 나머지 프레임 0점

        // then
        assertEquals(16, game.score()) // 10(스페어) + 3(보너스) + 3(다음 프레임) = 16
    }

    @Test
    fun `스트라이크 이후는 단일 롤로 진행되고 두 배의 점수를 받는다`() {
        // given
        val game = Game()

        // when
        game.roll(10) // 첫 프레임: 스트라이크
        game.roll(3)  // 다음 프레임 첫 볼링
        game.roll(4)  // 다음 프레임 두 번째 볼링
        repeat(16) { game.roll(0) } // 나머지 프레임 0점

        // then
        assertEquals(24, game.score()) // 10(스트라이크) + 3+4(보너스) + 3+4(다음 프레임) = 24
    }
}
