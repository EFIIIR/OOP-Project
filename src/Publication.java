import java.util.Objects;

abstract class Publication implements Printable {
    private String title;
    private String author;
    private int year;
    private static int publicationCount = 0;


    public Publication(String title,
                       String author,
                       int year) {
        this.author = author;
        this.title = title;
        this.year = year;
        publicationCount++;
    }

    public abstract String type();

    public static int getPublicationCount() {
        return publicationCount;
    }

    @Override
    public String toString() {
        return "Автор: " + getAuthor() +
                "; Название книги: " + getTitle() +
                "; Выпущена в " + getYear() +
                " году;";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || obj.getClass() != getClass()) return false;

        Publication other = (Publication) obj;

        return year == other.year &&
                Objects.equals(title, other.title) &&
                Objects.equals(author, other.author);

    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, year);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}