package com.kivilev;

import com.kivilev.utils.StudentClassLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MyClass2Test {

    private static final String CLASS_NAME = "com.kivilev.MyClass2";
    private Object studentInstance;

    @BeforeEach
    void setUp() {
        studentInstance = StudentClassLoader.newInstance(CLASS_NAME);
    }

    @Test
    @DisplayName("method1: должен вернуть корректную строку")
    void method1ShouldReturnCertainString() {
        String result = (String) StudentClassLoader.invoke(
                studentInstance, "method1"
        );

        assertEquals("method1 student", result,
                "method1 должен возвращать строку: \"method1 student\"");
    }

    @Test
    @DisplayName("method2: должен вернуть корректную строку")
    void method2ShouldReturnCertainString() {
        String result = (String) StudentClassLoader.invoke(
                studentInstance, "method2"
        );

        assertEquals("method2 student", result,
                "method2 должен возвращать строку: \"method2 student\"");
    }

    @Test
    @DisplayName("method3: должен вернуть корректную строку")
    void method3ShouldReturnCertainString() {
        String result = (String) StudentClassLoader.invoke(
                studentInstance, "method3"
        );

        assertEquals("method3 student", result,
                "method3 должен возвращать строку: \"method3 student\"");
    }
}