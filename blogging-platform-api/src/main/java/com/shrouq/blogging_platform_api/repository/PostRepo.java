package com.shrouq.blogging_platform_api.repository;

import com.shrouq.blogging_platform_api.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PostRepo extends JpaRepository<Post,Long> {
    @Query ("""
    select x from Post x 
    where Lower(x.title) Like lower(concat('%',:term,'%'))
     or
    Lower(x.content) like lower(concat('%',:term,'%')) 
    or 
    Lower(x.category) like lower(concat('%',:term,'%'))
""")
    List<Post> searchPosts(@Param("term")String term);
}
