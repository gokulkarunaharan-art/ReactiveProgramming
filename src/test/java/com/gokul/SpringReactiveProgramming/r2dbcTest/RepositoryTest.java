package com.gokul.SpringReactiveProgramming.r2dbcTest;


import com.gokul.SpringReactiveProgramming.model.User;
import com.gokul.SpringReactiveProgramming.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.r2dbc.test.autoconfigure.DataR2dbcTest;
import reactor.core.publisher.Mono;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DataR2dbcTest
@RequiredArgsConstructor
public class RepositoryTest {

    @Autowired
    UserRepository userRepository;

    @Test
    public void testSave(){
        User mahshoq = User.builder().id(7).firstName("mahshoq").lastName("mohammed").designation("intern").build();
        userRepository.save(mahshoq).subscribe(user -> System.out.println(user.getFirstName()));
        userRepository.count().subscribe(
                count->assertThat(count).isEqualTo(1)
        );
    }

    @Test
    public void testGet(){
        Mono<User> usersMono = userRepository.findAll().filter(user -> user.getFirstName().equals("mahshoq")).next();
        usersMono.subscribe(user -> assertThat(user.getFirstName()).isEqualTo("mahshoq"));
    }
}
