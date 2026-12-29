package testing;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class CartTest {

    private Cart cart;

    @BeforeEach
    void setUp() {
        cart = new Cart();
    }

    @Test
    void newCartIsEmpty() {
        assertEquals(0, cart.total());
    }

    @Test
    void addsItems() {
        cart.add("Kalem", 20, 3);
        cart.add("Defter", 60, 1);

        assertAll(
                () -> assertEquals(120, cart.total()),
                () -> assertEquals(4, cart.size()));
    }

    @ParameterizedTest
    @ValueSource(ints = { 0, -1 })
    void rejectsInvalidQty(int qty) {
        assertThrows(IllegalArgumentException.class, () -> cart.add("Kalem", 20, qty));
    }

    @ParameterizedTest
    @CsvSource({ "20, 3, 60", "15, 1, 15", "0, 5, 0" })
    void calculatesTotal(long price, int qty, long expected) {
        cart.add("Ürün", price, qty);

        assertEquals(expected, cart.total());
    }
}
