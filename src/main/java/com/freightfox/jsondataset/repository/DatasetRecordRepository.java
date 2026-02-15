package com.freightfox.jsondataset.repository;

import com.freightfox.jsondataset.model.DatasetRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DatasetRecordRepository extends JpaRepository<DatasetRecord,Long> {
    List<DatasetRecord> findByDatasetName(String datasetName);
    Optional<DatasetRecord> findByDatasetNameAndRecordId(String datasetName, Integer recordId);

}
