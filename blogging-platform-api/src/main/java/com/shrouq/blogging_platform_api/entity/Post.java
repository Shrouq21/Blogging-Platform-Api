package com.shrouq.blogging_platform_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;
@Entity
@RequiredArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Post {
   @Id
   @GeneratedValue (strategy = GenerationType.AUTO)
    private Long id;
   @NotBlank
   @NonNull
    private String title;
   @NotBlank
   @NonNull
    private String content;
   @NotBlank
   @NonNull
    private String category;
    @Column(name="list",columnDefinition = "text[]")
    @NonNull
 private  List<String> tags;
    @CreationTimestamp
    @Column(updatable = false)
 private   LocalDateTime createdAt;
    @UpdateTimestamp
   private  LocalDateTime updatedAt;

}
