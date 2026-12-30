package com.human.Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionUtil {

    // 상수
    static final String URL =
            "jdbc:mysql://localhost:3306/sis?serverTimezone=Asia/Seoul&characterEncoding=UTF-8";
    static final String USER = "USER100";
    static final String PASSWORD = "1234"; // 본인 MySQL 비밀번호로 수정

    // 생성자의 접근제한자를 막아서 생성을 못하도록 처리
    private ConnectionUtil(){}

    // 정적메서드 - 클래스명.메서드명
    // 데이터베이스의 접속 정보
    public static Connection getConnection(){
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("커넥션 생성 실패!!");
            return null;
        }
    }
}
