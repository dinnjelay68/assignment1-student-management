public class Main {
    public static void main(String[] args) {
        // 1. Создаем 5 студентов
        Student s1 = new Student("Alice Johnson", "S001", "Computer Science");
        Student s2 = new Student("Bob Smith", "S002", "Mathematics");
        Student s3 = new Student("Charlie Brown", "S003", "Physics");
        Student s4 = new Student("Diana Prince", "S004", "Software Engineering");
        Student s5 = new Student("Evan Wright", "S005", "Data Science");

        // 2. Обновляем GPA и кредиты
        s1.updateGPA(3.8);
        s1.addCredits(45);

        s2.updateGPA(3.2);
        s2.addCredits(30);

        s3.updateGPA(3.9);
        s3.addCredits(60);

        s4.updateGPA(3.5);
        s4.addCredits(50);

        s5.updateGPA(2.9);
        s5.addCredits(20);

        // 3. Выводим студентов через toString()
        System.out.println("=== STUDENTS ===");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        // 4. Создаем курс и добавляем студентов
        Course course = new Course("Object-Oriented Programming", "Dr. Alan Turing", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);

        System.out.println("\n=== COURSE SUMMARY ===");
        System.out.println(course);
        System.out.printf("Course Average GPA: %.2f%n", course.courseAverageGPA());
        System.out.println("Highest Credit Student: " + course.highestCreditStudent());

        // 5. Обработка массива студентов (Часть 2)
        Student[] studentArray = {s1, s2, s3, s4, s5};

        System.out.println("\n=== ARRAY CALCULATIONS ===");
        System.out.println("Top GPA Student: " + getTopStudent(studentArray));
        System.out.println("Honors Students Count: " + countHonors(studentArray));
        System.out.println("Total Credits Earned: " + totalCredits(studentArray));
    }

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) return null;
        Student top = null;
        for (Student s : arr) {
            if (s != null) {
                if (top == null || s.getGpa() > top.getGpa()) {
                    top = s;
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) return 0;
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) return 0;
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }
}
