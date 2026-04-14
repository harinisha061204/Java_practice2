class math{
    void sum(int a,int b)
    {
        System.out.println(a+b);
    }
    void sub(int a,int b)
    {
        System.out.println(a-b);
    }
    void mul(int a,int b)
    {
        System.out.println(a*b);
    }
    void div(int a, int b)
    {
        System.out.println(a/b);
    }
    public static void main(String[] args){
        math hari=new math();
        hari.sum(3,4);
        hari.div(25,5);
        hari.mul(6,9);
        hari.sub(10,8);
    }
}