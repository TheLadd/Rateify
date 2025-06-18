package com.rateify.domain;

import com.rateify.data.UserRepository;
import com.rateify.model.User;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
class UserServiceTest {

    @Autowired
    UserService service;

    @MockBean
    UserRepository repository;

    @Test
    void shouldFindAllUsers() {
        User user = makeUser();
        List<User> users = new ArrayList<>();
        users.add(user);

        Mockito.when(repository.findAll()).thenReturn(users);

        List<User> actual = service.findAll();
        System.out.println(actual);
        assertEquals(users.size(), actual.size());
    }

    @Test
    void shouldFinUserById() {
        User expected = makeUser();

        Mockito.when(repository.findById(1)).thenReturn(expected);

        User actual = service.findById(1);

        assertEquals(expected, actual);
    }

    @Test
    void shouldFindByUserName() {
        User expected = makeUser();

        Mockito.when(repository.findByUserName("abdultest")).thenReturn(expected);

        User actual = service.findByUserName("abdultest");

        assertEquals(expected.getUserId(), actual.getUserId());
        assertEquals(expected.getEmail(), actual.getEmail());
        assertNull(actual.getSpotifyUserId());
    }

    @Test
    void shouldAddValidUser() {
        User user = makeUser();
        user.setUserId(0);
        User mockUser = makeUser();
        Result<User> expected = new Result<>();
        expected.setPayload(mockUser);

        Mockito.when(repository.add(user)).thenReturn(mockUser);

        Result<User> actual = service.add(user);

        assertTrue(actual.isSuccess());
        assertEquals(expected.getPayload(), actual.getPayload());
    }

    @Test
    void shouldNotAddInvalidUserId() {
        User user = makeUser();
        Result<User> expected = new Result<>();
        expected.setPayload(user);

        Mockito.when(repository.add(user)).thenReturn(user);

        Result<User> actual = service.add(user);

        assertFalse(actual.isSuccess());
        assertEquals("userId cannot be set for add operation", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldNotAddInvalidUserName() {
        User user = makeUser();
        user.setUserId(0);
        user.setUsername("");
        Result<User> expected = new Result<>();
        expected.setPayload(user);

        Mockito.when(repository.add(user)).thenReturn(user);

        Result<User> actual = service.add(user);

        assertFalse(actual.isSuccess());
        assertEquals("Username is required.", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldNotAddDuplicatedUsers() {
        User user = makeUser();
        user.setUserId(0);
        User mockUser = makeUser();

        List<User> users = new ArrayList<>();
        users.add(mockUser);

        Mockito.when(repository.findAll()).thenReturn(users);
        Mockito.when(repository.add(user)).thenReturn(mockUser);

        Result<User> actual = service.add(user);

        assertFalse(actual.isSuccess());
        assertEquals("a user account already exists!", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldUpdateValidUser() {
        User user = makeUser();

        Mockito.when(repository.update(user)).thenReturn(true);
        Result<User> actual = service.update(user);
        assertEquals(ResultType.SUCCESS, actual.getResultType());
    }

    @Test
    void shouldNotUpdateInvalidUserId() {
        User user = makeUser();
        user.setUserId(0);

        Mockito.when(repository.update(user)).thenReturn(false);
        Result<User> actual = service.update(user);;
        assertEquals(ResultType.INVALID, actual.getResultType());
        assertEquals("userId must be set for update operation", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldNotUpdateDuplicateUsername() {
        User user = makeUser();

        List<User> users = new ArrayList<>();
        User mockUser = makeUser();
        users.add(mockUser);

        Mockito.when(repository.findAll()).thenReturn(users);
        Mockito.when(repository.update(user)).thenReturn(false);

        Result<User> actual = service.update(user);;
        assertEquals(ResultType.INVALID, actual.getResultType());
//        assertEquals("username is taken", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldNotUpdateUnknownUser() {
        User user = makeUser();
        user.setUserId(5);

        List<User> users = new ArrayList<>();
        User mockUser = makeUser();
        mockUser.setUsername("test");
        users.add(mockUser);

        Mockito.when(repository.findAll()).thenReturn(users);
        Mockito.when(repository.update(user)).thenReturn(false);

        Result<User> actual = service.update(user);;
        assertEquals(ResultType.INVALID, actual.getResultType());
        assertEquals("userId: 5 does not exist!", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldDeleteByUserId() {
        Mockito.when(repository.deleteById(1)).thenReturn(true);
        boolean actual = service.deleteById(1);
        assertTrue(actual);

        Mockito.when(repository.deleteById(5)).thenReturn(false);
        actual = service.deleteById(5);
        assertFalse(actual);
    }

    User makeUser() {
        User user =  new User();
        user.setEmail("test@mail.com");
        user.setPhone("0000-0000-000");
        user.setFirstName("abdul");
        user.setLastName("sadat");
        user.setAdmin(true);
        user.setPasswordHash("abdulsadat");
        user.setUserId(1);
        user.setUsername("abdultest");

        return user;
    }
}