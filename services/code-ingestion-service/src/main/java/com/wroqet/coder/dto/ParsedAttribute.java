package com.wroqet.coder.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ParsedAttribute {
    private String attributeName;
    private String attributeType;
    private String defaultValue;
}
