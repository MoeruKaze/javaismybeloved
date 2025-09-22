package Lists;

public class Person {
    private String name;
    private  int age;
    private String secondName;

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Person(String name, int age, String secondName) {
        this.name = name;
        this.age = age;
        this.secondName = secondName;
    }
    public Person() {
        name = "Володя";
        age = 12;
        secondName = "Евдокимов";
    }
    public void display(){
        System.out.print(name + ' ');
        System.out.print(secondName + ' ');
        System.out.print(age + "\n");
    }
}
