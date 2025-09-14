public class Empleado {
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    private static int totalEmpleados = 0;

    private static int generadorId = 1;

    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++;
    }
    public Empleado (String nombre, String puesto) {
        this.id = generadorId++;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 30000;
        totalEmpleados++;
    }

    //Metodos
    public void actualizarSalario(int aumentoFijo) {
        if (aumentoFijo > 0) {
            this.salario += aumentoFijo;
        } else {
            System.out.println("El salario no puede ser menor de 0.");
        }
    }

    public void actualizarSalario(double porcentaje){
        if (porcentaje < 0) {
            System.out.println("El porcentaje no puede ser menor de 0.");
            return;
        }
        this.salario += this.salario * (porcentaje / 100);
    }

    // Getters and Setters
    public int getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getPuesto() {
        return puesto;
    }
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        } else {
            System.out.println("El salario no puede ser menor de 0.");
        }
    }

    // Override
    @Override
    public String toString() {
        return "Empleado{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", puesto='" + puesto + '\'' +
                ", salario=" + salario +
                '}';
    }

    // Metodo static
    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }
}
