public class Main {
    public static void main(String[] args) {

        Student sv1 = new Student(
                "Nguyen",
                "Van",
                "A",
                new BirthDate(10, 5, 2003),
                new double[]{8.5, 7.5, 9.0}
        );

        Student sv2 = new Student(
                "Tran",
                "Thi",
                "B",
                new BirthDate(20, 8, 2002),
                new double[]{7.0, 8.0, 8.5}
        );

        Student sv3 = new Student(
                "Le",
                "Hoang",
                "C",
                new BirthDate(1, 1, 2004),
                new double[]{9.0, 9.5, 8.5}
        );

        System.out.println(sv1.toJson());
        System.out.println(sv2.toJson());
        System.out.println(sv3.toJson());
    }
}
