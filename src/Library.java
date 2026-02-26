import java.util.ArrayList;
import java.util.List;

 class Library {
    private final List<Publication> publications = new ArrayList<>();

    public void addPublication(Publication pub) {
        publications.add(pub);
    }


    public void listPublications() {
        for (Publication publication : publications) {
            System.out.println(publication);
        }
    }

    public void searchByAuthor(String author) {
        for (Publication publication : publications) {
            if (publication.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(publication);
            } else {
                System.out.println("Такого автора в списке не существует!");
            }
        }
    }
}
