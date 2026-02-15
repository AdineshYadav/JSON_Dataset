package com.freightfox.jsondataset.service;

import com.freightfox.jsondataset.dto.RecordRequest;
import com.freightfox.jsondataset.dto.RecordResponse;

public interface DatasetService {
    RecordResponse insertRecord(String datasetName, RecordRequest request);
}
