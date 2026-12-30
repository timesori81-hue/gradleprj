package com.human.controller;

import com.human.Util.ScannerUtil;
import com.human.dto.StudentDto;
import com.human.service.StudentService;

public class StudentController {
    // 초기화하지 않으면 기본값은 null
    StudentService studentService = new StudentService();
    public  void  runLogin(){
        // 사용자로부터 학번과 이름을 입력받아 변수에 저장
        String studentNo = ScannerUtil.getString("학번 > ");
        String studentName = ScannerUtil.getString("이름 > ");

        // 로그인 메서드 호출
        StudentDto loginUser = studentService.login(studentNo, studentName);

    }
}
