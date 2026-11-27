class Person {
    protected String name;
    protected int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void introduce() {
        System.out.println("Halo, saya " + name + ", umur " + age + " tahun.");
    }
}

class Student extends Person {
    protected String studentId;

    Student(String name, int age, String studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    @Override
    void introduce() {
        super.introduce();
        System.out.println("Saya mahasiswa dengan NIM " + studentId + ".");
    }
}

class Teacher extends Person {
    private String subject;

    Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    @Override
    void introduce() {
        super.introduce();
        System.out.println("Saya pengajar mata kuliah " + subject + ".");
    }
}

class ClassLeader extends Student {
    private String className;

    ClassLeader(String name, int age, String studentId, String className) {
        super(name, age, studentId);
        this.className = className;
    }

    @Override
    void introduce() {
        super.introduce();
        System.out.println("Saya ketua kelas " + className + ".");
    }
}

public class Soal{
    public static void main(String[] args) {
        System.out.println("=== KUIS 3: HYBRID INHERITANCE (PERSON) ===\n");

        Person[] people = {
            new Student("Rina", 20, "2024001"),
            new Teacher("Pak Agus", 40, "Pemrograman Berorientasi Objek"),
            new ClassLeader("Dimas", 21, "2024002", "TI-2A")
        };
        for (Person p : people) {
            p.introduce();
            System.out.println();
        }
    }
}
