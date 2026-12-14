package labs.pm.data;

/** Contract for an object whose rating can be updated.
 * @param <T> type returned after applying a rating
 * @author Divyam Choudhary
 */
@FunctionalInterface
public interface Rateable<T> {
    Rating DEFAULT_RATING = Rating.NOT_RATED;
    T applyRating(Rating rating);
    default Rating getRating() { return DEFAULT_RATING; }
    static Rating convert(int stars) {
        return stars >= 0 && stars < Rating.values().length ? Rating.values()[stars] : DEFAULT_RATING;
    }
    default T applyRating(int stars) { return applyRating(convert(stars)); }
}