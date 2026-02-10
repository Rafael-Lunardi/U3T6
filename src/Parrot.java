public class Parrot {
    private String species;
    private String name;
    private int age;




    public Parrot(String s, String n, int a) {
        species = s;
        name = n;
        age = a;
    }


    public String getName() {
        return name;
    }


    public void setName(String newName) {
        name = newName;
    }


    public int getAge() {
        return age;
    }


    public void setAge(int newAge) {
        age = newAge;
    }

    public String info() {
        return "Parrot! Species: " + species + ", Name: " + name + ", Age: " + age;
    }
}
