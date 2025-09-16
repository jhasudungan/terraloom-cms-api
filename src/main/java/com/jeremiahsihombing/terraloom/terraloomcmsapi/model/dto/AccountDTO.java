package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Account;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@EqualsAndHashCode(callSuper = true)
public class AccountDTO extends BaseDTO {

    private Long id;
    private String username;
    private String displayName;
    private String email;
    private String registeredAddress;

    public AccountDTO(Account account) {
        super(account.getIsActive(),
                account.getCreatedAt(),
                account.getUpdatedAt(),
                account.getCreatedBy(),
                account.getUpdatedBy());
        this.id = account.getId();
        this.username = account.getUsername();
        this.email = account.getEmail();
        this.displayName = account.getDisplayName();
        this.registeredAddress = account.getRegisteredAddress();
    }

}
