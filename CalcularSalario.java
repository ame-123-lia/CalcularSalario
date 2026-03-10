/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package tareavariables.calcularsalario;
import java.util.Scanner;


public class CalcularSalario {

    public static void main(String[] args) {
       
        Scanner entrada = new Scanner(System.in);

        System.out.print("Por favor, ingrese el valor del pago por cada hora: ");
        double pago = entrada.nextDouble();

        System.out.print("Por favor, ingrese la cantidad de horas trabajadas en la semana: ");
        int horas = entrada.nextInt();

        
        double resultadoFinal = calcularSalario(pago, horas);

        System.out.print("El sueldo total que le corresponde al trabajador es de: ");
        System.out.println(resultadoFinal);

        entrada.close();
    }

    
    public static double calcularSalario(double valorHora, int cantidadHoras) {
        double total = valorHora * cantidadHoras;
        return total;
    }
}