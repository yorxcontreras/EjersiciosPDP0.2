public class DigitalMedia extends LibraryItem {
    private String fileFormat;

    public DigitalMedia(String title, String author, int publicationYear, String fileFormat) {
        super(title, author, publicationYear);
        this.fileFormat = fileFormat;
    }

    public void play() {
        System.out.println("Reproduzindo mídia digital: " + title + " em formato " + fileFormat);
    }

    @Override
    public void borrow() {
        System.out.println("Mídia digital emprestada: " + title);
    }

    @Override
    public void returnItem() {
        System.out.println("Mídia digital devolvida: " + title);
    }
}
