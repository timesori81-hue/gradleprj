package com.human.dao;

import com.human.dto.StudentDto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
// 하나의 테스트 파일 안에 여러 개의 테스트 메서드를 작성합니다.
// 검증에는 assert 메서드를 사용합니다.
class StudentDaoTest {

    StudentDao dao = new StudentDao();

    @Test
    void login_success() {
        StudentDto dto = new StudentDto("A240002", "이서연", "");
        StudentDto loginUser = dao.login(dto);
        assertNotNull(loginUser);
        System.out.println(loginUser.getStudentName() + "님 환영합니다");
    }

    @Test
    void login_fail() {
        StudentDto dto = new StudentDto("A240001", "이서민", "");
        StudentDto loginuser = dao.login(dto);
        assertNull(loginuser);
    }
    /**
     * 사용자 입력값을 제대로 검증하거나 분리하지 않고 SQL 쿼리에 그대로 합칠 때,
     * 공격자가 악의적인 SQL 구문을 끼워 넣어 데이터베이스를 조작·탈취하는 웹 보안 취약점
     * */
    @Test
    void login_SQL_Injection() {
        StudentDto dto = new StudentDto("A240001", "이서민 ' OR '1'='1", "");
        StudentDto loginUser = dao.login(dto);
        assertNull(loginUser);

    }


    // 테스트 메서드에는 @Test 어노테이션을 붙여야 합니다.
    // 메서드 또는 파일 전체를 실행할 수 있습니다.
    @Test
    void login_PreparedStatement() {
        StudentDto dto = new StudentDto("A240001", "이서연' OR '1'='1", "");
        StudentDto loginUser = dao.login_PreparedStatement(dto);

        // loginUser가 null인지 검증합니다.
        assertNull(loginUser);
    }
    @Test
    void defaultConstructorLeavesFieldsEmpty() {
        StudentDto dto = new StudentDto();
        assertNull(dto.getStudentNo());
        assertNull(dto.getStudentName());
        assertNull(dto.getEntranceDate());
    }

}