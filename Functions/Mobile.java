class Mobile{
    void iphone()
    {
        System.out.println("This is iphone");
        samsung();
    }
    void Oppo()
    {
        System.out.println("this is oppo");
    }
    void samsung()
    {
        System.out.println("this is samsung");
    }
    public static void main(String[] args){
        Mobile nisha=new Mobile();
        Mobile hari=new Mobile();
        hari.iphone();
        nisha.Oppo();
    }
}