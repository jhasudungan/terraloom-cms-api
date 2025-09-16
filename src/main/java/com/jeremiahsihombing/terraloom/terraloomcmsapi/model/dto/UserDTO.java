package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.User;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(Include.NON_NULL)
@EqualsAndHashCode(callSuper = true)
public class UserDTO extends BaseDTO {

    private Long id;
    private String username;
    private String email;
    private String displayName;
    private String role;
    private Boolean isActive;

    public UserDTO(User user) {
        super(user.getIsActive(),
                user.getCreatedAt(),
                user.getUpdatedAt(),
                user.getCreatedBy(),
                user.getUpdatedBy());
        this.id = user.getId();
        this.username = user.getUsername();
        this.email = user.getEmail();
        this.displayName = user.getDisplayName();
        this.role = user.getRole();
        this.isActive = user.getIsActive();
    }

}
