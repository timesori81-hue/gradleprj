package com.human.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//롬복 라이브러리 추가
// 롬복 설정
@Data
@AllArgsConstructor // 매개변수 있는 생성자
@NoArgsConstructor // 기본 생성자
public class StudentDto {
    private String studentNo;
    private String studentName;
    private String entranceDate;
}
