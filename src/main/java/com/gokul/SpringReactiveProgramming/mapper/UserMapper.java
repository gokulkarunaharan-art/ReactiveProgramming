package com.gokul.SpringReactiveProgramming.mapper;

import com.gokul.SpringReactiveProgramming.model.User;
import com.gokul.SpringReactiveProgramming.DTO.UserDTO;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDTO toDTO(User user);
    User toModel(UserDTO userDTO);
}
