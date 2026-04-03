package nl.tudelft.jpacman.points;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.Map;

import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.level.Player;
import nl.tudelft.jpacman.level.Pellet;
import nl.tudelft.jpacman.sprite.AnimatedSprite;
import nl.tudelft.jpacman.sprite.Sprite;


class DefaultPointCalculatorTest {

    private Player p1() {
        Map<Direction, Sprite> sprites = new HashMap<>();
        sprites.put(Direction.NORTH, null);
        sprites.put(Direction.EAST, null);
        sprites.put(Direction.SOUTH, null);
        sprites.put(Direction.WEST, null);

        AnimatedSprite deathSprite = org.mockito.Mockito.mock(AnimatedSprite.class);
        return new Player(sprites, deathSprite);
    }

    @Test
    void collidedWithAGhost() {
        DefaultPointCalculator calculator = new DefaultPointCalculator();
        Player p1 = p1();
        calculator.collidedWithAGhost(p1, null);
        assertEquals(0, p1.getScore());

    }

    @Test
    void consumedAPellet() {
        DefaultPointCalculator calculator = new DefaultPointCalculator();
        Player p1 = p1();
        Pellet pellet = new Pellet(20, null);
        calculator.consumedAPellet(p1, pellet);
        assertEquals(20, p1.getScore());
    }

    @Test
    void pacmanMoved() {
        DefaultPointCalculator calculator = new DefaultPointCalculator();
        Player p1 = p1();
        calculator.pacmanMoved(p1, Direction.NORTH);
        assertEquals(0, p1.getScore());
    }
}