package Student;

class Student {
    public String Name;
    public int Age;
    public float Percentage;

    Student() {
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String name) {
        this.Name = name;
    }

    public int getAge() {
        return this.Age;
    }

    public void setAge(int age) {
        this.Age = age;
    }

    public float getPercentage() {
        return this.Percentage;
    }

    public void setPercentage(float percentage) {
        this.Percentage = percentage;
    }

    public String Details() {
        return "Hello %s, Your Age Is %d And Your Percentage Is %.2f".formatted(this.Name, this.Age, this.Percentage);
    }
}

public class StudentPractice {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("Arun");
        s1.setAge(20);
        s1.setPercentage(89.5f);

        System.out.println(s1.Details());
    }
}
