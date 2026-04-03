package nl.tudelft.jpacman.level;

import nl.tudelft.jpacman.npc.Ghost;
import nl.tudelft.jpacman.points.PointCalculator;
import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.board.BasicSquare;
import nl.tudelft.jpacman.sprite.AnimatedSprite;
import nl.tudelft.jpacman.sprite.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import static org.junit.jupiter.api.Assertions.*;

class PlayerCollisionsTest {
    private PointCalculator calculator;
    private PlayerCollisions collisions;
    private Player p1;
    private Pellet pellet;
    private Ghost ghost;

    private static class TestGhost extends Ghost{
        TestGhost(Map<Direction, Sprite> spriteMap){
            super(spriteMap, 100, 10);
        }

        @Override
        public java.util.Optional<Direction> nextAiMove() {
            return java.util.Optional.empty();
        }
    }

    @BeforeEach
    void setUp() {
        calculator = mock(PointCalculator.class);
        collisions = new PlayerCollisions(calculator);

        Map<Direction, Sprite> spriteMap = new HashMap<>();
        spriteMap.put(Direction.NORTH, mock(Sprite.class));
        spriteMap.put(Direction.EAST, mock(Sprite.class));
        spriteMap.put(Direction.SOUTH, mock(Sprite.class));
        spriteMap.put(Direction.WEST, mock(Sprite.class));

        AnimatedSprite deathSprite = mock(AnimatedSprite.class);
        p1 = new Player(spriteMap, deathSprite);
        pellet = new Pellet(10, mock(Sprite.class));

        Map<Direction, Sprite> ghostSprite = new HashMap<>();
        ghostSprite.put(Direction.NORTH, mock(Sprite.class));
        ghostSprite.put(Direction.EAST, mock(Sprite.class));
        ghostSprite.put(Direction.SOUTH, mock(Sprite.class));
        ghostSprite.put(Direction.WEST, mock(Sprite.class));
        ghost = new TestGhost(ghostSprite);
    }

    @Test
    void ghostCollideWithPlayer() {
        collisions.collide(ghost, p1);
        verify(calculator).collidedWithAGhost(p1, ghost);
        assertFalse(p1.isAlive());
        assertEquals(ghost, p1.getKiller());

    }

    @Test
    void playerCollideWithGhost() {
        collisions.collide(p1, ghost);
        verify(calculator).collidedWithAGhost(p1, ghost);
        assertFalse(p1.isAlive());
        assertEquals(ghost, p1.getKiller());
    }

    @Test
    void playerVersusGhost() {
        collisions.playerVersusGhost(p1, ghost);
        verify(calculator).collidedWithAGhost(p1, ghost);
        assertFalse(p1.isAlive());
        assertEquals(ghost, p1.getKiller());
    }

    @Test
    void playerVersusPellet() {
        BasicSquare square = new BasicSquare();
        pellet.occupy(square);
        collisions.playerVersusPellet(p1, pellet);
        verify(calculator).consumedAPellet(p1, pellet);
        assertFalse(pellet.hasSquare());
        assertFalse(square.getOccupants().contains(pellet));
    }
}