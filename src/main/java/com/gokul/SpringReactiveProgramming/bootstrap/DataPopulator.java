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
        userRepository.saveAll(List.of(User.builder().firstName("gokul").lastName("karunaharan").designation("intern").build(),
                User.builder().firstName("mohammed").lastName("mahshoq").designation("intern").build(),
                User.builder().firstName("ajay").lastName("krishna").designation("student").build(),
                User.builder().firstName("abinesh").lastName("ravichandran").designation("trainee").build(),
                User.builder().firstName("gunal").lastName("kashwath").designation("singleDesignation").build())).subscribe();
    }
}
