public class App {
    public static void main(String[] args) {
        Empleado e1 = new Empleado(101, "Ana López", "Analista", 80000);
        Empleado e2 = new Empleado("Juan Pérez", "Programador");
        Empleado e3 = new Empleado("María Gómez", "Tester");

        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

        System.out.println("Total de empleados: " + Empleado.mostrarTotalEmpleados());
    }
}
