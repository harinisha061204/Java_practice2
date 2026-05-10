


interface hrintable{
    void display();
}
interface showable{
    void display();
}
class document implements hrintable,showable{
    @Override
   public void display(){
        System.out.println("Implements");
    }
}
class mainclass{
    public static void main(String[] args) {
        document d1=new document();
        d1.display();
    }
}