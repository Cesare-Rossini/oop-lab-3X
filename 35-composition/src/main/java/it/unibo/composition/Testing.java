package it.unibo.composition;

public class Testing {

    public static void main(final String[] args) {
        // 1) Creare 3 studenti a piacere
        final Student s1 = new Student(1001, "Mario", "Rossi", "pass123", 2024);
        final Student s2 = new Student(1002, "Luisa", "Bianchi", "pass456", 2024);
        final Student s3 = new Student(1003, "Anna", "Verdi", "pass789", 2025);

        // 2) Creare 2 docenti a piacere
        final Professor p1 = new Professor(
            1,
            "Danilo",
            "Pianini",
            "profPass1",
            new String[] { "Programmazione ad Oggetti", "Sistemi Operativi" }
        );
        final Professor p2 = new Professor(
            2,
            "Mirko",
            "Viroli",
            "profPass2",
            new String[] { "Programmazione ad Oggetti", "Paradigmi di Programmazione" }
        );

        // 3) Creare due aule di esame, una con 100 posti e una con 80 posti
        final ExamRoom room1 = new ExamRoom(100, "Aula Magna", true, true);
        final ExamRoom room2 = new ExamRoom(80, "Aula 2.1", true, false);

        // 4) Creare due esami, uno con nMaxStudents=10, l'altro con nMaxStudents=2
        final Exam exam1 = new Exam(1, 10, "Programmazione ad Oggetti", p1, room1);
        final Exam exam2 = new Exam(2, 2, "Sistemi Operativi", p2, room2);

        // 5) Iscrivere tutti e 3 gli studenti agli esami
        exam1.registerStudent(s1);
        exam1.registerStudent(s2);
        exam1.registerStudent(s3);

        exam2.registerStudent(s1);
        exam2.registerStudent(s2);
        exam2.registerStudent(s3);

        // 6) Stampare in stdout la rappresentazione in stringa dei due esami
        IO.println(exam1.toString());
        IO.println(exam2.toString());
    }
}
