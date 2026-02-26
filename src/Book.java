import java.util.Objects;

class Book extends Publication {
    private String ISBN;

    public Book(String title, String author, int year, String ISBN) {
        super(title, author, year);
        this.ISBN = ISBN;
    }

    @Override
    public String type() {
        return "Книга";
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    @Override
    public void printDetails() {
        System.out.println(type());
        System.out.println(toString());
//d dsada
    }

    @Override
    public String toString() {
        return super.toString() + " ISBN: " + getISBN();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || obj.getClass() != getClass()) return false;

        Book book = (Book) obj;
        return getYear() == book.getYear() &&
                Objects.equals(getISBN(), book.getISBN()) &&
                Objects.equals(getAuthor(), book.getAuthor()) &&
                Objects.equals(getTitle(), book.getTitle());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getISBN(), getAuthor(), getYear(), getTitle());
    }

}