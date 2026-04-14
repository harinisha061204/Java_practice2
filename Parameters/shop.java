class shop{
    void chocolate(int money)
    {
        System.out.println(money);
        System.out.println("I get chocolate");
    }
    void Biscut(int money)
    {
        System.out.println(money);
        System.out.println("I get Biscut");
    }
    void Toys(int money)
    {
        System.out.println(money);
        System.out.println("I get toys");
    }
    public static void main (String[] args){
        shop ch =new shop();
        shop Bis=new shop();
        ch.chocolate(60);
        Bis.Biscut(30);
        ch.Toys(100);
    }
}