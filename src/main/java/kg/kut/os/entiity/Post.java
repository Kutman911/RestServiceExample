package kg.kut.os.entiity;

import jakarta.persistence.*;
import kg.kut.os.entiity.dto.PostDto;

import java.time.LocalDateTime;

@Entity
@Table(name = "posts")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "title", nullable = false)
    private String title;
    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String author;
    @Column(name = "creation_date", nullable = false)
    private LocalDateTime creationDate;
    @Column(name = "number_of_likes", nullable = false)
    private int numberOfLikes;
    @Column(name = "number_of_dislikes", nullable = false)
    private int numberOfDislikes;

    public Post() {}

    public Post(String title, String author, LocalDateTime creationDate, int numberOfLikes, int numberOfDislikes) {
        this.title = title;
        this.author = author;
        this.creationDate = creationDate;
        this.numberOfLikes = numberOfLikes;
        this.numberOfDislikes = numberOfDislikes;
    }

    public Post(int id, String title, String author, LocalDateTime creationDate, int numberOfLikes, int numberOfDislikes) {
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

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public int getNumberOfLikes() {
        return numberOfLikes;
    }

    public void setNumberOfLikes(int numberOfLikes) {
        this.numberOfLikes = numberOfLikes;
    }

    public int getNumberOfDislikes() {
        return numberOfDislikes;
    }

    public void setNumberOfDislikes(int numberOfDislikes) {
        this.numberOfDislikes = numberOfDislikes;
    }

    public PostDto toDto() {
        return new PostDto(
                this.id,
                this.title,
                this.author,
                this.creationDate.toLocalDate(),
                this.numberOfLikes,
                this.numberOfDislikes
        );
    }
}
