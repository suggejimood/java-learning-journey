package testing;

public class Checkout {

    private final PaymentGateway gateway;

    public Checkout(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public boolean pay(Cart cart) {
        try {
            gateway.charge(cart.total());
            
            return true;
        } catch (IllegalStateException e) {
            return false;
        }
    }
}
