public class Main {
    public static void main(String[] args) {
        Author levTolstoy = new Author("Лев", "Толстой");
        Book warAndPeace = new Book("Война и мир", 1865, levTolstoy);

        Author alexandrPushkin = new Author("Александр", "Пушкин");
        Book evgeniyOnegin = new Book("Евгений Онегин", 1825, alexandrPushkin);

        System.out.println("Название книги: " + warAndPeace.getTitle());
        System.out.println("Автора книги: " + levTolstoy.getName() + " " + levTolstoy.getSurname());
        System.out.println("Год первой публикации: " + warAndPeace.getPublicationYear());

        System.out.println(" ");

        System.out.println("Название книги: " + evgeniyOnegin.getTitle());
        System.out.println("Автора книги: " + alexandrPushkin.getName() + " " + alexandrPushkin.getSurname());
        System.out.println("Год первой публикации: " + evgeniyOnegin.getPublicationYear());
    }
}