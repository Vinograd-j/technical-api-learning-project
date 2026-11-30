package net.vinograd.technicalserviceapi;

import net.vinograd.technicalserviceapi.equipment.dto.EquipmentCreationDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;

@SpringBootTest
@AutoConfigureMockMvc
public class FormLoginTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void authorizeAsTechnicianAndCreateEquipment() throws Exception {
        String login = "Egor1";
        String password = "123";

        MvcResult mvcResult = mockMvc.perform(
                formLogin()
                        .user(login)
                        .password(password)
        ).andExpect(authenticated()).andReturn();

        MockHttpSession session = (MockHttpSession) mvcResult.getRequest().getSession(false);
        assert(session != null);

        EquipmentCreationDTO dto = new EquipmentCreationDTO("Qwerty", "091");
        mockMvc.perform(
                post("/management/equipment/new")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto))
                        .session(session)
        ).andExpect(status().isCreated());


        Thread.sleep(150);
        dto.setEquipmentName("Qwerty1");
        dto.setInventoryNumber("as2");

        mockMvc.perform(
                post("/management/equipment/new")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto))
                        .session(session)
        ).andExpect(status().isFound());

    }

}
