package java2.session03.Bai6;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

record Post(String title, List<String> tags) {}

public class Main {
    public static void main(String[] args) {
        List<Post> posts = List.of(
            new Post("Java Programming", List.of("java", "backend")),
            new Post("Python Data Science", List.of("python", "data")),
            new Post("Fullstack Web", List.of("java", "frontend", "web"))
        );

        List<String> allTags = posts.stream()
            .flatMap(post -> post.tags().stream()) 
            .distinct()                           
            .collect(Collectors.toList());

        System.out.println("Tat ca cac tag trong he thong:");
        allTags.forEach(System::println);
    }
}