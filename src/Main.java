public class Main {
    public static void main(String[] args) {
        Dog dog1 = new Dog("Spot", 10, false);
        Dog dog2 = new Dog("Petunia", 12, true);
        Dog dog3 = new Dog("Lucky", 10, false);

        Dog older1 = Dog.olderDog(dog1, dog2);
        System.out.println(older1 != null ? older1.getName() : "no name");

        Dog older2 = Dog.olderDog(dog1, dog3);
        System.out.println(older2 != null ? older2.getName() : "no name");

        Dog older3 = Dog.olderDog(dog1, null);
        System.out.println(older3 != null ? older3.getName() : "no name");

        System.out.println(dog2 == older1);
        System.out.println(older2 == null);


    }
}
