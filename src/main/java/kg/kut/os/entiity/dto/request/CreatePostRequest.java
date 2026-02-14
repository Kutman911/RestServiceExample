package kg.kut.os.entiity.dto.request;

import kg.kut.os.entiity.Post;

import java.time.LocalDateTime;

public class CreatePostRequest {
    private final String author;
    private final String title;

    public CreatePostRequest(String author, String title) {
        this.author = author;
        this.title = title;
    }


    public Post toEntity() {
        return new Post(title,
                author,
                LocalDateTime.now(),
                0,
                0);
    }
}
