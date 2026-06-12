import java.util.Scanner;

public class inventario{
    public static void main(String args[])throws Exception{
        try(Scanner s=new Scanner(System.in)){

            int i;
            int k[]=new int [3];

            do{
                System.out.println("Digite sus entradas de productos");
                k[0]=s.nextInt();
            }while(k[0]<1 || k[0]>500);

            do{
                System.out.println("Digite sus salidas de productos");
                k[1]=s.nextInt();
            }while(k[1]<1 || k[1]>k[0]);

            k[2]=k[0]-k[1];

            for(i=0;i<=2;i++){
                System.out.print("\t"+k[i]);
            }

            System.out.println(" ");

            System.out.println("Sus entradas de productos son: "+k[0]);
            System.out.println("Sus salidas de productos son: "+k[1]);
            System.out.println("Sus productos restantes son: "+k[2]);

        } catch(Exception ex){
            System.out.println("ERROR");
        }
    }
}
