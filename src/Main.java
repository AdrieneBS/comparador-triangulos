import java.util.Locale;
import java.util.Scanner;

public class Main {


    public static double calcularArea(double a, double b, double c) {
        double p = (a + b + c) / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("---  Comparador de Áreas de Triângulos (Com Triângulo Z) ---");


        System.out.println("\nDigite as medidas dos lados do Triângulo X:");
        double x1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double x3 = sc.nextDouble();
        double areaX = calcularArea(x1, x2, x3);


        System.out.println("\nDigite as medidas dos lados do Triângulo Y:");
        double y1 = sc.nextDouble();
        double y2 = sc.nextDouble();
        double y3 = sc.nextDouble();
        double areaY = calcularArea(y1, y2, y3);


        System.out.println("\n Digite as medidas dos lados do Triângulo Z:");
        double z1 = sc.nextDouble();
        double z2 = sc.nextDouble();
        double z3 = sc.nextDouble();
        double areaZ = calcularArea(z1, z2, z3);


        System.out.println("\n --- RESULTADOS ---");
        System.out.printf("Área do Triângulo X: %.4f%n", areaX);
        System.out.printf("Área do Triângulo Y: %.4f%n", areaY);
        System.out.printf("Área do Triângulo Z: %.4f%n", areaZ);


        String maior;
        if (areaX > areaY && areaX > areaZ) {
            maior = "X";
        } else if (areaY > areaZ) {
            maior = "Y";
        } else {
            maior = "Z";
        }

        System.out.println("\n O triângulo com a maior área é o: " + maior + " ");

        sc.close();
    }
}