package com.gokul.SpringReactiveProgramming.bootstrap;

import com.gokul.SpringReactiveProgramming.model.User;
import com.gokul.SpringReactiveProgramming.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataPopulator implements CommandLineRunner {
    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        populateUserRepository();

    }

    public void populateUserRepository(){
        userRepository.count().subscribe(count -> {
            if (count == 0) {
                userRepository.saveAll(List.of(
                        User.builder().id(1).firstName("user1").lastName("sample").designation("sample").build(),
                        User.builder().id(2).firstName("user2").lastName("sample").designation("sample").build()
                        )).subscribe();
                System.out.println("element added - count -> "+count);
            }
        });
    }
}
