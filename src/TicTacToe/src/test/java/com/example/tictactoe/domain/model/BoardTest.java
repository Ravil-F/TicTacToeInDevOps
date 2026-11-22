package com.example.tictactoe.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Board")
public class BoardTest {
    private static final int SIZE = 3;

    @Nested
    @DisplayName("constructor")
    class Constructor {

        @Test
        @DisplayName("creates matrix of size×size filled with zeros")
        void createsEmptyMatrix() {
            Board board = new Board(SIZE);

            assertEquals(SIZE, board.getSize());
            int[][] m = board.getMatrix();
            assertNotNull(m);
            assertEquals(SIZE, m.length);
            for (int y = 0; y < SIZE; y++) {
                assertEquals(SIZE, m[y].length);
                for (int x = 0; x < SIZE; x++) {
                    assertEquals(0, m[y][x], "cell (" + y + "," + x + ") should be 0");
                }
            }
        }

        @Test
        @DisplayName("size = 1 is valid")
        void sizeOneIsValid() {
            Board board = new Board(1);
            assertEquals(1, board.getSize());
            assertEquals(1, board.getMatrix().length);
        }

        @ParameterizedTest(name = "size = {0} throws IllegalArgumentException")
        @ValueSource(ints = {0, -1, -100, Integer.MIN_VALUE})
        void rejectsNonPositiveSize(int size) {
            IllegalArgumentException ex = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Board(size)
            );
            assertTrue(ex.getMessage().contains("must be positive"),
                    "message should mention 'must be positive', but was: " + ex.getMessage());
            assertTrue(ex.getMessage().contains(String.valueOf(size)),
                    "message should contain the invalid size, but was: " + ex.getMessage());
        }
    }

    @Nested
    @DisplayName("checkCoord")
    class CheckCoord {

        private final Board board = new Board(SIZE);

        @ParameterizedTest(name = "x = {0} is inside")
        @ValueSource(ints = {0, 1, 2})
        void inRangeReturnsTrue(int coord) {
            assertTrue(board.checkCoord(coord));
        }

        @ParameterizedTest(name = "x = {0} is outside")
        @ValueSource(ints = {-1, -100, 3, 4, Integer.MAX_VALUE, Integer.MIN_VALUE})
        void outOfRangeReturnsFalse(int coord) {
            assertFalse(board.checkCoord(coord));
        }
    }

    @Nested
    @DisplayName("putValue / takeValue")
    class PutAndTake {

        private final Board board = new Board(SIZE);

        @Test
        @DisplayName("putValue(x, y, v) writes to matrix[y][x] (не транспонирует)")
        void writesToMatrixYx() {
            // x = 1 (столбец), y = 0 (строка)
            board.putValue(1, 0, 1);

            assertEquals(1, board.getMatrix()[0][1], "matrix[0][1] должен стать 1");
            assertEquals(0, board.getMatrix()[1][0], "matrix[1][0] не должен меняться");
        }

        @Test
        @DisplayName("putValue(0, 1, v) writes to matrix[1][0]")
        void writesToMatrixYxSecond() {
            board.putValue(0, 1, -1);

            assertEquals(-1, board.getMatrix()[1][0]);
            assertEquals(0,  board.getMatrix()[0][1]);
        }

        @Test
        @DisplayName("takeValue(x, y) reads matrix[y][x]")
        void readsFromMatrixYx() {
            board.getMatrix()[0][1] = 1;
            assertEquals(1, board.takeValue(1, 0));

            board.getMatrix()[1][0] = -1;
            assertEquals(-1, board.takeValue(0, 1));
        }

        @Test
        @DisplayName("putValue/takeValue roundtrip for every cell")
        void roundtripEveryCell() {
            int n = 0;
            for (int y = 0; y < SIZE; y++) {
                for (int x = 0; x < SIZE; x++) {
                    int v = ++n;
                    board.putValue(x, y, v);
                    assertEquals(v, board.takeValue(x, y),
                            "value should roundtrip at x=" + x + ", y=" + y);
                }
            }
        }

        @Test
        @DisplayName("putValue does not touch other cells")
        void doesNotTouchOtherCells() {
            board.putValue(0, 0, 1);
            board.putValue(2, 2, -1);

            assertEquals(1,  board.getMatrix()[0][0]);
            assertEquals(-1, board.getMatrix()[2][2]);
            assertEquals(0,  board.getMatrix()[0][2]);
            assertEquals(0,  board.getMatrix()[2][0]);
            assertEquals(0,  board.getMatrix()[1][1]);
        }

        @Test
        @DisplayName("putValue can overwrite existing cell")
        void canOverwrite() {
            board.putValue(1, 1, 1);
            board.putValue(1, 1, -1);
            assertEquals(-1, board.takeValue(1, 1));
        }

        @Test
        @DisplayName("putValue with x out of range throws IllegalArgumentException")
        void putValueInvalidX() {
            assertThrows(IllegalArgumentException.class, () -> board.putValue(-1, 0, 1));
            assertThrows(IllegalArgumentException.class, () -> board.putValue(SIZE, 0, 1));
        }

        @Test
        @DisplayName("putValue with y out of range throws IllegalArgumentException")
        void putValueInvalidY() {
            assertThrows(IllegalArgumentException.class, () -> board.putValue(0, -1, 1));
            assertThrows(IllegalArgumentException.class, () -> board.putValue(0, SIZE, 1));
        }

        @Test
        @DisplayName("putValue with both x and y out of range throws IllegalArgumentException")
        void putValueInvalidBoth() {
            assertThrows(IllegalArgumentException.class, () -> board.putValue(-1, -1, 1));
            assertThrows(IllegalArgumentException.class, () -> board.putValue(SIZE, SIZE, 1));
        }

        @Test
        @DisplayName("putValue with invalid coords does not modify the board")
        void invalidPutValueDoesNotModifyBoard() {
            assertThrows(IllegalArgumentException.class, () -> board.putValue(-1, 0, 1));

            for (int y = 0; y < SIZE; y++) {
                for (int x = 0; x < SIZE; x++) {
                    assertEquals(0, board.getMatrix()[y][x],
                            "cell (" + y + "," + x + ") should remain 0");
                }
            }
        }
    }

    @Nested
    @DisplayName("setMatrix")
    class SetMatrix {

        @Test
        @DisplayName("replaces matrix entirely")
        void replacesMatrix() {
            Board board = new Board(SIZE);
            int[][] replacement = {
                    { 1, -1,  1},
                    {-1,  1, -1},
                    { 0,  0,  0}
            };
            board.setMatrix(replacement);

            assertArrayEquals(replacement[0], board.getMatrix()[0]);
            assertArrayEquals(replacement[1], board.getMatrix()[1]);
            assertArrayEquals(replacement[2], board.getMatrix()[2]);
        }

        @Test
        @DisplayName("does not change size")
        void doesNotChangeSize() {
            Board board = new Board(SIZE);
            board.setMatrix(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}});
            assertEquals(SIZE, board.getSize());
        }
    }
}
