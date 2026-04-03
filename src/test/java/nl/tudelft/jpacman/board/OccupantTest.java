package nl.tudelft.jpacman.board;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test suite to confirm that {@link Unit}s correctly (de)occupy squares.
 *
 * @author Jeroen Roosen 
 *
 */
class OccupantTest {

    /**
     * The unit under test.
     */
    private Unit unit;

    /**
     * Resets the unit under test.
     */
    @BeforeEach
    void setUp() {
        unit = new BasicUnit();
    }

    /**
     * Asserts that a unit has no square to start with.
     */
    @Test
    void noStartSquare() {
        assertThat(unit.hasSquare()).isFalse();
    }

    /**
     * Tests that the unit indeed has the target square as its base after
     * occupation.
     */
    @Test
    void testOccupy() {
        BasicSquare square = new BasicSquare();
        unit.occupy(square);

        assertThat(unit.hasSquare()).isTrue();
        assertThat(unit.getSquare()).isEqualTo(square);
        assertThat(square.getOccupants()).contains(unit);
    }

    /**
     * Test that the unit indeed has the target square as its base after
     * double occupation.
     */
    @Test
    void testReoccupy() {
        BasicSquare square = new BasicSquare();
        BasicSquare otherSquare = new BasicSquare();
        unit.occupy(square);
        unit.occupy(otherSquare);

        assertThat(unit.hasSquare()).isTrue();
        assertThat(unit.getSquare()).isEqualTo(otherSquare);
        assertThat(square.getOccupants()).doesNotContain(unit);
        assertThat(otherSquare.getOccupants()).contains(unit);
    }

    @Test
    void testLeaveSquare() {
        BasicSquare square = new BasicSquare();
        unit.occupy(square);
        assertThat(unit.hasSquare()).isTrue();

        unit.leaveSquare();
        assertThat(unit.hasSquare()).isFalse();
        assertThat(square.getOccupants()).doesNotContain(unit);
    }
}

