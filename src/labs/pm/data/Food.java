package labs.pm.data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/** Food product with a best-before date.
 * @author Divyam Choudhary
 */
public final class Food extends Product {
    private final LocalDate bestBefore;
    Food(int id, String name, BigDecimal price, Rating rating, LocalDate bestBefore) {
        super(id, name, price, rating);
        this.bestBefore = Objects.requireNonNull(bestBefore, "Best-before date cannot be null.");
    }
    @Override public BigDecimal getDiscount() {
        return bestBefore.isEqual(LocalDate.now()) ? super.getDiscount() : BigDecimal.ZERO;
    }
    @Override public LocalDate getBestBefore() { return bestBefore; }
    @Override public Product applyRating(Rating newRating) {
        return new Food(getId(), getName(), getPrice(), newRating, bestBefore);
    }
}