package com.wroqet.coder.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ParsedFile {
    private String fileName;
    private List<String> functions;
    private List<ParsedClass> classes;
}
