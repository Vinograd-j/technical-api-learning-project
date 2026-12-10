package net.vinograd.technicalserviceapi.security;

import jakarta.servlet.http.HttpSession;
import net.vinograd.technicalserviceapi.user.dto.CreatedDTO;
import net.vinograd.technicalserviceapi.user.dto.UserCreationDTO;
import net.vinograd.technicalserviceapi.user.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import tools.jackson.databind.ObjectMapper;

import java.util.UUID;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class AuthenticationTests {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    UserService userService;

    @Test
    void registerAndAuthenticate() throws Exception {
        String login = "test";
        String password = "123abc";

        UserCreationDTO userCreationDTO = new UserCreationDTO(login, password);

        ObjectMapper objectMapper = new ObjectMapper();
        String creationRequestJson = objectMapper.writeValueAsString(userCreationDTO);

        // ACCOUNT CREATION
        MvcResult mvcResult = mockMvc.perform(
                post(
                        "/api/user/create"
                ).contentType(MediaType.APPLICATION_JSON)
                        .content(creationRequestJson)
                        .with(csrf())
        ).andExpect(status().isCreated())
         .andReturn();

        String contentAsString = mvcResult.getResponse().getContentAsString();
        CreatedDTO createdDTO = objectMapper.readValue(contentAsString, CreatedDTO.class);

        // AUTHENTICATION
        mvcResult = mockMvc.perform(
                        formLogin("/login")
                                .user(login)
                                .password(password)
                ).andExpect(status().isOk())
                .andReturn();

        HttpSession session = mvcResult.getRequest().getSession(true);

        // TRY TO REACH PUBLIC ENDPOINT
        mockMvc.perform(
                get(
                        "/api/user/{id}", createdDTO.getId()
                ).with(csrf())
        ).andExpect(status().isOk());

        // TRY TO REACH TECHNICIAN ENDPOINT
        mockMvc.perform(
                get(
                        "/management/equipment/{id}", UUID.randomUUID()
                ).with(csrf())
        ).andExpect(status().isFound());
    }
}
