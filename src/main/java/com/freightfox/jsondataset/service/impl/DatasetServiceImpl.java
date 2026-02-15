package com.freightfox.jsondataset.service.impl;

import com.freightfox.jsondataset.dto.RecordRequest;
import com.freightfox.jsondataset.dto.RecordResponse;
import com.freightfox.jsondataset.exception.DuplicateRecordException;
import com.freightfox.jsondataset.model.DatasetRecord;
import com.freightfox.jsondataset.repository.DatasetRecordRepository;
import com.freightfox.jsondataset.service.DatasetService;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.Optional;

@Service
public class DatasetServiceImpl implements DatasetService {
    private final DatasetRecordRepository repository;
    private final ObjectMapper objectMapper;

    public DatasetServiceImpl(DatasetRecordRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @Override
    public RecordResponse insertRecord(String datasetName, RecordRequest request) {
        Optional<DatasetRecord> existing = repository.findByDatasetNameAndRecordId(datasetName, request.getId());
        if (existing.isPresent()) {
            throw new DuplicateRecordException("Record with id " + request.getId() + " already exists in dataset " + datasetName);
        }

        try {
            String jsonData = objectMapper.writeValueAsString(request);

            DatasetRecord record = DatasetRecord.builder()
                    .datasetName(datasetName)
                    .recordId(request.getId())
                    .jsonData(jsonData)
                    .build();

            DatasetRecord saved = repository.save(record);

            return RecordResponse.builder()
                    .message("Record added successfully")
                    .dataset(datasetName)
                    .recordId(request.getId().longValue())
                    .build();

        } catch (Exception e) {
            throw new RuntimeException("Failed to insert record: " + e.getMessage());
        }
    }


}
