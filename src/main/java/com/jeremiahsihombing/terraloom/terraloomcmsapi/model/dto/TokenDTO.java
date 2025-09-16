package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.security.CMSAccessToken;
import lombok.*;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TokenDTO {

    private String token;
    private Instant expiredAt;

    public TokenDTO(CMSAccessToken cmsAccessToken) {
        this.token = cmsAccessToken.getToken();
        this.expiredAt = cmsAccessToken.getExpiredAt();
    }
}
