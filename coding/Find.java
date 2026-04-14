import java.util.Scanner;
class Find {
    void evenorodd(int num){
        if(num%2==0){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int number = sc.nextInt();
        Find f1=new Find();
        f1.evenorodd(number);
    }
}
