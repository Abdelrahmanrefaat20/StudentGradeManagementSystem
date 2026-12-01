
void main() {

    Scanner input = new Scanner(System.in);
    String[] students = new String[5];
    int[][] grades = new int[5][3];

    String[] subjects = {
            "Math", "English", "Java"
    };
    for (int i = 0; i < students.length; i++) {
        System.out.println("Enter student name: ");
        students[i] = input.nextLine();
        for (int j = 0; j < subjects.length; j++) {
            System.out.println("Enter grade of subject " + subjects[j] + ": ");
            int grade = input.nextInt();
            while (grade < 0 || grade > 100) {

                System.out.println("Invalid grade of subject " + subjects[j] + ".");
                System.out.println("Enter grade again: ");

                grade = input.nextInt();
            }

            grades[i][j] = grade;
        }
        input.nextLine();
    }


    int options;

    do {
        System.out.println("-----------------------------------");
        System.out.println("Student Grade Management System");
        System.out.println("1. Show All Students names");
        System.out.println("2. Show All Students grades");
        System.out.println("3. Search Student by name");
        System.out.println("4. Count Passed Students");
        System.out.println("5. Display average for each subject.");
        System.out.println("6. Display highest grade in each subject.");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");

        options = input.nextInt();
        input.nextLine();
        switch (options) {
            case 1:
                showStudents(students);

                break;
            case 2:
                showAllGrades(grades, subjects, students);
                break;
            case 3:
                System.out.println("Enter student name: ");
                String searchName = input.nextLine();
                searchStudent(searchName, students, subjects, grades);

                break;
            case 4:
                countPassedStudents(students,subjects,grades);
                break;
            case 5:
                averageForEachSubject(grades,subjects);
                break;
            case 6:
                highestGrade(grades,subjects);
                break;

            case 0:
                System.out.println("Goodbye!");
                break;

            default:
                System.out.println("Invalid choice.");
        }

    } while (options != 0);


}
public static void showStudents(String[] students) {
    System.out.println("\n===== STUDENT NAMES =====");

    for (int i = 0; i < students.length; i++) {
        System.out.println((i + 1) + ". " + students[i]);
    }
}
public  static void  showAllGrades(int[][] grades , String[] subjects ,  String[] students) {
    for (int i = 0; i < students.length; i++) {
        System.out.println("Student : " + students[i]);
        for (int j = 0; j < subjects.length; j++) {
            System.out.println(
                    subjects[j] + ": " + grades[i][j]
                            + " (" + getLetterGrade(grades[i][j]) + ")"

            );
        }
    }
}

public static void searchStudent(String searchName, String[] students ,String[] subjects ,int[][] grades) {
    boolean found = false;
    for (int i = 0; i < students.length; i++) {
        if (searchName.equalsIgnoreCase(students[i])) {
            found = true;
            System.out.println("Student " + students[i] + " found!");
            for (int j = 0; j < grades[i].length; j++) {
                System.out.println(
                        subjects[j] + ": " + grades[i][j]
                                + " (" + getLetterGrade(grades[i][j]) + ")"

                );
            }
            break;

        }

    }
    if (!found) {
        System.out.println("Student " + searchName + " not found!");
    }
}

public static void countPassedStudents(   String[] students,String[] subjects, int[][] grades){
    int count = 0;
    for (int i = 0; i < students.length; i++) {
        boolean passed = true;
        for (int j = 0; j < subjects.length; j++) {
            if (grades[i][j] < 50) {
                passed = false;
                break;
            }
        }
        if (passed) {
            count++;
        }
    }

    System.out.println("Number of passed students: " + count);
    System.out.println("Number of failed students: " + (students.length - count));
}

public static String getLetterGrade(int grade) {

    if (grade >= 85) {
        return "A";
    } else if (grade >= 75) {
        return "B";
    } else if (grade >= 65) {
        return "C";
    } else if (grade >= 50) {
        return "D";
    } else {
        return "F";
    }
}
public static void  averageForEachSubject(int[][] grades, String [] subject) {
    for (int i = 0; i < subject.length; i++) {
        int sum = 0;
        for (int j = 0; j < grades.length; j++) {
            sum += grades[j][i];
        }
        double average = (double) sum / grades.length;

        System.out.println(
                "Average of subject " + subject[i] + ": " + average
        );
    }

}
public static void highestGrade(int[][] grades, String[] subjects) {
    for (int i = 0; i < subjects.length; i++) {
        int highest = grades[0][i];
        for (int j = 0; j < grades.length; j++) {   // grades.length = number of students
            if (grades[j][i] > highest) {
                highest = grades[j][i];
            }
        }
        System.out.println("Highest grade of subject " + subjects[i] + ": " + highest);
    }
}

