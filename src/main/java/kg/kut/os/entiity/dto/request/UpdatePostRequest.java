package kg.kut.os.entiity.dto.request;

import kg.kut.os.entiity.Post;

import java.time.LocalDateTime;

public class UpdatePostRequest {
    private final String title;
    private final String author;
    private final int numberOfLikes;
    private final int numberOfDislikes;

    public UpdatePostRequest(String title, String author, int numberOfLikes, int numberOfDislikes) {
        this.title = title;
        this.author = author;
        this.numberOfLikes = numberOfLikes;
        this.numberOfDislikes = numberOfDislikes;
    }

    public Post toEntity(int requestId, LocalDateTime requestCreationDate) {
        return new Post(
                requestId,
                title,
                author,
                requestCreationDate,
                numberOfLikes,
                numberOfDislikes);
    }
}
