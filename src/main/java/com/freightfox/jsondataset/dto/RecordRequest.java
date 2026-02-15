package com.freightfox.jsondataset.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecordRequest {

    @NotNull
    private Integer id;

    @NotBlank
    private String name;

    @NotNull
    private Integer age;

    @NotBlank
    private String department;

}
