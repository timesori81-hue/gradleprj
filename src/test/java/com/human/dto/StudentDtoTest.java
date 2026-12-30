package com.human.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StudentDtoTest {
    @Test
    void studentNoGetterReturnsStudentNumber() {
        StudentDto dto = new StudentDto("A240002", "이서연", "");

        assertEquals("A240002", dto.getStudentNo());
    }
}