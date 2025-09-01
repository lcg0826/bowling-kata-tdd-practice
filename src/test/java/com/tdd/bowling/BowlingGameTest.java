package com.tdd.bowling;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BowlingGameTest {

    Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }


    @Test
    @DisplayName("20전 전부 0")
    void gutterGame() {

        rollMany(20, 0);

        assertThat(game.score()).isEqualTo(0);

    }



    @Test
    @DisplayName("20번 전부 1")
    void allOnes() {

        rollMany(20, 1);

        Assertions.assertThat(game.score()).isEqualTo(20);
    }

    @Test
    @DisplayName("스페어하면 보너스 점수 추가")
    void oneSpare() {
        rollSpare();
        game.roll(3);
        rollMany(17, 0);
        assertThat(game.score()).isEqualTo(10 + 3 + 3);
    }


    @Test
    @DisplayName("스트라이크")
    void oneStrike() {
        rollStrike();
        game.roll(3);
        game.roll(4);

        rollMany(16, 0);
        assertThat(game.score()).isEqualTo(10 + 3 + 4 + 3 + 4);
    }

    @Test
    @DisplayName("퍼펙트 게임")
    void perfectGame() {
        rollMany(12, 10);
        assertThat(game.score()).isEqualTo(300);

    }

    private void rollStrike() {
        game.roll(10);
    }


    private void rollMany(Integer n, Integer pins) {
        IntStream.range(0, n).forEach(i -> game.roll(pins));
    }

    private void rollSpare() {
        game.roll(5);
        game.roll(5);
    }
}