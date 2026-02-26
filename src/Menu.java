import org.w3c.dom.ls.LSOutput;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    private final Scanner scanner;
    private final Library library;

    public Menu(Library library) {
        scanner = new Scanner(System.in);
        this.library = library;

    }

    public void start() {
        while (true) {
            System.out.println("Меню с вариантами. Выберите что вы хотите использовать:");
            System.out.println("1: Добавить публикацию");
            System.out.println("2: Вывести список публикаций");
            System.out.println("3: Поиски по автору");
            System.out.println("4: Вывести общее количество публикаций");
            System.out.println("0: Выйти");
            try {
                int choiceOption = scanner.nextInt();
                scanner.nextLine();
                if (choiceOption == 0) {
                    System.out.println("Пока");
                    break;
                }

                choice(choiceOption);
            } catch (InputMismatchException e) {
                System.out.println("Неверный ввод, попробуйте снова");
                System.out.println();
                scanner.nextLine();
                continue;

            }

        }
        scanner.close();
    }

    public void choice(int choiceOption) {
        try {
            switch (choiceOption) {
                case 1:
                    System.out.println("Выберите тип публикации: 1 – Book, 2 – Magazine, 3 – Newspaper");
                    int choiceType = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Введите название:");
                    String bookName = scanner.nextLine();


                    System.out.println("Введите автора:");
                    String authorName = scanner.nextLine();

                    System.out.println("Введите год выпуска:");
                    int yearRelease = scanner.nextInt();
                    scanner.nextLine();
                    Publication pub = null;

                    if (choiceType == 1) {
                        System.out.println("Введите ISBN:");
                        String ISBN = scanner.nextLine();
                        pub = new Book(bookName, authorName, yearRelease, ISBN);
                    }
                    if (choiceType == 2) {
                        System.out.println("Введите номер выпуска:");
                        int issueNumber = scanner.nextInt();
                        scanner.nextLine();
                        pub = new Magazine(bookName, authorName, yearRelease, issueNumber);
                    }
                    if (choiceType == 3) {
                        System.out.println("Введите день выпуска:");
                        String dayPublication = scanner.nextLine();
                        pub = new Newspaper(bookName, authorName, yearRelease, dayPublication);
                    }
                    if (pub != null) {
                        library.addPublication(pub);

                    } else {
                        System.out.println("Неверный тип публикации");
                    }
                    break;
                case 2:
                    System.out.println("Список всех публикаций:");
                    library.listPublications();
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Введите имя автора:");
                    String nameAuthor = scanner.nextLine();
                    library.searchByAuthor(nameAuthor);
                    System.out.println();
                    break;
                case 4:
                    System.out.println("Всего публикаций: " + Publication.getPublicationCount());
                    System.out.println();
                    break;
                default:
                    System.out.println("Запрос не найден");
                    System.out.println();
            }

        } catch (InputMismatchException e) {
            System.out.println("Введены неверный данные");
        }
    }
}
