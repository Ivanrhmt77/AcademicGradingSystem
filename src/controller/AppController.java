package controller;

import java.util.Scanner;

public class AppController {
    private static final int MENU_VIEW_STUDENTS = 1;
    private static final int MENU_VIEW_STUDENT_BY_ID = 2;
    private static final int MENU_VIEW_COURSES = 3;
    private static final int MENU_INPUT_GRADE = 4;
    private static final int MENU_VIEW_STUDENT_GPA = 5;
    private static final int MENU_EXIT = 0;

    private static final int INVALID_CHOICE = -1;

    private Scanner input = new Scanner(System.in);
    private StudentController studentController = new StudentController();
    private CourseController courseController = new CourseController();
    private GradingController gradingController = new GradingController();

    public void run() {
        int action;
        do {
            displayMenu();
            action = getMenuChoice();

            switch (action) {
                case MENU_VIEW_STUDENTS:
                    studentController.displayAllStudents();
                    break;
                case MENU_VIEW_STUDENT_BY_ID:
                    studentController.displayStudentById();
                    break;
                case MENU_VIEW_COURSES:
                    courseController.displayAllCourses();
                    break;
                case MENU_INPUT_GRADE:
                    gradingController.inputGrade();
                    break;
                case MENU_VIEW_STUDENT_GPA:
                    gradingController.displayStudentGPA();
                    break;
                case MENU_EXIT:
                    System.out.println("\nTerima kasih! Program selesai.");
                    break;
                default:
                    System.err.println("\nPilihan tidak valid, coba lagi!");
                    break;
            }

            if (action != MENU_EXIT) {
                pressEnterToContinue();
            }
        } while (action != MENU_EXIT);
    }

    private void displayMenu() {
        System.out.println("\n==========================================");
        System.out.println("|  Sistem Penilaian Akademik (Dosen)     |");
        System.out.println("==========================================");
        System.out.println("| No.\t | Menu\t\t\t\t |");
        System.out.println("------------------------------------------");
        System.out.printf("| %d.\t | Lihat Daftar Mahasiswa\t |\n", MENU_VIEW_STUDENTS);
        System.out.printf("| %d.\t | Cari Mahasiswa\t\t |\n", MENU_VIEW_STUDENT_BY_ID);
        System.out.printf("| %d.\t | Lihat Daftar Matkul\t\t |\n", MENU_VIEW_COURSES);
        System.out.printf("| %d.\t | Input Nilai Mahasiswa\t |\n", MENU_INPUT_GRADE);
        System.out.printf("| %d.\t | Lihat Transkrip/IPK \t\t |\n", MENU_VIEW_STUDENT_GPA);
        System.out.println("------------------------------------------");
        System.out.printf("| %d.\t | Keluar\t\t\t |\n", MENU_EXIT);
        System.out.println("==========================================");
    }

    private int getMenuChoice() {
        System.out.print("Pilihan Menu: ");
        try {
            int choice = input.nextInt();
            input.nextLine();
            return choice;
        } catch (java.util.InputMismatchException e) {
            input.nextLine();
            return INVALID_CHOICE;
        }
    }

    private void pressEnterToContinue() {
        System.out.print("\nTekan Enter untuk kembali ke menu...");
        input.nextLine();
    }
}
