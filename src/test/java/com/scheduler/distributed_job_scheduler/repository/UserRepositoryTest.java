package com.scheduler.distributed_job_scheduler.repository;

import com.scheduler.distributed_job_scheduler.entity.Role;
import com.scheduler.distributed_job_scheduler.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldFindUserByEmailIgnoringCaseAndWhitespace() {
        User user = new User();
        user.setFullName("Phanindra");
        user.setEmail("phanindra@gmail.com");
        user.setPassword("encoded-password");
        user.setRole(Role.USER);
        userRepository.save(user);

        Optional<User> found = userRepository.findByEmail("  PHANINDRA@GMAIL.COM  ");

        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("phanindra@gmail.com");
    }
}
