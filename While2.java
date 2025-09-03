import java.util.Scanner;
  public class While2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int numero;

        System.out.println ("Digite o numero para sair ");
        numero = sc.nextInt();

        while(numero ! = 0);{
            System.out.println("você digitou" + numero);
            System.out.print("Digite 0 para sair");
            numero = sc.nextint();

            
}
System.out.println("programa encerrado");
            sc.close();
    }
    
}
