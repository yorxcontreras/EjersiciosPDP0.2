public class LibraryManagementSystem {
    public void testar() {
        LibraryItem book = new Book("1984", "George Orwell", 1949, "Distopia");
        LibraryItem magazine = new Magazine("Revista Ciência", "Vários autores", 2025, 12);
        LibraryItem digital = new DigitalMedia("Curso Java", "Autor X", 2023, "MP4");

        LibraryItem[] items = {book, magazine, digital};

        for (LibraryItem item : items) {
            item.displayInfo();
            item.borrow();
            item.returnItem();

            if (item instanceof Book) {
                Book b = (Book) item;
                b.readSample();
            } else if (item instanceof Magazine) {
                Magazine m = (Magazine) item;
                m.flipPages();
            } else if (item instanceof DigitalMedia) {
                DigitalMedia d = (DigitalMedia) item;
                d.play();
            }

            System.out.println("-----------");
        }
    }
}
