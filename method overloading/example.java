class example{
    void display(){
        System.out.println("Nisha");
    }
    void display(int a , int b){
        System.out.println(a+b);
    }
    public static void main(String[] args){
        example e = new example();
        e.display();
        e.display(2,8);
    }
}