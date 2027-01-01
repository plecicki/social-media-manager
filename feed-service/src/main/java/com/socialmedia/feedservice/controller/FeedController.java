package com.socialmedia.feedservice.controller;

import com.socialmedia.common.event.PostCreatedEvent;
import com.socialmedia.feedservice.service.FeedService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/feed")
@RequiredArgsConstructor
public class FeedController {

    private final FeedService feedService;

    @GetMapping("/{userId}")
    public List<PostCreatedEvent> getFeed(@PathVariable String userId) {
        log.info("Fetching feed for user {}", userId);
        return feedService.getFeed(userId);
    }
}
