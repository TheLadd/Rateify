package com.rateify.controller;

import com.rateify.data.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureMockMvc
class UserControllerTest {
    @MockBean
    UserRepository userRepository;

    @Autowired
    MockMvc mvc;

    @Test
    void shouldFindAll() {}

    @Test
    void shouldFindById() {}

    @Test
    void shouldNotFindUnknownById() {}

    @Test
    void shouldAdd() {}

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
}