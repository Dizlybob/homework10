public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Война и мир", 1865, new Author("Лев", "Толстой"));

        Book book2 = new Book("Евгений Онегин", 1825, new Author("Александр", "Пушкин"));

        System.out.println("Название книги: " + book1.getTitle());
        System.out.println("Автора книги: " + book1.getAuthor());
        System.out.println("Год первой публикации: " + book1.getPublicationYear());

        System.out.println(" ");

        System.out.println("Название книги: " + book2.getTitle());
        System.out.println("Автора книги: " + book2.getAuthor());
        System.out.println("Год первой публикации: " + book2.getPublicationYear());

        System.out.println(" ");
        System.out.println("Домашняя работа - Методы объектов");
        System.out.println(" ");

        System.out.println(book1.toString());
        System.out.println(book2.toString());

        System.out.println(" ");

        System.out.println("Результат сравнивания книг: " + book1.equals(book2));

        System.out.println(" ");

        System.out.println("HashCode книги " + book1.getTitle() + ": "+book1.hashCode());
        System.out.println("HashCode книги " + book2.getTitle() + ": "+book2.hashCode());
        if (book1.hashCode() == book2.hashCode()) {
            System.out.println("HashCode-ы книг одинаковые");
        } else {
            System.out.println("HashCode-ы книг разные");
        }
    }
}