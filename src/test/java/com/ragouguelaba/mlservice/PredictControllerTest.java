package com.ragouguelaba.mlservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class PredictControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void predict_returnsScoreAndLabel() throws Exception {
        String payload = "{"features":[0.1,1.2,-0.3,4.0],"requestId":"t-001"}";

        mvc.perform(post("/api/v1/predict")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.requestId").value("t-001"))
                .andExpect(jsonPath("$.modelName").exists())
                .andExpect(jsonPath("$.score").exists())
                .andExpect(jsonPath("$.label").exists())
                .andExpect(jsonPath("$.timestamp").exists());
    }
}
