import java.util.Scanner;

public class Main {
    public static void main(String[]args) {
        Director director = new Director();
        RecommendationBuilder recommendationBuilder = new RecommendationBuilder();
        director.contructRecommendation( recommendationBuilder);
        Recommendation recommendation = recommendationBuilder.getResult();

        Scanner scanner = new Scanner(System.in);

        String input = "";
        while (!(input.equals("e"))) {
            System.out.println("\nPress 1 to add a book\nPress 2 to add favorite genre\nPress 3 to show favorite genres\nPress 4 to remove favorite genre\nPress 5 to get recommendation\nPress e to exit\n");
            input = scanner.nextLine();
            switch (input) {
                case "1":
                System.out.println("Enter book title");
                String title = scanner.nextLine();
                System.out.println("Enter book author");
                String author = scanner.nextLine();
                System.out.println("Enter book genre");
                String genre = scanner.nextLine();
                System.out.println("Enter book publication year");
                String publicationYear = scanner.nextLine();
                recommendation.addBook(new Book(author, title, genre, publicationYear));
                break;
                case "2":
                System.out.println("Enter favorite genre");
                String favoriteGenre = scanner.nextLine();
                recommendation.addFavoriteGenre(favoriteGenre);
                break;
                case "3":
                recommendation.getFavoriteGenres();
                break;
                case "4":
                System.out.println("Enter favorite genre to remove");
                String genreToRemove = scanner.nextLine();
                recommendation.removeFavoriteGenre(genreToRemove);
                break;
                case "5":
                    System.out.println("Recommendations based on your favorite genres:\n");
                    Recommendation recommendation2 = recommendation.clone();
                    recommendation2.getBooks();
                    break;
            }
        }
    }
}
