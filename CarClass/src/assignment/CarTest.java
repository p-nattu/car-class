package assignment;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void testGetFuel() {
        Car car = new Car("フェラーリ", "赤");
        assertEquals(50, car.getFuel());
    }

    @Test
    void testCharge() {
        Car car = new Car("フェラーリ", "赤");
        car.charge(20);

        assertEquals(70, car.getFuel());
    }

    @Test
    void testChargeOver100() {
        Car car = new Car("フェラーリ", "赤");
        car.charge(60);

        assertEquals(100, car.getFuel());
    }
}