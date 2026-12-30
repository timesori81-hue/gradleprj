package com.human.dao;

import com.human.Util.ConnectionUtil;
import com.human.dto.StudentDto;

import java.sql.*;

public class StudentDao {

    /**
     * 데이터베이스에 학번과 이름이 일치하는 학생이 있으면 학생 객체를
     * 반환하고, 없으면 null을 반환합니다.
     * @param dto
     * @return dto 인증된 학생객체
     */
    public StudentDto login(StudentDto dto) {
        return login_PreparedStatement(dto);
    }

    /**
     * 데이터베이스에 학번과 이름이 일치하는 학생이 있으면 학생 객체를
     * 반환하고, 없으면 null을 반환합니다.
     * @param dto
     * @return dto 인증된 학생객체
     */
    // 사용자의 입력값은 ?로 작성한 후 나중에 치환
    public StudentDto login_PreparedStatement(StudentDto dto) {
        String sql = """
            SELECT *
            FROM TB_STUDENT
            WHERE STUDENT_NAME = ?
              AND STUDENT_NO = ?
            """;

        System.out.println(sql);

        // try 블록이 끝날 때 자원의 close() 메서드를 자동으로 호출
        try (
                // 데이터 베이스 접근
                Connection con = ConnectionUtil.getConnection();
                // 쿼리 실행 객체를 생성
                PreparedStatement pstmt = con.prepareStatement(sql);
        ) {
            pstmt.setString(1, dto.getStudentName());
            pstmt.setString(2, dto.getStudentNo());

            try (ResultSet rs = pstmt.executeQuery()) {
                // 일치하는 학생이 있는경우
                if (rs.next()) {
                    System.out.println(dto.getStudentName() + "학생 로그인 성공");
                    return new StudentDto(
                            rs.getString(1),
                            rs.getString(2),
                            rs.getString(6)
                    );
                } else {
                    // 일치하는 학생이 없는 경우
                    System.out.println("로그인 실패");
                    return null;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        }
    }