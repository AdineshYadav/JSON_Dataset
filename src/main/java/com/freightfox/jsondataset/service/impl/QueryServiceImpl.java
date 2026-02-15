package com.freightfox.jsondataset.service.impl;

import com.freightfox.jsondataset.dto.GroupedRecordResponse;
import com.freightfox.jsondataset.dto.SortedRecordResponse;
import com.freightfox.jsondataset.exception.InvalidQueryParameterException;
import com.freightfox.jsondataset.model.DatasetRecord;
import com.freightfox.jsondataset.repository.DatasetRecordRepository;
import com.freightfox.jsondataset.service.QueryService;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class QueryServiceImpl implements QueryService {

    private final DatasetRecordRepository repository;
    private final ObjectMapper objectMapper;

    public QueryServiceImpl(DatasetRecordRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @Override
    public GroupedRecordResponse groupBy(String datasetName, String groupBy) {
        if(!groupBy.equalsIgnoreCase("department") && !groupBy.equalsIgnoreCase("age")){
            throw new InvalidQueryParameterException(groupBy);
        }
        List<DatasetRecord> records = repository.findByDatasetName(datasetName);

        Map<String, List<Map<String, Object>>> grouped = new HashMap<>();
        for (DatasetRecord record : records) {
            try {
                Map<String, Object> map = objectMapper.readValue(
                        record.getJsonData(),
                        new TypeReference<Map<String, Object>>() {}
                );


                Object key = map.get(groupBy);

                String groupKey = (key == null) ? "null" : key.toString();

                grouped.computeIfAbsent(groupKey, k -> new ArrayList<>()).add(map);

            } catch (Exception e) {
                throw new RuntimeException("Failed to parse record JSON: " + e.getMessage());
            }
        }

        return new GroupedRecordResponse(grouped);
    }

    @Override
    public SortedRecordResponse sortBy(String datasetName, String sortBy, String order) {
        List<DatasetRecord> records = repository.findByDatasetName(datasetName);


        List<Map<String, Object>> parsedRecords = records.stream()
                .map(r -> {
                    try {
                        return objectMapper.readValue(
                                r.getJsonData(),
                                new TypeReference<Map<String, Object>>() {}
                        );
                    } catch (Exception e) {
                        throw new RuntimeException("Failed to parse record JSON: " + e.getMessage());
                    }
                })
                .collect(Collectors.toList());


        Comparator<Map<String, Object>> comparator = Comparator.comparing(
                r -> {
                    Object value = r.get(sortBy);
                    if (!(value instanceof Comparable)) {
                        throw new InvalidQueryParameterException(sortBy);
                    }
                    return (Comparable) value;
                }
        );

        if ("desc".equalsIgnoreCase(order)) {
            comparator = comparator.reversed();
        }

        parsedRecords.sort(comparator);

        return new SortedRecordResponse(parsedRecords);
    }

}
