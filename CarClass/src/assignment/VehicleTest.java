package assignment;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class VehicleTest {

    @Test
    void testGo() {
        Car car = new Car("フェラーリ", "赤");
        car.setVelocity(10);
        car.go(3);

        assertEquals(30, car.getX());
    }

    @Test
    void testBack() {
        Car car = new Car("フェラーリ", "赤");
        car.setVelocity(10);
        car.go(3);
        car.back(1);

        assertEquals(20, car.getX());
    }

    @Test
    void testDiff() {
        assertEquals(20, Vehicle.diff(40, 20));
    }
}