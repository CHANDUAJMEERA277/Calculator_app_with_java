package com.exam.main;

import java.util.Scanner;

import com.exam.service.ExamService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ExamService service =
                new ExamService();

        int choice;

        do {

            System.out.println(
                    "\n===== ONLINE EXAMINATION SYSTEM =====");

            System.out.println("1. Add Question");
            System.out.println("2. View Questions");
            System.out.println("3. Attend Exam");
            System.out.println("4. Exit");

            System.out.println("Enter Choice:");

            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    service.addQuestion();
                    break;

                case 2:
                    service.viewQuestions();
                    break;

                case 3:
                    service.attendExam();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 4);

        sc.close();
    }
}