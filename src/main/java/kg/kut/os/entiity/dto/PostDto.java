package kg.kut.os.entiity.dto;

import java.time.LocalDate;

public class PostDto {

    private final int id;
    private final String title;
    private final String author;
    private final LocalDate creationDate;
    private final int numberOfLikes;
    private final int numberOfDislikes;

    public PostDto(int id, String title, String author, LocalDate creationDate, int numberOfLikes, int numberOfDislikes) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.creationDate = creationDate;
        this.numberOfLikes = numberOfLikes;
        this.numberOfDislikes = numberOfDislikes;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public int getNumberOfLikes() {
        return numberOfLikes;
    }

    public int getNumberOfDislikes() {
        return numberOfDislikes;
    }
}
