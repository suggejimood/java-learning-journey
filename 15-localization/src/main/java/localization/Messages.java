package localization;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class Messages {

    private static final String BUNDLE = "messages";

    public static String greeting(Locale locale) {
        return ResourceBundle.getBundle(BUNDLE, locale).getString("greeting");
    }

    public static String cartItems(Locale locale, String name, int count) {
        String pattern = ResourceBundle.getBundle(BUNDLE, locale).getString("cart.items");
        
        return new MessageFormat(pattern, locale).format(new Object[] { name, count });
    }
}
