package labs.pm.data;

import java.math.BigDecimal;
import java.time.LocalTime;

/** Drink product with a time-limited evening happy-hour discount.
 * @author Divyam Choudhary
 */
public final class Drink extends Product {
    private static final LocalTime HAPPY_HOUR_START = LocalTime.of(17, 30);
    private static final LocalTime HAPPY_HOUR_END = LocalTime.of(18, 30);
    Drink(int id, String name, BigDecimal price, Rating rating) {
        super(id, name, price, rating);
    }
    @Override public BigDecimal getDiscount() {
        LocalTime now = LocalTime.now();
        boolean eligible = now.isAfter(HAPPY_HOUR_START) && now.isBefore(HAPPY_HOUR_END);
        return eligible ? super.getDiscount() : BigDecimal.ZERO;
    }
    @Override public Product applyRating(Rating newRating) {
        return new Drink(getId(), getName(), getPrice(), newRating);
    }
}