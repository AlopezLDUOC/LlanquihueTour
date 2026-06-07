# Llanquihue Tour

## Descripción del proyecto

Este proyecto corresponde al desarrollo de un prototipo orientado a objetos para la agencia de turismo Llanquihue Tour.

El objetivo es representar de forma estructurada a las personas vinculadas a la organización mediante clases relacionadas entre sí, aplicando conceptos fundamentales de Programación Orientada a Objetos como encapsulamiento, herencia, composición, validación de datos y manejo de excepciones.

## Estructura del sistema

El proyecto se encuentra organizado en los siguientes paquetes:

### app
Contiene la clase `Main`, encargada de crear los objetos y ejecutar las pruebas del sistema.

### model
Contiene las clases que representan las entidades del dominio:

- `Persona`
- `Empleado`
- `Direccion`

### util
Contiene clases de apoyo para el sistema:

- `Validador`
- `DatoInvalidoException`

## Relaciones entre clases

### Herencia

La clase `Empleado` hereda de `Persona`, ya que un empleado es un tipo de persona dentro de la agencia.

```java
public class Empleado extends Persona
```

### Composición

La clase `Persona` contiene un objeto de tipo `Direccion`, representando que una persona tiene una dirección asociada.

```java
private Direccion direccion;
```

## Validaciones implementadas

Para asegurar la integridad de los datos se incorporó una clase utilitaria llamada `Validador`, la cual permite verificar:

- Formato de RUT.
- Nombre no vacío.
- Teléfono válido.
- Sueldo mayor a cero.
- Número de dirección válido.

## Manejo de excepciones

El sistema utiliza una excepción personalizada llamada `DatoInvalidoException`, la cual se lanza cuando algún dato no cumple las validaciones establecidas.

Esto permite entregar mensajes de error más claros y específicos para cada situación.

## Ejecución

La clase `Main` crea distintas instancias de personas y empleados, mostrando su información por consola mediante el método `toString()`.

Además, se realizan pruebas de validación para demostrar el funcionamiento del sistema.

## Autor

Alessandro Lopez
