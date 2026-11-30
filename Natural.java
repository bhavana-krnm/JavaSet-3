import java.util.Scanner;

class Natural{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num:");
        int n=sc.nextInt();
        int i=1;
        do{
            System.out.print(i+" ");
            i++;
        }while(i<=n);
    }
}