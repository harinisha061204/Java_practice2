import java.util.Scanner;
class string_school{
    String passorfail(int mark){
        if(mark>50){
            return "pass";
        }
        else{
            return "fail";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score=sc.nextInt();
        string_school c2=new string_school();
        String result =c2.passorfail(score);
        System.out.println(result);
    }
}