package com.Space_Invader.Model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PositionTest {

    private Position position;

    @BeforeEach
    void setUp() {
        // Initialize a default position before each test
        position = new Position(0, 0);
    }

    @Test
    void testGetLeft_FromOrigin() {
        Position left = position.getLeft();
        assertEquals(-1, left.getX(), "X coordinate should be decremented by 1");
        assertEquals(0, left.getY(), "Y coordinate should remain the same");
    }

    @Test
    void testGetRight_FromOrigin() {
        Position right = position.getRight();
        assertEquals(1, right.getX(), "X coordinate should be incremented by 1");
        assertEquals(0, right.getY(), "Y coordinate should remain the same");
    }

    @Test
    void testGetUp_FromOrigin() {
        Position up = position.getUp();
        assertEquals(0, up.getX(), "X coordinate should remain the same");
        assertEquals(-1, up.getY(), "Y coordinate should be decremented by 1");
    }

    @Test
    void testGetDown_FromOrigin() {
        Position down = position.getDown();
        assertEquals(0, down.getX(), "X coordinate should remain the same");
        assertEquals(1, down.getY(), "Y coordinate should be incremented by 1");
    }

    @Test
    void testGetLeft_FromPositiveCoordinates() {
        position = new Position(5, 10);
        Position left = position.getLeft();
        assertEquals(4, left.getX(), "X coordinate should be decremented by 1");
        assertEquals(10, left.getY(), "Y coordinate should remain the same");
    }

    @Test
    void testGetRight_FromNegativeCoordinates() {
        position = new Position(-3, 7);
        Position right = position.getRight();
        assertEquals(-2, right.getX(), "X coordinate should be incremented by 1");
        assertEquals(7, right.getY(), "Y coordinate should remain the same");
    }

    @Test
    void testGetUp_FromHighCoordinates() {
        position = new Position(100, -50);
        Position up = position.getUp();
        assertEquals(100, up.getX(), "X coordinate should remain the same");
        assertEquals(-51, up.getY(), "Y coordinate should be decremented by 1");
    }

    @Test
    void testGetDown_FromMaxIntCoordinates() {
        position = new Position(Integer.MAX_VALUE, 0);
        Position down = position.getDown();
        assertEquals(Integer.MAX_VALUE, down.getX(), "X coordinate should remain the same");
        assertEquals(1, down.getY(), "Y coordinate should be incremented by 1");
    }

    @Test
    void testGetLeft_FromMinIntCoordinates() {
        position = new Position(Integer.MIN_VALUE + 1, -1);
        Position left = position.getLeft();
        assertEquals(Integer.MIN_VALUE, left.getX(), "X coordinate should be decremented by 1");
        assertEquals(-1, left.getY(), "Y coordinate should remain the same");
    }
}
