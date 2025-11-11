import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            try {
                
                System.out.println("REGISTRO DE EMPLEADO MEDIO TIEMPO: ");
                System.out.print("Ingrese el DNI: ");
                String dni = sc.nextLine();

                System.out.print("Ingrese el nombre: ");
                String nombre = sc.nextLine();

                System.out.print("Ingrese el salario bas: ");
                double salarioBase = sc.nextDouble();

                System.out.print("Ingrese pago por hora: ");
                double pagoPorHora = sc.nextDouble();

                System.out.print("Ingrese horas trabajadas en el mes: ");
                int horasTrabajadasMes = sc.nextInt();


                EmpleadoMedioTiempo empleado = new EmpleadoMedioTiempo(dni, nombre, salarioBase, pagoPorHora,horasTrabajadasMes);

                System.out.println("\nEmpleado registrado exitosamente.");
                System.out.println("DNI: " +empleado.getDni());
                System.out.println("Nombre: " + empleado.getNombre());
                System.out.println("Salario base: "+ empleado.getSalarioBase());
                System.out.println("Pago por hora: " + empleado.getPagoPorHora());
                System.out.println("Horas trabajadas al mes: " +empleado.getHorasTrabajadasMes());

            } catch (InputMismatchException e) {
                System.out.println("Error : Debe ingresar un numero que sea valido.");
                return;
            } finally {
        }

        }
        System.out.println("Total de empleados registrados: " + Empleado.getContadorEmpleados());
    }
}
