import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
                // Solicitar el salario bruto
                System.out.print("Ingrese el salario bruto del empleado (Q): ");
                double salarioBruto = scanner.nextDouble();

                // Calcular descuentos
                double descuentoIGSS = salarioBruto * 0.0483;
                double descuentoIRTRA = salarioBruto * 0.01;
                double totalDescuentos = descuentoIGSS + descuentoIRTRA;
                double salarioLiquido = salarioBruto - totalDescuentos;

                // Mostrar resultados
                System.out.println("\n--- Detalle de Descuentos ---");
                System.out.printf("IGSS (4.83%%): Q. %.2f\n", descuentoIGSS);
                System.out.printf("IRTRA (1%%):   Q. %.2f\n", descuentoIRTRA);
                System.out.printf("Total Descuentos: Q. %.2f\n", totalDescuentos);
                System.out.printf("Salario Líquido:  Q. %.2f\n", salarioLiquido);

        } catch (Exception e) {
                System.out.println("Error: Por favor ingrese un valor numérico válido.");
        } finally {
                scanner.close();
        }
    }
}