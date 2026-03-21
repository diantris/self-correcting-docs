package com.wroqet.coder.api;

import com.wroqet.coder.dto.ParsedClass;
import com.wroqet.coder.dto.ParsedFile;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/code")
public class Code {

    @GetMapping("/content")
    public Mono<ParsedFile> content(@RequestParam String fileName) {
        log.info("Received request for file content: {}", fileName);
        return Mono.just(new ParsedFile("Example.java",
            List.of("main", "helperFunction"),
            List.of(new ParsedClass("Example", List.of("main", "helperFunction"), List.of()))));
    }

}
