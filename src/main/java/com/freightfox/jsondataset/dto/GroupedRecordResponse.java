package com.freightfox.jsondataset.dto;

import lombok.*;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GroupedRecordResponse {
    private Map<String, List<Map<String, Object>>> groupedRecords;
}

