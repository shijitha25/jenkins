import java.util.Scanner;
class shiji
{
    public static void main(String[] args){
        int num,range;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the multiplying number:");
        num = sc.nextInt();
        System.out.println("Enter the range:");
        range = sc.nextInt();
        System.out.println("Multiplicattion of"+ " " + num + " "+ "is");
        for(int i=1;i<=range;i++){
            System.out.println( num + "*" + i + "=" + (num*i));
        }
        sc.close();
    }
}
