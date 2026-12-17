class ConstructorExample {

    String name;
    int age;

    ConstructorExample(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }

    public static void main(String[] args) {

        ConstructorExample s1 =
            new ConstructorExample("Priya", 20);

        ConstructorExample s2 =
            new ConstructorExample("Arun", 21);

        s1.display();
        s2.display();
    }
}
