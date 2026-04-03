package nl.tudelft.jpacman.level;

import nl.tudelft.jpacman.npc.Ghost;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.sprite.AnimatedSprite;
import nl.tudelft.jpacman.sprite.Sprite;

import java.util.HashMap;
import java.util.Map;

class PlayerTest {
    private Player p1(AnimatedSprite deathSprite) {
        Map<Direction, Sprite> sprites = new HashMap<>();
        sprites.put(Direction.NORTH, mock(Sprite.class));
        sprites.put(Direction.EAST, mock(Sprite.class));
        sprites.put(Direction.SOUTH, mock(Sprite.class));
        sprites.put(Direction.WEST, mock(Sprite.class));
        return new Player(sprites, deathSprite);
    }


    @Test
    void isAlive() {
        AnimatedSprite deathSprite = mock(AnimatedSprite.class);
        Player p1 = p1(deathSprite);

        assertTrue(p1.isAlive());
    }

    @Test
    void isDead() {
        AnimatedSprite deathSprite = mock(AnimatedSprite.class);
        Player p1 = p1(deathSprite);
        p1.setAlive(false);
        assertFalse(p1.isAlive());
    }

    @Test
    void zeroScore() {
        AnimatedSprite deathSprite = mock(AnimatedSprite.class);
        Player p1 = p1(deathSprite);
        assertEquals(0, p1.getScore());
    }

    @Test
    void testGetScore() {
        AnimatedSprite deathSprite = mock(AnimatedSprite.class);
        Player p1 = p1(deathSprite);
        p1.addPoints(20);
        assertEquals(20, p1.getScore());
    }

    @Test
    void testDeathSprite() {
        AnimatedSprite deathSprite = mock(AnimatedSprite.class);
        Player p1 = p1(deathSprite);
        p1.setAlive(false);
        assertEquals(deathSprite, p1.getSprite());
    }

    @Test
    void testStoresKiller() {
        AnimatedSprite deathSprite = mock(AnimatedSprite.class);
        Player p1 = p1(deathSprite);
        Ghost killer = mock(Ghost.class);

        p1.setKiller(killer);
        assertEquals(killer, p1.getKiller());
    }

    @Test
    void testClearsKiller() {
        AnimatedSprite deathSprite = mock(AnimatedSprite.class);
        Player p1 = p1(deathSprite);
        Ghost killer = mock(Ghost.class);
        p1.setKiller(killer);
        p1.setAlive(true);
        assertNull(p1.getKiller());
    }


}