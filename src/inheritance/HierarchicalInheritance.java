package inheritance;

public class HierarchicalInheritance {
    public static void main(String[] args) {
        Student s = new Student();
        Teacher t = new Teacher();
        Doctor d = new Doctor();

        s.speak();
        s.study();

        t.speak();
        t.teach();

        d.speak();
        d.diagnose();
    }
}


class Person {
    public void speak() {
        System.out.println("Person is speaking...");
    }
}

class Student extends Person {
    public void study() {
        System.out.println("Student is studying...");
    }
}

class Teacher extends Person {
    public void teach() {
        System.out.println("Teacher is teaching...");
    }
}

class Doctor extends Person {
    public void diagnose() {
        System.out.println("Doctor is diagnosing...");
    }
}





