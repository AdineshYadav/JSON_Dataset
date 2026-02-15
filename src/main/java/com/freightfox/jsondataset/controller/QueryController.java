package com.freightfox.jsondataset.controller;

import com.freightfox.jsondataset.service.QueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dataset")
public class QueryController {

    private final QueryService queryService;

    public QueryController(QueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping("/{datasetName}/query")
    public ResponseEntity<?> queryDataset(
            @PathVariable String datasetName,
            @RequestParam(required = false) String groupBy,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false, defaultValue = "asc") String order) {

        if (groupBy != null) {
            return ResponseEntity.ok(queryService.groupBy(datasetName, groupBy));
        } else if (sortBy != null) {
            return ResponseEntity.ok(queryService.sortBy(datasetName, sortBy, order));
        } else {
            return ResponseEntity.badRequest().body("{\"error\":\"Must provide either groupBy or sortBy parameter\"}");
        }
    }
}

