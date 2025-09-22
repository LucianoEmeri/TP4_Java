public class TestEmpleado {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTION DE EMPLEADOS ===\n");
        
        System.out.println("Creando empleados con constructor completo:");
        Empleado emp1 = new Empleado(100, "Juan Perez", "Desarrollador Senior", 75000.0);
        Empleado emp2 = new Empleado(101, "Maria Gonzalez", "Project Manager", 85000.0);
        
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println("Total empleados: " + Empleado.mostrarTotalEmpleados() + "\n");
        
        System.out.println("Creando empleados con constructor simplificado:");
        Empleado emp3 = new Empleado("Carlos Rodriguez", "Analista Junior");
        Empleado emp4 = new Empleado("Ana Martinez", "Diseniadora UX");
        
        System.out.println(emp3);
        System.out.println(emp4);
        System.out.println("Total empleados: " + Empleado.mostrarTotalEmpleados() + "\n");
        
        System.out.println("=== ACTUALIZACIONES DE SALARIO ===\n");
        
        System.out.println("Aumentando salario de " + emp1.getNombre() + " en 15%");
        System.out.println("Salario antes: $" + String.format("%.2f", emp1.getSalario()));
        emp1.actualizarSalario(15.0);
        System.out.println("Salario despues: $" + String.format("%.2f", emp1.getSalario()));
        System.out.println(emp1 + "\n");
        
        System.out.println("Aumentando salario de " + emp3.getNombre() + " en $5000");
        System.out.println("Salario antes: $" + String.format("%.2f", emp3.getSalario()));
        emp3.actualizarSalario(5000);
        System.out.println("Salario despues: $" + String.format("%.2f", emp3.getSalario()));
        System.out.println(emp3 + "\n");
        
        System.out.println("Aumentando salario de " + emp2.getNombre() + " en 10%");
        emp2.actualizarSalario(10.0);
        
        System.out.println("Aumentando salario de " + emp4.getNombre() + " en $7500");
        emp4.actualizarSalario(7500);
        
        System.out.println("=== INFORMACION FINAL DE EMPLEADOS ===");
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
        System.out.println(emp4);
        
        System.out.println("\nTotal de empleados creados: " + Empleado.mostrarTotalEmpleados());
        
        System.out.println("\n=== DEMOSTRACION DE ENCAPSULAMIENTO ===");
        System.out.println("Cambiando puesto de " + emp4.getNombre() + " usando setter:");
        System.out.println("Puesto anterior: " + emp4.getPuesto());
        emp4.setPuesto("Diseniadora UX Senior");
        System.out.println("Puesto nuevo: " + emp4.getPuesto());
        System.out.println("Empleado actualizado: " + emp4);
        
        System.out.println("\nCreando un empleado adicional:");
        Empleado emp5 = new Empleado("Luis Hernandez", "QA Tester");
        System.out.println(emp5);
        System.out.println("Total empleados final: " + Empleado.mostrarTotalEmpleados());
    }
}