package labs.pm.data;

import java.math.BigDecimal;
import java.text.MessageFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.Comparator;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/** Manages products, reviews, reports, filtering, discounts and localization.
 * @author Divyam Choudhary
 */
public class ProductManager {
    private static final Logger LOGGER = Logger.getLogger(ProductManager.class.getName());
    private static final Map<String, ResourceFormatter> FORMATTERS = Map.of(
            "en-GB", new ResourceFormatter(Locale.UK),
            "en-US", new ResourceFormatter(Locale.US),
            "en-IN", new ResourceFormatter(Locale.forLanguageTag("en-IN")),
            "ru-RU", new ResourceFormatter(Locale.forLanguageTag("ru-RU")),
            "fr-FR", new ResourceFormatter(Locale.FRANCE),
            "zh-CN", new ResourceFormatter(Locale.CHINA),
            "ml-IN", new ResourceFormatter(Locale.forLanguageTag("ml-IN")));
    private final Map<Product, List<Review>> products = new HashMap<>();
    private ResourceFormatter formatter;

    public ProductManager(String languageTag) { formatter = resolveFormatter(languageTag); }
    public ProductManager(Locale locale) {
        this(Objects.requireNonNull(locale, "Locale cannot be null.").toLanguageTag());
    }
    public void changeLocale(String languageTag) { formatter = resolveFormatter(languageTag); }
    private static ResourceFormatter resolveFormatter(String languageTag) {
        return FORMATTERS.getOrDefault(languageTag, FORMATTERS.get("en-IN"));
    }
    public static Set<String> getSupportedLocales() { return FORMATTERS.keySet(); }

    public Product createProduct(int id, String name, BigDecimal price, Rating rating, LocalDate bestBefore) {
        Product product = new Food(id, name, price, rating, bestBefore);
        addProduct(product);
        return product;
    }
    public Product createProduct(int id, String name, BigDecimal price, Rating rating) {
        Product product = new Drink(id, name, price, rating);
        addProduct(product);
        return product;
    }
    private void addProduct(Product product) {
        if (products.containsKey(product))
            throw new IllegalArgumentException("A product with ID " + product.getId() + " already exists.");
        products.put(product, new ArrayList<>());
    }

    public Product reviewProduct(int id, Rating rating, String comment) {
        try { return reviewProduct(findProduct(id), rating, comment); }
        catch (ProductManagerException exception) {
            LOGGER.log(Level.WARNING, exception.getMessage());
            return null;
        }
    }
    public Product reviewProduct(Product product, Rating rating, String comment) {
        Objects.requireNonNull(product, "Product cannot be null.");
        Objects.requireNonNull(rating, "Rating cannot be null.");
        List<Review> existingReviews = products.get(product);
        if (existingReviews == null)
            throw new IllegalArgumentException("Product ID " + product.getId() + " is not in this catalog.");
        List<Review> updatedReviews = new ArrayList<>(existingReviews);
        updatedReviews.add(new Review(rating, comment));
        double averageRating = updatedReviews.stream().mapToInt(review -> review.rating().ordinal())
                .average().orElse(0.0);
        Rating aggregateRating = Rateable.convert((int) Math.round(averageRating));
        Product updatedProduct = product.applyRating(aggregateRating);
        products.remove(product);
        products.put(updatedProduct, updatedReviews);
        return updatedProduct;
    }
    public Product findProduct(int id) throws ProductManagerException {
        return products.keySet().stream().filter(product -> product.getId() == id).findFirst()
                .orElseThrow(() -> new ProductManagerException("Product with ID " + id + " was not found."));
    }
    public void printProductReport(int id) {
        try { printProductReport(findProduct(id)); }
        catch (ProductManagerException exception) { LOGGER.log(Level.INFO, exception.getMessage()); }
    }
    public void printProductReport(Product product) {
        Objects.requireNonNull(product, "Product cannot be null.");
        List<Review> reviews = products.get(product);
        if (reviews == null) {
            LOGGER.log(Level.WARNING, "Cannot print a report for an unregistered product: {0}", product.getId());
            return;
        }
        List<Review> sortedReviews = new ArrayList<>(reviews);
        Collections.sort(sortedReviews);
        StringBuilder report = new StringBuilder(formatter.formatProduct(product)).append(System.lineSeparator());
        if (sortedReviews.isEmpty()) report.append(formatter.getText("noReviews")).append(System.lineSeparator());
        else sortedReviews.stream().map(formatter::formatReview)
                .forEach(review -> report.append(review).append(System.lineSeparator()));
        System.out.print(report);
    }
    public void printProduct(Predicate<Product> filter, Comparator<Product> sorter) {
        Objects.requireNonNull(filter, "Filter cannot be null.");
        Objects.requireNonNull(sorter, "Sorter cannot be null.");
        String report = products.keySet().stream().filter(filter).sorted(sorter)
                .map(formatter::formatProduct).collect(Collectors.joining(System.lineSeparator()));
        if (!report.isEmpty()) System.out.println(report);
    }
    public Map<String, String> getDiscount() {
        return products.keySet().stream().collect(Collectors.groupingBy(
                product -> product.getRating().getStar(),
                Collectors.collectingAndThen(
                        Collectors.reducing(BigDecimal.ZERO, Product::getDiscount, BigDecimal::add),
                        formatter.moneyFormat::format)));
    }

    private static final class ResourceFormatter {
        private final ResourceBundle resources;
        private final DateTimeFormatter dateFormat;
        private final NumberFormat moneyFormat;
        private ResourceFormatter(Locale locale) {
            resources = ResourceBundle.getBundle("labs.pm.data.resources", locale);
            dateFormat = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).localizedBy(locale);
            moneyFormat = NumberFormat.getCurrencyInstance(locale);
        }
        private String formatProduct(Product product) {
            String productType = product instanceof Food ? resources.getString("food") : resources.getString("drink");
            return MessageFormat.format(resources.getString("product"), product.getName(),
                    moneyFormat.format(product.getPrice()), product.getRating().getStar(),
                    dateFormat.format(product.getBestBefore()), productType);
        }
        private String formatReview(Review review) {
            return MessageFormat.format(resources.getString("review"), review.rating().getStar(), review.comment());
        }
        private String getText(String key) { return resources.getString(key); }
    }
}