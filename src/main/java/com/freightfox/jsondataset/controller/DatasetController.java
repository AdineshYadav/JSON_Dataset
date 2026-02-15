package com.freightfox.jsondataset.controller;

import com.freightfox.jsondataset.dto.RecordRequest;
import com.freightfox.jsondataset.dto.RecordResponse;
import com.freightfox.jsondataset.service.DatasetService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dataset")
public class DatasetController {

    private final DatasetService datasetService;

    public DatasetController(DatasetService datasetService) {
        this.datasetService = datasetService;
    }

    @PostMapping("/{datasetName}/record")
    public ResponseEntity<RecordResponse> insertRecord(
            @PathVariable String datasetName,
            @Valid @RequestBody RecordRequest request) {

        RecordResponse response = datasetService.insertRecord(datasetName, request);
        return ResponseEntity.ok(response);
    }
}

