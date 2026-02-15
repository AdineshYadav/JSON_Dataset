package com.freightfox.jsondataset.dto;

import lombok.*;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SortedRecordResponse {
    private List<Map<String, Object>> sortedRecords;
}
