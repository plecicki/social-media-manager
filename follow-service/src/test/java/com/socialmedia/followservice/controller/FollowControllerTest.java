package com.socialmedia.followservice.controller;

import com.socialmedia.common.event.FollowCreatedEvent;
import com.socialmedia.common.event.FollowRemovedEvent;
import com.socialmedia.common.logging.CorrelationIdAutoConfiguration;
import com.socialmedia.followservice.kafka.FollowEventPublisher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FollowController.class)
@ImportAutoConfiguration(CorrelationIdAutoConfiguration.class)
class FollowControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FollowEventPublisher publisher;

    @Test
    void followPublishesCreatedEvent() throws Exception {
        mockMvc.perform(post("/follows")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"followerId\":\"bob\",\"followeeId\":\"alice\"}"))
                .andExpect(status().isOk());

        verify(publisher).publish(any(FollowCreatedEvent.class));
    }

    @Test
    void unfollowPublishesRemovedEvent() throws Exception {
        mockMvc.perform(delete("/follows")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"followerId\":\"bob\",\"followeeId\":\"alice\"}"))
                .andExpect(status().isOk());

        verify(publisher).publish(any(FollowRemovedEvent.class));
    }
}
