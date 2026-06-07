package app;

import model.Direccion;
import model.Persona;
import model.Empleado;
import util.DatoInvalidoException;
import util.Validador;
/**Clase principal de sistema llanquihue tour
 * permite crear objetos con los atributos correspondientes demostrando
 * funcionamiento de herencia, composición y encapsulamiento de proyecto.
 */

public class Main {
/**
 Método principal que inicia el programa, crea instancias de direcciones personas y empleados
 * los muestra por consola usando toString()
 * Además se realizan pruebas básicas de los métodos de validación
 * 
 */
    public static void main(String[] args) throws DatoInvalidoException {

        try{
            
        Direccion d1 = new Direccion(
                "Av. Los Volcanes",
                "Llanquihue",
                123,
                "Los Lagos"
        );

        Direccion d2 = new Direccion(
                "Calle Lago Azul",
                "Puerto Varas",
                45,
                "Los Lagos"
        );

        Direccion d3 = new Direccion(
                "Ruta 5 Sur Km",
                "Puerto Montt",
                543,
                "Los Lagos"
        );

        Persona cliente = new Persona(
                "11.111.111-1",
                "Juan Perez",
                987654321,
                d1
        );

        Empleado guia = new Empleado(
                "22.222.222-2",
                "Maria Soto",
                912345678,
                d2,
                "Guia Turistico",
                950000
        );

        Empleado operador = new Empleado(
                "33.333.333-3",
                "Pedro Gonzalez",
                923456789,
                d3,
                "Operador de Tours",
                1100000
        );

        System.out.println("===== CLIENTE =====");
        System.out.println(cliente);

        System.out.println("\n===== GUIA =====");
        System.out.println(guia);

        System.out.println("\n===== OPERADOR =====");
        System.out.println(operador);
        } catch (DatoInvalidoException ex) { 
            System.out.println("Error " + ex.getMessage() );
        }
            
               
 
 

//Este bloque se usa para validar datos, si está correcto devuelve true.

        System.out.println("\n"
                + "\n"
                + "\n"
                + "\n"
                + "=== PRUEBAS DE VALIDACIÓN ===");
    
        System.out.println(
                Validador.validarRut("12.345.678-5")
        );

        System.out.println(
                Validador.validarRut("1234678-9")
        );

        System.out.println(
                Validador.validarTelefono(987653210)
        );

        System.out.println(
                Validador.validarTelefono(1345)
        );

        System.out.println(
                Validador.validarSueldo(80000)
        );

        System.out.println(
                Validador.validarSueldo(-100)
        );
    }

}
