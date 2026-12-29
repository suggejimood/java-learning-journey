package testing;

public class Cart {

    private long total;
    private int size;

    public void add(String name, long price, int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Adet pozitif olmalı: " + name + ", " + qty);
        }
        
        total += price * qty;
        size += qty;
    }

    public long total() {
        return total;
    }

    public int size() {
        return size;
    }
}
