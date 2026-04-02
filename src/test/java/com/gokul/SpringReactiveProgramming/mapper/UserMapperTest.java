package com.gokul.SpringReactiveProgramming.mapper;

import com.gokul.SpringReactiveProgramming.DTO.UserDTO;
import com.gokul.SpringReactiveProgramming.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class UserMapperTest {

    @Autowired
    UserMapperImpl userMapper;

    @Test
    public void toDTO(){
        User testUser = User.builder().id(1).firstName("gopal").lastName("krishnan").designation("plumber").build();
        UserDTO mappedDTO = userMapper.toDTO(testUser);
        assertNotNull(mappedDTO.getFirstName());
        assertThat(mappedDTO.getFirstName()).isEqualTo("gopal");
        assertNotNull(mappedDTO.getLastName());
        assertThat(mappedDTO.getLastName()).isEqualTo("krishnan");
        assertNotNull(mappedDTO.getDesignation());
        assertThat(mappedDTO.getDesignation()).isEqualTo("plumber");
    }

    @Test
    public void toModel(){
        UserDTO testDTO = UserDTO.builder()
                .id(1).firstName("gopal").lastName("krishnan").designation("plumber")
                .build();
        User mappedUser = userMapper.toModel(testDTO);
        assertNotNull(mappedUser.getFirstName());
        assertThat(mappedUser.getFirstName()).isEqualTo("gopal");
        assertNotNull(mappedUser.getLastName());
        assertThat(mappedUser.getLastName()).isEqualTo("krishnan");
        assertNotNull(mappedUser.getDesignation());
        assertThat(mappedUser.getDesignation()).isEqualTo("plumber");
    }

//    @Test
//    public void toModel(){
//        userMapper.toModel();
//    }
}
