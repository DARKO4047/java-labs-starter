package edu.course.lab04;
import java.util.Objects;
public final class Book {
    private final String isbn;
    private final String title;

    public Book (String isbn, String title){
        if (isbn == null || isbn.isEmpty()) {
            throw new IllegalArgumentException("isbn не может быть пустым");
        }

        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("загловок не может быть пустым");
        }
        this.isbn = isbn;
        this.title = title;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null){
            return false;
        }
        if (!(obj instanceof Book)==true){
            return false;
        }
        Book otherBook = (Book) obj;
        if (otherBook.isbn.length() != this.isbn.length()){
            return false;
        }
        for (int i = 0; i < otherBook.isbn.length(); i++){
            if (this.isbn.charAt(i) != otherBook.isbn.charAt(i)){
                return false;
            }
        }
        return true;
    }
    @Override
    public int hashCode(){
        return isbn.hashCode();

    }
    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }
}
