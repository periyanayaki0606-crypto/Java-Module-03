class ClassObject {

    String name = "Priya";
    int age = 20;

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }

    public static void main(String[] args) {

        ClassObject obj = new ClassObject();

        obj.display();
    }
}
