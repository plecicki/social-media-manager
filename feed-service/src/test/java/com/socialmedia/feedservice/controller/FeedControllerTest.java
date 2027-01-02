package com.socialmedia.feedservice.controller;

import com.socialmedia.common.event.PostCreatedEvent;
import com.socialmedia.common.logging.CorrelationIdAutoConfiguration;
import com.socialmedia.feedservice.service.FeedService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FeedController.class)
@ImportAutoConfiguration(CorrelationIdAutoConfiguration.class)
class FeedControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FeedService feedService;

    @Test
    void getFeedReturnsPosts() throws Exception {
        PostCreatedEvent event = new PostCreatedEvent("p1", "alice", "hello", Instant.now());
        when(feedService.getFeed("bob")).thenReturn(List.of(event));

        mockMvc.perform(get("/feed/bob"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].authorId").value("alice"))
                .andExpect(jsonPath("$[0].content").value("hello"));
    }

    @Test
    void getFeedReturnsEmptyList() throws Exception {
        when(feedService.getFeed("bob")).thenReturn(List.of());

        mockMvc.perform(get("/feed/bob"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }
}
