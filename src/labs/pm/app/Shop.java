package labs.pm.app;

import labs.pm.data.Product;
import labs.pm.data.ProductManager;
import labs.pm.data.Rating;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.Locale;

/** Demonstrates product creation, reviews, ratings, discounts, filtering and sorting.
 * @author Divyam Choudhary
 */
public final class Shop {
    private Shop() {}
    public static void main(String[] args) {
        Locale locale = args.length > 0 ? Locale.forLanguageTag(args[0]) : Locale.US;
        ProductManager manager = new ProductManager(locale);
        Product tea = manager.createProduct(101, "Tea", new BigDecimal("1.99"), Rating.NOT_RATED, LocalDate.now());
        tea = manager.reviewProduct(tea, Rating.FOUR_STAR, "Nice hot cup of tea");
        tea = manager.reviewProduct(tea, Rating.TWO_STAR, "A little weak");
        tea = manager.reviewProduct(tea, Rating.FOUR_STAR, "Fine tea");
        Product coffee = manager.createProduct(102, "Coffee", new BigDecimal("1.99"), Rating.NOT_RATED);
        coffee = manager.reviewProduct(coffee, Rating.THREE_STAR, "Coffee was okay");
        coffee = manager.reviewProduct(coffee, Rating.FIVE_STAR, "Perfect with sugar");
        manager.createProduct(103, "Cake", new BigDecimal("3.99"), Rating.NOT_RATED, LocalDate.now().plusDays(2));
        manager.createProduct(104, "Cookie", new BigDecimal("2.99"), Rating.NOT_RATED, LocalDate.now());
        manager.createProduct(105, "Hot Chocolate", new BigDecimal("2.50"), Rating.NOT_RATED);
        manager.createProduct(106, "Chocolate", new BigDecimal("2.50"), Rating.NOT_RATED, LocalDate.now().plusDays(3));
        System.out.println("=== PRODUCT REPORTS ===");
        for (int id = 101; id <= 106; id++) { manager.printProductReport(id); System.out.println(); }
        System.out.println("=== DISCOUNT TOTALS BY RATING ===");
        manager.getDiscount().forEach((rating, discount) -> System.out.printf("%s  %s%n", rating, discount));
        System.out.println("\n=== PRODUCTS UNDER 2.00, HIGHEST RATED FIRST ===");
        manager.printProduct(p -> p.getPrice().compareTo(new BigDecimal("2.00")) < 0,
                Comparator.comparing(Product::getRating).reversed().thenComparing(Product::getPrice));
    }
}