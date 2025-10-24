package app;

import java.util.List;

public class DemoEmpleados {
    public static void demo() {
        List<Empleado> lista = List.of(
            new EmpleadoPlanta("Ana", 500000, 75000),
            new EmpleadoTemporal("Luis", 160, 2500),
            new EmpleadoPlanta("Mara", 620000, 90000)
        );

        for (Empleado e : lista) {
            System.out.printf("%s cobra: $%.2f%n", e.getNombre(), e.calcularSueldo());
            if (e instanceof EmpleadoPlanta)
                System.out.println("  -> Tipo: Planta");
            else if (e instanceof EmpleadoTemporal)
                System.out.println("  -> Tipo: Temporal");
        }
    }
}
