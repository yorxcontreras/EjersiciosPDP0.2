public class Book extends LibraryItem {
    private String genre;

    public Book(String title, String author, int publicationYear, String genre) {
        super(title, author, publicationYear);
        this.genre = genre;
    }

    public void readSample() {
        System.out.println("Lendo uma amostra do livro: " + title);
    }

    @Override
    public void borrow() {
        System.out.println("Livro emprestado: " + title);
    }

    @Override
    public void returnItem() {
        System.out.println("Livro devolvido: " + title);
    }
}
