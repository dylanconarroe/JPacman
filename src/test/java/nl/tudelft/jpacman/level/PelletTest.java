package nl.tudelft.jpacman.level;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import nl.tudelft.jpacman.sprite.Sprite;

class PelletTest {

    @Test
    void getValue() {
        Sprite sprite = mock(Sprite.class);
        Pellet pellet = new Pellet(5, sprite);
        assertEquals(5, pellet.getValue());
    }

    @Test
    void getSprite() {
        Sprite sprite = mock(Sprite.class);
        Pellet pellet = new Pellet(5, sprite);
        assertEquals(sprite, pellet.getSprite());
    }

    @Test
    void testZeroPellet() {
        Sprite sprite = mock(Sprite.class);
        Pellet pellet = new Pellet(0, sprite);
        assertEquals(0, pellet.getValue());
    }

    @Test
    void testNegativePellet() {
        Sprite sprite = mock(Sprite.class);
        Pellet pellet = new Pellet(-10, sprite);
        assertEquals(-10, pellet.getValue());
    }
}