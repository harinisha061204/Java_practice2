class Animal{
    String name;
    int age;
    void makesound(){
        System.out.println("Animals make sounds");
    }
}
class Dog extends Animal{
    String breed;
    @Override
    void makesound(){
        System.out.println("Dog barks");
    }
    void fetch(){
        System.out.println("Dog is fetching");
    }
}
class cat extends Animal{
    String color;
    @Override
    void makesound(){
        System.out.println("cat make sound");
    }
    void climb(){
        System.out.println("Cat is climbing");
    }
}
public class mainclass{
    public static void main (String[] args){
        Dog d1=new Dog();
        d1.name="Nisha";
        d1.age=19;
        d1.breed="bark";
        d1.makesound();
        d1.fetch();
        System.out.println(d1.name);
        cat c1 =new cat();
        c1.name="Abi";
        c1.age=20;
        c1.color="Brown";
        c1.climb();
        c1.makesound();
    }
}