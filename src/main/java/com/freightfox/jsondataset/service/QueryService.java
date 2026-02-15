package com.freightfox.jsondataset.service;

import com.freightfox.jsondataset.dto.GroupedRecordResponse;
import com.freightfox.jsondataset.dto.SortedRecordResponse;

public interface QueryService {
    GroupedRecordResponse groupBy(String datasetName, String groupBy);
    SortedRecordResponse sortBy(String datasetName, String sortBy, String order);
}
