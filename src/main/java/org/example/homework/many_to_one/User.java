package org.example.homework.many_to_one;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    List<Post> allUserPosts;

    public User() {
    }

    public Long getId() {
        return id;
    }

    public List<Post> getAllUserPosts() {
        return allUserPosts;
    }

    public void setAllUserPosts(List<Post> allUserPosts) {
        this.allUserPosts = allUserPosts;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", allUserPosts=" +
                allUserPosts.stream()
                        .map(Post::getId)
                        .toList()
                +
                '}';
    }
}
