package com.ai.test_generator.dto;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TestRequest {

    @NotBlank(message = "Class name is required")
    private String className;

    @NotBlank(message = "Method code is required")
    @Size(max = 10000, message = "Method code is too large")
    private String methodCode;

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getMethodCode() {
        return methodCode;
    }

    public void setMethodCode(String methodCode) {
        this.methodCode = methodCode;
    }
}
