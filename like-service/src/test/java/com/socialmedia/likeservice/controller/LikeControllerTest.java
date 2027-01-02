package com.socialmedia.likeservice.controller;

import com.socialmedia.common.event.LikeCreatedEvent;
import com.socialmedia.common.event.LikeRemovedEvent;
import com.socialmedia.common.logging.CorrelationIdAutoConfiguration;
import com.socialmedia.likeservice.kafka.LikeEventPublisher;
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

@WebMvcTest(LikeController.class)
@ImportAutoConfiguration(CorrelationIdAutoConfiguration.class)
class LikeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LikeEventPublisher publisher;

    @Test
    void likePublishesCreatedEvent() throws Exception {
        mockMvc.perform(post("/likes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"postId\":\"p1\",\"userId\":\"bob\"}"))
                .andExpect(status().isOk());

        verify(publisher).publish(any(LikeCreatedEvent.class));
    }

    @Test
    void unlikePublishesRemovedEvent() throws Exception {
        mockMvc.perform(delete("/likes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"postId\":\"p1\",\"userId\":\"bob\"}"))
                .andExpect(status().isOk());

        verify(publisher).publish(any(LikeRemovedEvent.class));
    }
}
