package interfacesenums;

public enum OrderStatus {

    PENDING("Beklemede"),
    PAID("Ödendi"),
    SHIPPED("Kargoda"),
    DELIVERED("Teslim edildi");

    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    public OrderStatus next() {
        return switch (this) {
            case PENDING -> PAID;
            case PAID -> SHIPPED;
            case SHIPPED, DELIVERED -> DELIVERED;
        };
    }

    public boolean canCancel() {
        return this == PENDING || this == PAID;
    }
}
