package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto;

import lombok.Data;

@Data
public class AccountReportDTO {

    private Long activeAccount;
    private Long inactiveAccount;
    private Long adminAccount;

}
