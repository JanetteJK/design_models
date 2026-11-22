import java.util.ArrayList;

public class Recommendation implements Cloneable{
    private ArrayList<Book> books;
    private ArrayList<String> favoriteGenres;

    public Recommendation() {
        this.books = new ArrayList<>();
        this.favoriteGenres = new ArrayList<>();
    }
    public void addBook(Book book) {
        books.add(book);
    }
    public void addFavoriteGenre(String genre) {
        favoriteGenres.add(genre);
    }

    @Override
    public Recommendation clone() {
        try {
            Recommendation recommendation = (Recommendation) super.clone();
            recommendation.books = new ArrayList<>();
            for (Book book : this.books) {
                if (favoriteGenres.contains(book.getGenre())) {
                    recommendation.books.add(book.clone());
                }
            }
            recommendation.favoriteGenres = new ArrayList<>();
            for (String genre : this.favoriteGenres) {
                recommendation.favoriteGenres.add(genre);
            }
            return recommendation;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Cloning failed", e);
        }
    }

    public void getBooks() {
        for (Book book : books) {
            System.out.println(book.getTitle() + " by " + book.getAuthor() + " is in " + book.getGenre() + " genre.\nPublished in " + book.getPublicationYear());
        }
    }
    public void removeFavoriteGenre(String genre) {
        favoriteGenres.remove(genre);
    }
    public void getFavoriteGenres() {
        for (String genre : favoriteGenres) {
            System.out.println(genre);
        }
    }
}
