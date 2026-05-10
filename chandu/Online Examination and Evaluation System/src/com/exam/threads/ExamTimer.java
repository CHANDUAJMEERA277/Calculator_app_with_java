package com.exam.threads;

public class ExamTimer extends Thread {

    @Override
    public void run() {

        try {

            for(int i=10; i>=1; i--) {

                System.out.println(
                        "Exam Ends In: " + i + " seconds");

                Thread.sleep(1000);
            }

            System.out.println("Time Up!");

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}