package oop;

public class InitOrder {

    private static final StringBuilder LOG = new StringBuilder();

    static {
        LOG.append("static");
    }

    {
        LOG.append(" -> instance");
    }

    public InitOrder() {
        LOG.append(" -> constructor");
    }

    public static String initOrder() {
        new InitOrder();
        
        return LOG.toString();
    }
}
