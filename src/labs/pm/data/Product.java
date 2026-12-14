package labs.pm.data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import static java.math.RoundingMode.HALF_UP;
import static labs.pm.data.Rating.NOT_RATED;

/** Base representation of an item in the catalog.
 * @author Sanjay (original source attribution)
 * @author Divyam Choudhary (project maintainer)
 */
public sealed abstract class Product implements Rateable<Product> permits Food, Drink {
    public static final BigDecimal DISCOUNT_RATE = new BigDecimal("0.10");
    private final int id;
    private final String name;
    private final BigDecimal price;
    private final Rating rating;

    Product(int id, String name, BigDecimal price, Rating rating) {
        if (id <= 0) throw new IllegalArgumentException("Product ID must be positive.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Product name cannot be blank.");
        this.id = id;
        this.name = name;
        this.price = Objects.requireNonNull(price, "Product price cannot be null.");
        if (price.signum() < 0) throw new IllegalArgumentException("Product price cannot be negative.");
        this.rating = Objects.requireNonNull(rating, "Product rating cannot be null.");
    }
    public Product(int id, String name, BigDecimal price) { this(id, name, price, NOT_RATED); }
    public int getId() { return id; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    @Override public Rating getRating() { return rating; }
    public BigDecimal getDiscount() { return price.multiply(DISCOUNT_RATE).setScale(2, HALF_UP); }
    public LocalDate getBestBefore() { return LocalDate.now(); }
    @Override public abstract Product applyRating(Rating newRating);
    @Override public String toString() {
        return "Product{" + "id=" + id + ", name='" + name + '\'' + ", price=" + price
                + ", rating=" + rating.getStar() + ", bestBefore=" + getBestBefore() + '}';
    }
    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Product product)) return false;
        return id == product.id;
    }
    @Override public int hashCode() { return Integer.hashCode(id); }
}