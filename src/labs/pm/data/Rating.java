package labs.pm.data;

/** Rating values used by products and customer reviews.
 * @author Divyam Choudhary
 */
public enum Rating {
    NOT_RATED("☆☆☆☆☆"), ONE_STAR("★☆☆☆☆"), TWO_STAR("★★☆☆☆"),
    THREE_STAR("★★★☆☆"), FOUR_STAR("★★★★☆"), FIVE_STAR("★★★★★");

    private final String stars;
    Rating(String stars) { this.stars = stars; }
    public String getStar() { return stars; }
}