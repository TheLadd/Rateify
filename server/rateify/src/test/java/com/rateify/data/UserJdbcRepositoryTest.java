package com.rateify.data;

import com.rateify.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserJdbcRepositoryTest {

    @Autowired
    UserRepository repository;

    @Autowired
    KnownGoodState knownGoodState;

    @BeforeEach
    void setup() {
        knownGoodState.set();
    }

    @Test
    void shouldFindAll() {
        List<User> users = repository.findAll();
        assertNotNull(users);

        assertTrue(users.size() >= 2 && users.size() <= 10);
    }

    @Test
    void shouldFindUserById() {
        User user = repository.findById(3);
        assertNotNull(user);
        assertEquals("abdul", user.getUsername());
        assertEquals("Sadat", user.getLastName());
    }

    @Test
    void ShouldFindByUserName() {
        User user = repository.findByUserName("abdul");

        assertNotNull(user);
        assertEquals("Abdul", user.getFirstName());
    }

    @Test
    void shouldAddUser() {
        User user = new User();
        user.setAdmin(false);
        user.setEmail("user2test.com");
        user.setPasswordHash("userPassword");
        user.setUsername("test");
        user.setFirstName("test_firstname");

        user = repository.add(user);
        assertEquals(5, user.getUserId());
        assertNull(user.getPhone());
    }

    @Test
    void shouldUpdateUser() {
        User user = repository.findByUserName("abdul");

        user.setEmail("test@mail.com");
        user.setPhone("0000-0000-000");
        assertTrue(repository.update(user));

        assertEquals("test@mail.com", user.getEmail());
    }

    @Test
    void deleteById() {
        User user = new User();
        user.setAdmin(false);
        user.setEmail("user2test.com");
        user.setPasswordHash("userPassword");
        user.setUsername("test2");
        user.setFirstName("test_firstname");

        user = repository.add(user);
        System.out.println(user);
        assertTrue(repository.deleteById(user.getUserId()));
        assertFalse(repository.deleteById(user.getUserId()));
    }
}