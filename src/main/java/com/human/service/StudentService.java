package com.human.service;

import com.human.dao.StudentDao;
import com.human.dto.StudentDto;

public class StudentService {

    private StudentDao studentDao = new StudentDao();

    // 사용자의 학번과 이름을 받아 사용자 객체를 생성하고 반환
    public StudentDto login(String studentNo, String studentName) {
        // 1. 파라미터 검증
        if (studentNo == null || "".equals(studentNo)) {
            System.out.println("학번은 필수 입력값입니다.");
            return null;
        }
        if (studentName == null || "".equals(studentName)) {
            System.out.println("이름은 필수 입력값입니다.");
            return null;
        }

        StudentDto loginUser = studentDao.login_PreparedStatement(
                new StudentDto(studentNo, studentName, "")
        );

        if (loginUser != null) {
            System.out.println(loginUser);
        }
        return loginUser;
    }
}
