package nl.tudelft.jpacman.points;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

class PointCalculatorLoaderTest {

    @Test
    void load() {
        PointCalculatorLoader loader = new PointCalculatorLoader();
        PointCalculator calculator = loader.load();
        assertThat(calculator).isInstanceOf(DefaultPointCalculator.class);
    }
}