package kg.kut.os.service;

import jakarta.transaction.Transactional;
import kg.kut.os.entiity.Post;
import kg.kut.os.entiity.dto.PostContainerDto;
import kg.kut.os.entiity.dto.PostDto;
import kg.kut.os.entiity.dto.request.CreatePostRequest;
import kg.kut.os.entiity.dto.request.UpdatePostRequest;
import kg.kut.os.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PostService {
    private final PostRepository postRepository;

    @Autowired
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public PostContainerDto findAll() {
        List<PostDto> posts = postRepository.findAll().stream()
                .map(Post :: toDto)
                .collect(Collectors.toList());
        return new PostContainerDto(posts);
    }

    public PostDto findByid(int id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found with id: " + id))
                .toDto();
    }

    public PostDto save(CreatePostRequest request) {
        Post post = request.toEntity();
        return postRepository.save(post).toDto();
    }

    public PostDto update(int id, UpdatePostRequest request) {
        Post post = postRepository.findById(id)
                .map(existingPost -> {
                    Post updatedPost = request.toEntity(existingPost.getId(), existingPost.getCreationDate());
                    return postRepository.save(updatedPost);
                })
                .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
        return post.toDto();
    }

    public void delete(int id) {
        if (!postRepository.existsById(id)) {
            throw new RuntimeException("Post not found with id: " + id);
        }
        postRepository.deleteById(id);
    }
}
