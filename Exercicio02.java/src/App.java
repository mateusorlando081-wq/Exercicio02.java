import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // Mateus Augusto de Mello Orlandi
        // 1252211623445

        System.out.println("Digite as medidas dos lados do triangulo:");

        System.out.print("Lado A: ");
        double ladoA = scanner.nextDouble();

        System.out.print("Lado B: ");
        double ladoB = scanner.nextDouble();

        System.out.print("Lado C: ");
        double ladoC = scanner.nextDouble();

       if((ladoA+ladoB>ladoC) && (ladoA+ladoC>ladoB) && (ladoB+ladoC>ladoA)){
           if(ladoA == ladoB && ladoA == ladoC){
        System.out.println("Triangulo equilatero.");
    }
        else if((ladoA == ladoB) || (ladoA == ladoC) || (ladoB == ladoC)){
        System.out.println("Triangulo isosceles.");
    }
    else{
        System.out.println("Triangulo escaleno.");
    }

          scanner.close();

      }   
    }
}
