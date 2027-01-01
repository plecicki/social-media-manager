package com.socialmedia.followservice.controller;

import com.socialmedia.common.event.FollowCreatedEvent;
import com.socialmedia.common.event.FollowRemovedEvent;
import com.socialmedia.followservice.dto.CreateFollowRequestDTO;
import com.socialmedia.followservice.kafka.FollowEventPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@Slf4j
@RestController
@RequestMapping("/follows")
@RequiredArgsConstructor
public class FollowController {

    private final FollowEventPublisher followEventPublisher;

    @PostMapping
    public void follow(@RequestBody CreateFollowRequestDTO request) {
        log.info("Follow request: {} follows {}", request.followerId(), request.followeeId());
        FollowCreatedEvent event = new FollowCreatedEvent(
                request.followerId(),
                request.followeeId(),
                Instant.now()
        );
        followEventPublisher.publish(event);
    }

    @DeleteMapping
    public void unfollow(@RequestBody CreateFollowRequestDTO request) {
        log.info("Unfollow request: {} unfollows {}", request.followerId(), request.followeeId());
        FollowRemovedEvent event = new FollowRemovedEvent(
                request.followerId(),
                request.followeeId(),
                Instant.now()
        );
        followEventPublisher.publish(event);
    }
}
