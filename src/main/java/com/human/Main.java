package com.human;

import com.human.controller.StudentController;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================");
        System.out.println("학사 관리 시스템");
        System.out.println("==================");
        StudentController controller = new StudentController();
        while (true) {
            controller.runLogin();
        }
    }
}