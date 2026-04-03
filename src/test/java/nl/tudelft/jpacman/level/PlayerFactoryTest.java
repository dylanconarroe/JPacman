package nl.tudelft.jpacman.level;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.HashMap;
import java.util.Map;

import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.sprite.AnimatedSprite;
import nl.tudelft.jpacman.sprite.PacManSprites;
import nl.tudelft.jpacman.sprite.Sprite;

class PlayerFactoryTest {

    @Test
    void createPacMan() {
        PacManSprites sprites = mock(PacManSprites.class);
        Map<Direction, Sprite> spriteMap = new HashMap<>();
        spriteMap.put(Direction.NORTH, mock(Sprite.class));
        spriteMap.put(Direction.EAST, mock(Sprite.class));
        spriteMap.put(Direction.SOUTH, mock(Sprite.class));
        spriteMap.put(Direction.WEST, mock(Sprite.class));

        AnimatedSprite deathSprite = mock(AnimatedSprite.class);

        when(sprites.getPacmanSprites()).thenReturn(spriteMap);
        when(sprites.getPacManDeathAnimation()).thenReturn(deathSprite);

        PlayerFactory factory = new PlayerFactory(sprites);
        Player p1 = factory.createPacMan();
        assertNotNull(p1);

        p1.setDirection(Direction.NORTH);
        assertEquals(spriteMap.get(Direction.NORTH), p1.getSprite());
    }

    @Test
    void getSprites() {
        PacManSprites sprites = mock(PacManSprites.class);
        PlayerFactory factory = new PlayerFactory(sprites);
        assertEquals(sprites,  factory.getSprites());
    }
}