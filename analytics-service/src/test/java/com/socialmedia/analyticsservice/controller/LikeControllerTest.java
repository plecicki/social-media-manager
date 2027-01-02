package com.socialmedia.analyticsservice.controller;

import com.socialmedia.analyticsservice.kafka.LikeStore;
import com.socialmedia.common.logging.CorrelationIdAutoConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LikeController.class)
@ImportAutoConfiguration(CorrelationIdAutoConfiguration.class)
class LikeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LikeStore likeStore;

    @Test
    void getLikeCount() throws Exception {
        when(likeStore.getCount("p1")).thenReturn(5);

        mockMvc.perform(get("/analytics/likes/p1"))
                .andExpect(status().isOk())
                .andExpect(content().string("5"));
    }

    @Test
    void getLikeCountForUnknownPostReturnsZero() throws Exception {
        when(likeStore.getCount("unknown")).thenReturn(0);

        mockMvc.perform(get("/analytics/likes/unknown"))
                .andExpect(status().isOk())
                .andExpect(content().string("0"));
    }
}
