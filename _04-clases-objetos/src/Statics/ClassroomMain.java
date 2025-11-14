package Statics;

public class ClassroomMain {
    public static void main(String[] args) {
        Classroom student1 = new Classroom("Luciano");
        Classroom student2 = new Classroom("María");
        Classroom student3 = new Classroom("Ignacio");

        System.out.println(student1.showInfo());
        System.out.println(student2.showInfo());
        System.out.println(student3.showInfo());

        Classroom.setSchoollName("Escuela Técnica N° 2");

        System.out.println(student1.showInfo());
        System.out.println(student2.showInfo());
        System.out.println(student3.showInfo());
    }
}
