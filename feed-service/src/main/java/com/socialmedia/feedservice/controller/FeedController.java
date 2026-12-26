package com.socialmedia.feedservice.controller;

import com.socialmedia.common.event.PostCreatedEvent;
import com.socialmedia.feedservice.service.FeedService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/feed")
@RequiredArgsConstructor
public class FeedController {

    private final FeedService feedService;

    @GetMapping("/{userId}")
    public List<PostCreatedEvent> getFeed(@PathVariable String userId) {
        return feedService.getFeed(userId);
    }
}
