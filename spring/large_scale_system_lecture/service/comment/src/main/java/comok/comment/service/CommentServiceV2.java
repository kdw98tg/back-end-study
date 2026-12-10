package comok.comment.service;

import org.springframework.stereotype.Service;

import comok.comment.entity.CommentPath;
import comok.comment.entity.Commentv2;
import comok.comment.repository.CommentRepositoryv2;
import comok.comment.request.CommentCreateRequestV2;
import comok.comment.response.CommentPageResponse;
import comok.comment.response.CommentResponse;
import jakarta.transaction.Transactional;
import kuke.board.common.snowflake.Snowflake;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentServiceV2 {

}