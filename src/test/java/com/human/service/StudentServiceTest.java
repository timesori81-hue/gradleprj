package com.human.service;

import com.human.dto.StudentDto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class StudentServiceTest {
    StudentService studentService = new StudentService();
    @Test
    void login() {
     StudentDto loginUser = studentService.login("A240001","김민준");
     //테스트의 실행 걀과를 예측해서 검증하는 메서드
        assertNotNull(loginUser);
    }
}