package app;

public class EmpleadoPlanta extends Empleado {
    private final double sueldoBasico;
    private final double adicional;

    public EmpleadoPlanta(String nombre, double sueldoBasico, double adicional) {
        super(nombre);
        this.sueldoBasico = sueldoBasico;
        this.adicional = adicional;
    }

    @Override
    public double calcularSueldo() {
        return sueldoBasico + adicional;
    }
}
