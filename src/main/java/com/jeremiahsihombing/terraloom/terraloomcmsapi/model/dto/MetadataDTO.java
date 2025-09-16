package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MetadataDTO {

    private int page;
    private int perPage;
    private long totalData;
    private long totalPage;

}
