public class Book {
    private Author author;
    private String title;
    private int publicationYear;

    public Book(String title,int publicationYear, Author author) {
        this.title = title;
        this.publicationYear = publicationYear;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public String getAuthor() {
        return author.getName() + " " + author.getSurname();
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return "Книга: " + title + " Дата выпуска: " + publicationYear + "г. Автор: " + author.toString();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (getClass() != other.getClass() || this == null || other == null) {
            return false;
        }
        Book b2 = (Book) other;
        return title.equals(b2.title) && getPublicationYear() == b2.getPublicationYear() && author.equals(b2.author);
    }


    @Override
    public int hashCode() {
        return java.util.Objects.hash(title,publicationYear,author);
    }
}
