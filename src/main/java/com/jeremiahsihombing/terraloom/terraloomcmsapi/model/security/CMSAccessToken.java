package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.security;

import lombok.*;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CMSAccessToken {
    String token;
    Instant expiredAt;
}
