package com.gokul.SpringReactiveProgramming.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table("USERR")
public class User {
    @Id
    private Integer id;
    private String firstName;
    private String lastName;
    private String designation;
}
