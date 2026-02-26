import java.util.Objects;

class Newspaper extends Publication {
    private String publicationDay;

    public Newspaper(String title, String author, int year, String publicationDay) {
        super(title, author, year);
        this.publicationDay = publicationDay;
    }
@Override
    public String type() {
        return "Газета";
    }

    public String getPublicationDay() {
        return publicationDay;
    }

    public void setPublicationDay(String publicationDay) {
        this.publicationDay = publicationDay;
    }

    @Override
    public void printDetails() {
        System.out.println(type());
        System.out.println(toString());
    }
    public String toString(){
        return super.toString() + " День публикации: " + getPublicationDay();
    }
@Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || obj.getClass() != getClass()) return false;

        Newspaper newspaper = (Newspaper) obj;
        return getYear() == newspaper.getYear() &&
                Objects.equals(getPublicationDay(),newspaper.getPublicationDay()) &&
                Objects.equals(getTitle(), newspaper.getTitle()) &&
                Objects.equals(getAuthor(), newspaper.getAuthor());

    }
    @Override
    public int hashCode(){
       return Objects.hash(getPublicationDay(),getTitle(),getAuthor(),getYear());

    }
}