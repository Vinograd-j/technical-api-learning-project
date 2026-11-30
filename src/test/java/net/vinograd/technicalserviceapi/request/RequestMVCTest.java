package net.vinograd.technicalserviceapi.request;

import net.vinograd.technicalserviceapi.request.api.controller.MaintenanceRequestController;
import net.vinograd.technicalserviceapi.request.dto.general.CreateRequestDTO;
import net.vinograd.technicalserviceapi.request.dto.general.MaintenanceRequestResponse;
import net.vinograd.technicalserviceapi.request.formatter.DateFormatter;
import net.vinograd.technicalserviceapi.request.service.MaintenanceRequestService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@WebMvcTest(MaintenanceRequestController.class)
@Import(DateFormatter.class)
public class RequestMVCTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    MaintenanceRequestService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateNew() throws Exception {
        UUID uuid = UUID.randomUUID();
        CreateRequestDTO createRequestDTO = new CreateRequestDTO(
                uuid,
                new BigDecimal("100")
        );

        MaintenanceRequestResponse response = new MaintenanceRequestResponse(
                uuid,
                Instant.parse("2026-10-20T10:00:00Z"),
                new BigDecimal("100")
        );

        when(service.createNewRequest(any(CreateRequestDTO.class))).thenReturn(response);

        mockMvc.perform(
                post("/api/maintenance-requests")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequestDTO))
        ).andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(uuid.toString()))
                .andExpect(jsonPath("$.estimatedCost").value(100));
    }

    @Test
    void shouldFindAllByFilter() throws Exception {
        mockMvc.perform(
                get("/api/maintenance-requests")
                        .param("status", "OPEN")
                        .param("period", "10-10-2026-11-10-2026")
                        .param("page", "1")

        ).andExpect(status().isOk());

        mockMvc.perform(
                get("/api/maintenance-requests")
                        .param("status", "OPEN")
                        .param("period", "10.10.2026-11-10-2026")
                        .param("page", "1")

        ).andExpect(status().isBadRequest());

        mockMvc.perform(
                get("/api/maintenance-requests")
                        .param("status", "OPEN")
                        .param("period", "10-10-2026-09-10-2026")
                        .param("page", "1")

        ).andExpect(status().isBadRequest());
    }

}