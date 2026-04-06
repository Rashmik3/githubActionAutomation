package com.devops.demo;

import com.devops.demo.controller.HealthController;
import com.devops.demo.service.HealthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private HealthController healthController;

    @Autowired
    private HealthService healthService;

    @Test
    void contextLoads() {
        assertThat(healthController).isNotNull();
        assertThat(healthService).isNotNull();
    }

    @Test
    void healthEndpointReturnsUp() throws Exception {
        mockMvc.perform(get("/api/health")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.environment").exists())
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    void infoEndpointReturnsAppDetails() throws Exception {
        mockMvc.perform(get("/api/info")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("devops-demo"))
                .andExpect(jsonPath("$.author").value("Kumari Rashmi"))
                .andExpect(jsonPath("$.version").exists());
    }

    @Test
    void healthServiceReturnsCorrectStatus() {
        var status = healthService.getHealthStatus();
        assertThat(status).containsKey("status");
        assertThat(status.get("status")).isEqualTo("UP");
        assertThat(status).containsKey("timestamp");
    }

    @Test
    void appInfoContainsAllRequiredFields() {
        var info = healthService.getAppInfo();
        assertThat(info).containsKeys("name", "version", "environment", "author");
        assertThat(info.get("author")).isEqualTo("Kumari Rashmi");
    }
}
