package testing;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CheckoutTest {

    private PaymentGateway gateway;
    private Checkout checkout;
    private Cart cart;

    @BeforeEach
    void setUp() {
        gateway = mock(PaymentGateway.class);
        checkout = new Checkout(gateway);
        cart = new Cart();
        cart.add("Kalem", 20, 3);
    }

    @Test
    void paysCartTotal() {
        assertTrue(checkout.pay(cart));

        verify(gateway).charge(60);
    }

    @Test
    void returnsFalseWhenGatewayFails() {
        doThrow(new IllegalStateException("Ödeme reddedildi")).when(gateway).charge(60);

        assertFalse(checkout.pay(cart));
    }
}
