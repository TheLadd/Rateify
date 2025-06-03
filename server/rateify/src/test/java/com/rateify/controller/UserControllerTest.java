package com.rateify.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rateify.data.UserRepository;
import com.rateify.domain.Result;
import com.rateify.domain.UserService;
import com.rateify.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class UserControllerTest {
    @MockBean
    UserService userService;

    @Autowired
    MockMvc mvc;

    // TODO: put this in constructor?
    ObjectMapper mapper = new ObjectMapper();

    private List<User> users = List.of(
            new User(1, "owenribera", "p1", "owenribera@gmail.com"),
            new User(2, "tuck", "p2", "cantremember@test.com"),
            new User(3, "abdul", "p3", "abdulsemail@gmail.com")
    );

    @Test
    void shouldFindAll() throws Exception, JsonProcessingException {
        String expectedJson = mapper.writeValueAsString(users);

        when(userService.findAll()).thenReturn(users);

        mvc.perform(get("/api/user"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(expectedJson));
    }

    @Test
    void shouldFindById() throws Exception {
        String expectedJson = mapper.writeValueAsString(users.get(0));

        when(userService.findById(1)).thenReturn(users.get(0));

        mvc.perform(get("/api/user/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(expectedJson));
    }

    @Test
    void shouldNotFindUnknownById() throws Exception {
        when(userService.findById(99)).thenReturn(null);

        mvc.perform(get("/api/user/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldAdd() throws Exception {
        User userWithId = generateNewUser();
        userWithId.setUserId(4);
        String expectedJson = mapper.writeValueAsString(userWithId);

        Result<User> mockResult = new Result<>();
        mockResult.setPayload(userWithId);
        when(userService.add(any())).thenReturn(mockResult);

        User userNoId = generateNewUser();
        mvc.perform(post("/api/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(userNoId)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(expectedJson));
    }

    @Test
    void shouldNotAddNull() {}

    @Test
    void shouldNotAddLongSpotifyId() {}

    @Test
    void shouldNotAddLongUsername() {}

    @Test
    void shouldNotAddMissingUsername() {}

    @Test
    void shouldNotAddLongPassword() {}

    @Test
    void shouldNotAddMissingPassword() {}

    @Test
    void shouldNotAddLongToken() {}

    @Test
    void shouldNotAddLongFirstName() {}

    @Test
    void shouldNotAddLongLastName() {}

    @Test
    void shouldNotAddMissingEmail() {}

    @Test
    void shouldNotAddInvalidEmail() {}

    @Test
    void shouldNotAddLongPhone() {}


    private User generateNewUser() {
        return new User(0, "er1bs", "p4", "ellis@yahoo.com");
    }
}