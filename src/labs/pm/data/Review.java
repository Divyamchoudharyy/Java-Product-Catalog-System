package labs.pm.data;

import java.util.Objects;

/** Immutable customer review containing a star rating and a written comment.
 * @author Divyam Choudhary
 */
public record Review(Rating rating, String comment) implements Comparable<Review> {
    public Review {
        Objects.requireNonNull(rating, "Review rating cannot be null.");
        comment = Objects.requireNonNullElse(comment, "").trim();
    }
    @Override
    public int compareTo(Review other) {
        return Integer.compare(other.rating.ordinal(), rating.ordinal());
    }
}