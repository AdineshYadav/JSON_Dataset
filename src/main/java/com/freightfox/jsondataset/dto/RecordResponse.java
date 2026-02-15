package com.freightfox.jsondataset.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecordResponse {
    private String message;
    private String dataset;
    private Long recordId;
}

