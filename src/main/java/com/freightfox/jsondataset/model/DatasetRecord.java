package com.freightfox.jsondataset.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
        name = "dataset_records",
        uniqueConstraints = @UniqueConstraint(columnNames = {"datasetName", "recordId"})
)
public class DatasetRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String datasetName;

    @Column(nullable = false)
    private Integer recordId;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String jsonData;

}
