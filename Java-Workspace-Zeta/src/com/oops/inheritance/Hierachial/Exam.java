package com.oops.inheritance.Hierachial;

public class Exam {
    public static void main(String[] args) {
        QuaterEarly quaterEarly = new QuaterEarly();
        quaterEarly.yearlyExam();
        System.out.println(quaterEarly.quaterEarly());
        HalfEarly halfEarly = new HalfEarly();
        halfEarly.yearlyExam();
    }
}

class FullExam {
    void yearlyExam() {
        System.out.println("Exam is now strict");
    }
}

class HalfEarly extends FullExam {
    void halfYear() {
        System.out.println("This is half-early exam");
    }
}

class QuaterEarly extends FullExam {
    String quaterEarly() {
        return "This is quater-early";
    }
}