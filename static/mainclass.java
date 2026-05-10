class counter{
    static int counter=0;
    int instance=0;
    counter(){
        counter=counter+1;
        instance=instance+1;
    }
    void display(){
        System.out.println("counter"+counter);
        System.out.println("Instance"+instance);
    }

}
 public class mainclass{
    public static void main(String[] args){
        counter c1=new counter();
        c1.display();
        counter c2=new counter();
        c2.display();
    }
}