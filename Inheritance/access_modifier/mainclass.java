class person{
    public String name;
    protected int age;
    private String ssc;
    String address;
    person(String name,int age,String ssc,String address){
        this.name=name;
        this.age=age;
        this.ssc=ssc;
        this.address=address;
    }
}
class employee extends person{
    employee(String name,int age,String ssc,String address){
        super(name, age, ssc, address);
    }
}
class mainclass{
    public static void main(String[] args) {
        employee e1=new employee("nisha",19,"1234","Neyveli");
        System.out.println(e1.name);
        System.out.println(e1.age);
        System.out.println(e1.address);
        //System.out.println(e1.ssc);
            }
}