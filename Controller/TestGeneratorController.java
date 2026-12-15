package com.ai.test_generator.Controller;



import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.ai.test_generator.Service.TestGeneratorService;
import com.ai.test_generator.dto.TestRequest;
import com.ai.test_generator.dto.TestResponse;


@RestController
@RequestMapping("/api/test-generator")
public class TestGeneratorController {

    private final TestGeneratorService testGeneratorService;

    public TestGeneratorController(
            TestGeneratorService testGeneratorService) {
        this.testGeneratorService = testGeneratorService;
    }

    @PostMapping("/generate")
    public TestResponse generateTestCases(
            @Valid @RequestBody TestRequest request) {

        return testGeneratorService.generateTestCases(request);
    }
}

