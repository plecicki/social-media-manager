package com.socialmedia.likeservice.controller;

import com.socialmedia.common.event.LikeCreatedEvent;
import com.socialmedia.common.event.LikeRemovedEvent;
import com.socialmedia.likeservice.dto.CreateLikeRequestDTO;
import com.socialmedia.likeservice.kafka.LikeEventPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/likes")
@RequiredArgsConstructor
public class LikeController {

    private final LikeEventPublisher likeEventPublisher;

    @PostMapping
    public void like(@RequestBody CreateLikeRequestDTO request) {
        log.info("Like request: user {} likes post {}", request.userId(), request.postId());
        LikeCreatedEvent event = new LikeCreatedEvent(
                UUID.randomUUID().toString(),
                request.postId(),
                request.userId(),
                Instant.now()
        );
        likeEventPublisher.publish(event);
    }

    @DeleteMapping
    public void unlike(@RequestBody CreateLikeRequestDTO request) {
        log.info("Unlike request: user {} unlikes post {}", request.userId(), request.postId());
        LikeRemovedEvent event = new LikeRemovedEvent(
                UUID.randomUUID().toString(),
                request.postId(),
                request.userId(),
                Instant.now()
        );
        likeEventPublisher.publish(event);
    }
}
