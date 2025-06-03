package com.rateify.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rateify.data.UserRepository;
import com.rateify.domain.Result;
import com.rateify.domain.ResultType;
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
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class UserControllerTest {
    @MockBean
    UserService userService;

    @Autowired
    MockMvc mvc;

    private final String userEndpoint = "/api/user";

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

        mvc.perform(get(userEndpoint))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(expectedJson));
    }

    @Test
    void shouldFindById() throws Exception {
        String expectedJson = mapper.writeValueAsString(users.get(0));

        when(userService.findById(1)).thenReturn(users.get(0));

        mvc.perform(get(String.format("%s/1", userEndpoint)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(expectedJson));
    }

    @Test
    void shouldNotFindUnknownById() throws Exception {
        when(userService.findById(99)).thenReturn(null);

        mvc.perform(get(String.format("%s/99", userEndpoint)))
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
        mvc.perform(post(userEndpoint)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(userNoId)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(expectedJson));
    }

    @Test
    void badRequestAdd() throws Exception {
        Result<User> mockResult = new Result<>(ResultType.INVALID);
        mockResult.addMessage(getMockErrorMessage());
        when(userService.add(any())).thenReturn(mockResult);

        User newUser = generateNewUser();
        mvc.perform(post(userEndpoint)
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(newUser)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("[\"" + getMockErrorMessage() + "\"]"));
    }

    @Test
    void shouldUpdate() throws Exception {
        Result<User> mockResult = new Result<>(ResultType.SUCCESS);
        when(userService.update(any())).thenReturn(mockResult);


        mvc.perform(put(String.format("%s/1", userEndpoint))
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(getUserOne())))
                .andExpect(status().isNoContent());
    }

    @Test
    void conflictUpdate() throws Exception {
        mvc.perform(put(String.format("%s/99", userEndpoint))
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(getUserOne())))
                .andExpect(status().isConflict());
    }

    @Test
    void badRequestUpdate() throws Exception {
        Result<User> mockResult = new Result<>(ResultType.INVALID);
        mockResult.addMessage(getMockErrorMessage());
        when(userService.update(any())).thenReturn(mockResult);

        mvc.perform(put(String.format("%s/1", userEndpoint))
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString((getUserOne()))))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("[\"" + getMockErrorMessage() + "\"]"));
    }

    @Test
    void notFoundUpdate() throws Exception {
        Result<User> mockResult = new Result<>(ResultType.NOT_FOUND);
        when(userService.update(any())).thenReturn(mockResult);

        User unknownUser = generateNewUser();
        unknownUser.setUserId(99);
        mvc.perform(put(String.format("%s/99", userEndpoint))
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(unknownUser)))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldDelete() throws Exception {
        when(userService.deleteById(1)).thenReturn(true);
        mvc.perform(delete(String.format("%s/1", userEndpoint)))
                .andExpect(status().isNoContent());
    }

    @Test
    void notFoundDelete() throws Exception {
        when(userService.deleteById(1)).thenReturn(false);
        mvc.perform(delete(String.format("%s/1", userEndpoint)))
                .andExpect(status().isNotFound());
    }


    private User generateNewUser() {
        return new User(0, "er1bs", "p4", "ellis@yahoo.com");
    }

    private User getUserOne() {
        return new User(1, "owenribera", "p1", "owenribera@gmail.com");
    }

    private String getMockErrorMessage() {
        return "mock failure";
    }
}