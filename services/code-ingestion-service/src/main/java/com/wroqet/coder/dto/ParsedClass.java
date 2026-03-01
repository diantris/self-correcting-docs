package com.wroqet.coder.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ParsedClass {
    private String className;
    private List<String> methods;
    private List<ParsedAttribute> attributes;
}
