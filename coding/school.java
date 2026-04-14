import java.util.Scanner;
class school{
    void passorfail(int mark){
        if (mark>=50){
            System.out.println("Student is pass");
        }
        else{
            System.out.println("Students are fail");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int score=sc.nextInt();
        school c1=new school();
        c1.passorfail(score);
    }

}