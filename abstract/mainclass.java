abstract class animal{
    String name;
    abstract void makesound();
    animal(String name){
        this.name=name;
        System.out.println("animal make sound");
    }
}
class cat extends  animal{
    cat(String name){
        super(name);
    }
    @Override
    void makesound(){
        System.out.println("meow...");

    }
}
class dog extends  animal{
    dog(String name){
        super(name);
    }
    @Override
    void makesound(){
        System.out.println("Dog...");
    }
}
class mainclass{
    public static void main (String[] args){
        dog d1=new dog("Abi");
        System.out.println(d1.name);
        d1.makesound();
        cat c1 =new cat("Nisha");
        System.out.println(c1.name);
        c1.makesound();
    }
}