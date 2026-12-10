# Proyecto TecnoDAW – Gestión de un taller informático

## Objetivo

Desarrollar un programa en Java para gestionar un taller informático. El programa permitirá registrar clientes, técnicos, equipos y reparaciones.

Se trabajará con programación orientada a objetos, herencia, arrays, enumeraciones, fechas y métodos.

---

## 1. Enumeración Estado

Crear un enum llamado `Estado` con los siguientes valores:

- PENDIENTE
- EN_PROCESO
- FINALIZADA
- ENTREGADA

## 2. Clase Persona

Será la clase padre de `Cliente` y `Tecnico`.

Atributos privados:
- DNI (String).
- Nombre (String).
- Dirección (String).
- Teléfono (String).

Métodos:
- Constructor.
- Getters y setters.
- Método para mostrar información.
- Sobrescribir `toString()`.

## 3. Clase Cliente

Hereda de `Persona`.

Atributos privados:
- Número de socio (int o String).
- Fecha de alta (LocalDate).
- Fecha de baja (LocalDate).
- Array de equipos registrados (`Equipo[]`), con capacidad inicial de 10.

Métodos:
- Constructor utilizando `super`.
- Registrar un equipo.
- Buscar un equipo por su identificador.
- Dar de baja un equipo.
- Dar de baja al cliente.
- Comprobar si el cliente está activo.
- Mostrar información del cliente.

## 4. Clase Tecnico

Hereda de `Persona`.

Atributos privados:
- Número de empleado (int).
- Especialidad (String).
- Fecha de contratación (LocalDate).
- Sueldo (double).
- Ocupado (boolean).

Métodos:
- Constructor utilizando `super`.
- Getters y setters necesarios.
- Consultar si está ocupado.
- Cambiar su disponibilidad.
- Mostrar información.
- Sobrescribir el método de información de `Persona` utilizando `@Override`.

## 5. Clase Equipo

Atributos privados:
- ID (String).
- Marca (String).
- Modelo (String).
- Tipo (String).
- Fecha de registro (LocalDate).
- Fecha de baja (LocalDate).
- Array de reparaciones (`Reparacion[]`), con capacidad inicial de 10.

Métodos:
- Constructor.
- Registrar una reparación.
- Buscar una reparación.
- Dar de baja un equipo.
- Comprobar si el equipo está activo.
- Mostrar información.

## 6. Clase Reparacion

Atributos privados:
- Código (String).
- Descripción (String).
- Fecha de entrada (LocalDateTime).
- Fecha de finalización (LocalDateTime).
- Estado (enum Estado).
- Precio (double).
- Técnico asignado (Tecnico).

Métodos:
- Constructor.
- Asignar técnico.
- Cambiar estado.
- Finalizar reparación.
- Entregar reparación.
- Calcular el tiempo transcurrido utilizando `Duration`.
- Mostrar información.

Condiciones:
- No se puede entregar una reparación si no está finalizada.
- No se puede asignar un técnico que esté ocupado.
- El precio no puede ser negativo.
- Al finalizar una reparación se debe guardar la fecha de finalización.
- Cuando termina el trabajo, el técnico debe quedar disponible.

## 7. Clase Taller

Atributos privados:
- Nombre (String).
- CIF (String).
- Dirección (String).
- Fecha de apertura (LocalDate).
- Array de clientes (`Cliente[]`) con capacidad para 100.
- Array de técnicos (`Tecnico[]`) con capacidad para 50.

Métodos:
- Registrar clientes.
- Buscar clientes por DNI.
- Dar de baja clientes.
- Mostrar todos los clientes.
- Registrar técnicos.
- Buscar técnicos por DNI.
- Dar de baja técnicos.
- Mostrar todos los técnicos.
- Registrar equipos a un cliente.
- Buscar equipos.
- Mostrar equipos de un cliente.
- Dar de baja equipos.
- Crear reparaciones.
- Asignar técnicos a reparaciones.
- Finalizar reparaciones.
- Entregar reparaciones.
- Consultar reparaciones pendientes.

## 8. Clase Main

Crear un menú principal con las siguientes opciones:

1. Crear taller.
2. Registrar cliente.
3. Registrar técnico.
4. Registrar equipo.
5. Mostrar clientes.
6. Mostrar técnicos.
7. Consultar equipos de un cliente.
8. Crear reparación.
9. Asignar técnico.
10. Finalizar reparación.
11. Entregar reparación.
12. Consultar reparaciones.
13. Dar de baja cliente.
14. Dar de baja equipo.
15. Salir.

Antes de realizar cualquier operación, comprobar que el taller existe.

## 9. Validaciones

Utilizar expresiones regulares para validar:

- DNI: 8 números y una letra.
- CIF: 8 números y una letra.
- Teléfono: 9 números.
- Código de equipo: EQ seguido de 4 números.
- Código de reparación: RP seguido de 4 números.

Además:
- No permitir DNI duplicados.
- No permitir códigos de equipo duplicados.
- No permitir códigos de reparación duplicados.
- Comprobar que los arrays tienen espacio disponible.
- No operar con clientes o equipos dados de baja.
- Validar que el precio de una reparación no sea negativo.

## 10. Orden recomendado de desarrollo

1. Estado.
2. Persona.
3. Cliente.
4. Tecnico.
5. Equipo.
6. Reparacion.
7. Taller.
8. Main.
9. Pruebas del programa.

---

## IMPORTANTE: arrays

Practicar la búsqueda de posiciones `null`, el registro de objetos, la eliminación de elementos y la ampliación de arrays.

Si el enunciado establece un máximo de elementos, respetar ese límite. Si pide arrays dinámicos, ampliar su tamaño cuando estén llenos, copiando los elementos anteriores al nuevo array.

**No utilizar ArrayList. Trabajar con arrays normales.**