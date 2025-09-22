import java.util.ArrayList;
import java.util.Scanner;

public class ReMal {
    public static void main(String[] args) throws Exception {

        // ============= Variables================
        Scanner sc = new Scanner(System.in);

        System.out.println("********Programa de nomina********");
        ArrayList<Double> EmployesSalarys = new ArrayList<>();
        int EmployersGuerreros = 0;
        int EmployersVIP = 0;

        boolean isMenuOpen = true;
        double salaryTotal = 0;
        int employer = 0;
        /*
         * Mision 1: 🗣️ Pide amablemente (o no tan amablemente) el sueldo de cada
         * empleado.
         */
        while (isMenuOpen) {
            System.out.println("1. Ingresar Sueldo");
            System.out.println("2. Lista de Salarios");
            System.out.println("3. Salir");
            String option = sc.nextLine();
            switch (option) {
                case "1":
                    double salaryEmployer = 0;
                    boolean validInput = false;

                    while (!validInput) {
                        System.out.println("Ingresa el sueldo del empleado");

                        if (sc.hasNextDouble()) {
                            salaryEmployer = sc.nextDouble();
                            sc.nextLine();

                            /*
                             * 💡 Spoiler: Si el sueldo es negativo o cero... no lo aceptes. Devuélvelo al
                             * inframundo y vuelve a preguntar.
                             */
                            if (salaryEmployer <= 0) {
                                System.out.println("El salario debe ser mayor a 0. Intenta de nuevo. \n");
                            } else {
                                validInput = true;
                                EmployesSalarys.add(salaryEmployer);
                                employer++;
                                System.out.printf("Salario del empleado %d agregado exitosamente: $ %.2f \n", employer,
                                        salaryEmployer);
                            }
                        } else {
                            System.out.println("Error: Debes ingresar un número válido. Intenta de nuevo.");
                            sc.nextLine();
                        }
                    }

                    break;
                case "2":
                    System.out.println("=== Lista de Salarios ===");
                    if (EmployesSalarys.isEmpty()) {
                        System.out.println("No hay salarios registrados.");
                    } else {
                        int employesLength = EmployesSalarys.size();
                        for (int i = 0; i < employesLength; i++) {
                            /*
                             * * 💰 Suma todos los sueldos ingresados en una variable double.
                             */
                            /*
                             * 🧮 Si el sueldo está en el rango entre $100 y $300, cuenta ese sueldo como un
                             * guerrero del equilibrio.
                             * 💥 Sí, incluye el $100 y el $300. Los extremos también tienen derechos.
                             * 
                             */
                            if (EmployesSalarys.get(i) >= 100 && EmployesSalarys.get(i) <= 300) {
                                EmployersGuerreros++;
                                System.out.printf("Empleado %d: $%.2f Guerrero del equilibrio. \n", (i + 1),
                                        EmployesSalarys.get(i));
                            }

                            /*
                             * 🚀 Si el sueldo es mayor a $300, márcalo como un sueldo VIP.
                             */
                            if (EmployesSalarys.get(i) > 300) {
                                System.out.printf("Empleado %d: $%.2f sueldo VIP. \n.", (i + 1),
                                        EmployesSalarys.get(i));

                                EmployersVIP++;
                            }
                            /** 💰 Suma todos los sueldos ingresados en una variable double. */
                            salaryTotal += EmployesSalarys.get(i);
                        }
                        /*
                         * * 🎨 Pero al final, imprímelo bonito usando float... así la gerencia no se
                         * asusta con demasiados decimales.
                         * * 🧾 Al final de la jornada, reporta:
                         * 
                         * Cuántos sueldos entraron en el rango de la justicia ($100 - $300).
                         * 
                         * Cuántos sueldos VIP superaron los $300.
                         * 
                         * El total acumulado, convertido a float como quien pone perfume antes de
                         * entregar el informe.
                         */
                        System.out.println("*********************************");
                        System.out.printf("%d Empleados VIP \n", EmployersVIP);
                        System.out.printf("%d guerreros del equilibrio. \n", EmployersGuerreros);
                        System.out.printf("Salario total: %.2f \n", salaryTotal);
                        System.out.println("*********************************");

                    }
                    break;
                case "3":
                    isMenuOpen = false;
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Ingresar opcion valida");
                    break;
            }
        }

        sc.close();

    }
}
