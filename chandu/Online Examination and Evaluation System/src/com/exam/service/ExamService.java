package com.exam.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.exam.database.DBConnection;
import com.exam.exception.InvalidAnswerException;
import com.exam.threads.ExamTimer;

public class ExamService {

    Connection con;

    Scanner sc = new Scanner(System.in);

    // Add Question
    public void addQuestion() {

        try {

            con = DBConnection.getConnection();

            System.out.println("Enter Question ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Question:");
            String question = sc.nextLine();

            System.out.println("Enter Option 1:");
            String op1 = sc.nextLine();

            System.out.println("Enter Option 2:");
            String op2 = sc.nextLine();

            System.out.println("Enter Option 3:");
            String op3 = sc.nextLine();

            System.out.println("Enter Option 4:");
            String op4 = sc.nextLine();

            System.out.println("Enter Correct Answer:");
            String answer = sc.nextLine();

            String query =
                    "INSERT INTO questions VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, question);
            ps.setString(3, op1);
            ps.setString(4, op2);
            ps.setString(5, op3);
            ps.setString(6, op4);
            ps.setString(7, answer);

            ps.executeUpdate();

            System.out.println(
                    "Question Added Successfully");

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // View Questions
    public void viewQuestions() {

        try {

            con = DBConnection.getConnection();

            String query = "SELECT * FROM questions";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getInt("question_id"));

                System.out.println(
                        rs.getString("question"));

                System.out.println(
                        "1. "
                        + rs.getString("option1"));

                System.out.println(
                        "2. "
                        + rs.getString("option2"));

                System.out.println(
                        "3. "
                        + rs.getString("option3"));

                System.out.println(
                        "4. "
                        + rs.getString("option4"));

                System.out.println("----------------");
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // Attend Exam
    public void attendExam() {

        try {

            con = DBConnection.getConnection();

            ExamTimer timer = new ExamTimer();

            timer.start();

            String query = "SELECT * FROM questions";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            int marks = 0;

            while(rs.next()) {

                System.out.println(
                        rs.getString("question"));

                System.out.println(
                        "1. "
                        + rs.getString("option1"));

                System.out.println(
                        "2. "
                        + rs.getString("option2"));

                System.out.println(
                        "3. "
                        + rs.getString("option3"));

                System.out.println(
                        "4. "
                        + rs.getString("option4"));

                System.out.println(
                        "Enter Answer:");

                String ans = sc.nextLine();

                if(ans.isEmpty()) {

                    throw new InvalidAnswerException(
                            "Answer Cannot Be Empty");
                }

                if(ans.equalsIgnoreCase(
                        rs.getString("correct_answer"))) {

                    marks += 10;
                }
            }

            System.out.println(
                    "Total Marks: " + marks);

            if(marks >= 40) {

                System.out.println("RESULT: PASS");

            } else {

                System.out.println("RESULT: FAIL");
            }

        } catch (InvalidAnswerException e) {

            System.out.println(e.getMessage());

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}