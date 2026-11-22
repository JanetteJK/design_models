public class RecommendationBuilder {
    private Recommendation recommendation;

    public RecommendationBuilder() {
        reset();
    }
    public void reset() {
        recommendation = new Recommendation();
    }
    public void addBook(String title, String author, String genre, String publicationYear) {
        recommendation.addBook(new Book(author, title, genre, publicationYear));
    }
    public Recommendation getResult() {
        Recommendation rec = recommendation;
        reset();
        return rec;
    }
}
