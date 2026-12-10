package comok.comment.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import comok.comment.entity.Commentv2;

public interface CommentRepositoryv2 extends JpaRepository<Commentv2, Long> {
    @Query(value = """
            select * from comment_v2
            where article_id = :articleId and cast(path as binary) = cast(:path as binary)
            """, nativeQuery = true)
    Optional<Commentv2> findByPath(@Param("articleId") Long articleId, @Param("path") String path);

    @Query(value = """
            select path from comment_v2
            where article_id = :articleId
              and cast(path as binary) like cast(concat(:pathPrefix, '%') as binary)
              and char_length(path) > char_length(:pathPrefix)
            order by cast(path as binary) desc
            limit 1
            """, nativeQuery = true)
    Optional<String> findDescendantsTopPath(
            @Param("articleId") Long articleId,
            @Param("pathPrefix") String pathPrefix
    );

    @Query(
            value = "select comment_v2.comment_id, comment_v2.content, comment_v2.path, comment_v2.article_id, " +
                    "comment_v2.writer_id, comment_v2.deleted, comment_v2.created_at " +
                    "from (" +
                    "   select comment_id from comment_v2 where article_id = :articleId " +
                    "   order by path asc " +
                    "   limit :limit offset :offset " +
                    ") t left join comment_v2 on t.comment_id = comment_v2.comment_id",
            nativeQuery = true
    )
    List<Commentv2> findAll(
            @Param("articleId") Long articleId,
            @Param("offset") Long offset,
            @Param("limit") Long limit
    );

    @Query(
            value = "select count(*) from (" +
                    "   select comment_id from comment_v2 where article_id = :articleId limit :limit " +
                    ") t",
            nativeQuery = true
    )
    Long count(
            @Param("articleId") Long articleId,
            @Param("limit") Long limit
    );

    @Query(
            value = "select comment_v2.comment_id, comment_v2.content, comment_v2.path, comment_v2.article_id, " +
                    "comment_v2.writer_id, comment_v2.deleted, comment_v2.created_at " +
                    "from comment_v2 " +
                    "where article_id = :articleId " +
                    "order by path asc " +
                    "limit :limit",
            nativeQuery = true
    )
    List<Commentv2> findAllInfiniteScroll(
            @Param("articleId") Long articleId,
            @Param("limit") Long limit
    );


    @Query(
            value = "select comment_v2.comment_id, comment_v2.content, comment_v2.path, comment_v2.article_id, " +
                    "comment_v2.writer_id, comment_v2.deleted, comment_v2.created_at " +
                    "from comment_v2 " +
                    "where article_id = :articleId and path > :lastPath " +
                    "order by path asc " +
                    "limit :limit",
            nativeQuery = true
    )
    List<Commentv2> findAllInfiniteScroll(
            @Param("articleId") Long articleId,
            @Param("lastPath") String lastPath,
            @Param("limit") Long limit
    );
}
