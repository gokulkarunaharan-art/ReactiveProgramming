package com.gokul.SpringReactiveProgramming.r2dbcTest;

import com.gokul.SpringReactiveProgramming.model.User;
import com.gokul.SpringReactiveProgramming.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.r2dbc.test.autoconfigure.DataR2dbcTest;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DataR2dbcTest
@RequiredArgsConstructor
public class RepositoryTest {

    @Autowired
    UserRepository userRepository;

    @Test
    public void testSave(){
        User mahshoq = User.builder()
                .firstName("mahshoq")
                .lastName("mohammed")
                .designation("intern")
                .build();

        StepVerifier.create(userRepository.save(mahshoq))
                .assertNext(saved -> {
                    assertThat(saved.getId()).isNotNull();
                    assertThat(saved.getFirstName()).isEqualTo("mahshoq");
                })
                .verifyComplete();
    }

    @Test
    public void testGet(){
        User mahshoq = User.builder()
                .firstName("mahshoq")
                .lastName("mohammed")
                .designation("intern")
                .build();
        userRepository.save(mahshoq).subscribe();
        StepVerifier.create(userRepository.findAll().filter(user -> user.getFirstName().equals("mahshoq")).next())
                .assertNext(user -> {
                    assertThat(user.getId()).isNotNull();
                    assertThat(user.getFirstName()).isEqualTo("mahshoq");
                })
                .verifyComplete();
    }
}
