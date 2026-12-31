package com.socialmedia.analyticsservice.controller;

import com.socialmedia.analyticsservice.kafka.LikeStore;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics")
@RequiredArgsConstructor
public class LikeController {

    private final LikeStore likeStore;

    @GetMapping("/likes/{postId}")
    public int getLikeCount(@PathVariable String postId) {
        return likeStore.getCount(postId);
    }
}
