final class ConstantValues{
    final double p1;
    ConstantValues(double p1){
        this.p1=p1
    }

class mainclass{
    public static void main(String[] args){
        ConstantValues v1=new ConstantValues();
        v1.p1(12.21);

        System.out.println(v1.p1);
    }
}