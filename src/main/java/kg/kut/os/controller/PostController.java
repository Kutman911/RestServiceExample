package kg.kut.os.controller;

import kg.kut.os.entiity.Post;
import kg.kut.os.entiity.dto.PostContainerDto;
import kg.kut.os.entiity.dto.PostDto;
import kg.kut.os.entiity.dto.request.CreatePostRequest;
import kg.kut.os.entiity.dto.request.UpdatePostRequest;
import kg.kut.os.repository.PostRepository;
import kg.kut.os.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PostController {
    private final PostService postService;
    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @RequestMapping
    @GetMapping("/posts")
    public PostContainerDto findAll() {
        return postService.findAll();
    }


    @GetMapping("/posts/{id}")
    public PostDto findById(@PathVariable int id) {
        return postService.findByid(id);
    }

    @PostMapping("/posts")
    public PostDto save(@RequestBody CreatePostRequest request) {
        return postService.save(request);

    }

    @PutMapping("/posts/{id}")
    public  PostDto update(@PathVariable int id, @RequestBody UpdatePostRequest request) {
        return postService.update(id, request);
    }

    @DeleteMapping("/posts/{id}")
    public void delete(@PathVariable int id) {
        postService.delete(id);
    }
}
