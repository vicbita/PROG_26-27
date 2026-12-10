# Caja de herramientas Java — DAW 1

> Chuleta de métodos y patrones para practicar y adaptar en el examen.  
> Reúne los 20 ejemplos del documento de tu colega y los métodos de DAW Fitness extraídos de tu ZIP.

## Cómo usar esta caja de herramientas

- No hace falta memorizar todos los métodos. Fíjate en el patrón y adapta nombres, atributos y arrays a cada ejercicio.
- Los ejemplos de **VideoDAW** usan arrays con contador en varios casos.
- Los ejemplos de **DAW Fitness** usan arrays de tamaño fijo y comprueban `null` para encontrar huecos.
- Los métodos del documento de tu colega se conservan como ejemplos. Los de DAW Fitness se han extraído de las clases del ZIP.

## Índice

1. [VideoDAW y otros ejemplos del documento de tu colega](#1-videodaw-y-otros-ejemplos-del-documento-de-tu-colega)
2. [DAW Fitness: métodos del proyecto](#2-daw-fitness-métodos-del-proyecto)
3. [Herramientas extra útiles](#3-herramientas-extra-útiles)
4. [Lo que más conviene recordar](#4-lo-que-más-conviene-recordar)

---

# 1. VideoDAW y otros ejemplos del documento de tu colega

Estos son los 20 ejemplos del archivo `metodos.md` que te pasó tu colega. Incluyen bajas, búsquedas, registros, alquileres, devoluciones, arrays y validaciones.

### 1. Dar de baja a un cliente — VideoDaw

```java
public boolean bajaCliente(Cliente cliente) {
    boolean estado = false;

    if (cliente != null) {
        int index = this.buscarClienteDni(cliente);

        if (index != -1) {
            Cliente registrado = this.clientesRegistrados[index];

            if (registrado.getFechaBaja() == null && !registrado.tienePeliculasAlquiladas()) {
                registrado.setFechaBaja(LocalDate.now());
                estado = true;
            }
        }
    }

    return estado;
}
```

### 2. Dar de baja a una película — VideoDaw

```java
public boolean bajaPelicula(Pelicula pelicula) {
    boolean estado = false;

    if (pelicula != null) {
        int index = this.buscarPeliculaCodigo(pelicula);

        if (index != -1) {
            Pelicula registrada = this.peliculasRegistradas[index];

            if (registrada.getFechaBaja() == null && !registrada.isAlquilada()) {
                registrada.setFechaBaja(LocalDate.now());
                estado = true;
            }
        }
    }

    return estado;
}
```

### 3. Buscar por DNI y devolver la posición — VideoDaw

```java
private int buscarClienteDni(Cliente cliente) {
    int index = -1;

    if (cliente != null) {
        for (int i = 0; i < this.contadorClientes; i++) {
            if (this.clientesRegistrados[i].getDni().equalsIgnoreCase(cliente.getDni())) {
                index = i;
                break;
            }
        }
    }

    return index;
}
```

### 4. Buscar por código y devolver la posición — VideoDaw

```java
public int buscarPeliculaCodigo(Pelicula pelicula) {
    int index = -1;

    if (pelicula != null) {
        for (int i = 0; i < this.contadorPeliculas; i++) {
            if (this.peliculasRegistradas[i].getCodigo().equalsIgnoreCase(pelicula.getCodigo())) {
                index = i;
                break;
            }
        }
    }

    return index;
}
```

### 5. Buscar por ISBN y devolver el objeto — Biblioteca

```java
public Libro getLibroByIsbn(String isbn) {
    if (isbn != null && !isbn.isEmpty()) {
        for (int i = 0; i < this.nLibrosActuales; i++) {
            if (this.libros[i].getIsbn().equals(isbn)) {
                return this.libros[i];
            }
        }
    }

    return null;
}
```

### 6. Registrar un objeto sin repetirlo — VideoDaw

```java
public boolean registrarCliente(Cliente cliente) {
    boolean registrado = false;

    if (cliente != null) {
        int index = this.buscarClienteDni(cliente);

        if (index == -1) {
            if (this.contadorClientes == this.clientesRegistrados.length) {
                this.aumentarClientes();
            }

            this.clientesRegistrados[this.contadorClientes] = cliente;
            this.contadorClientes++;
            registrado = true;
        }
    }

    return registrado;
}
```

### 7. Ampliar un array — VideoDaw

```java
private void aumentarClientes() {
    Cliente[] auxiliar = new Cliente[this.clientesRegistrados.length * 2];

    for (int i = 0; i < this.contadorClientes; i++) {
        auxiliar[i] = this.clientesRegistrados[i];
    }

    this.clientesRegistrados = auxiliar;
}
```

### 8. Mostrar los objetos registrados — VideoDaw

```java
public String mostrarClientes() {
    StringBuilder sb = new StringBuilder();

    if (this.contadorClientes > 0) {
        for (int i = 0; i < this.contadorClientes; i++) {
            sb.append(this.clientesRegistrados[i].toString()).append("\n");
        }
    } else {
        sb.append("No hay clientes registrados.");
    }

    return sb.toString();
}
```

### 9. Mostrar grupos con sus miembros — Hermandad

```java
public String mostrarGrupos() {
    StringBuilder sb = new StringBuilder();

    if (this.contadorGrupos > 0) {
        for (int i = 0; i < this.contadorGrupos; i++) {
            Grupo grupo = this.grupos[i];
            sb.append(grupo.toString()).append("\n");
            sb.append(grupo.mostrarMiembros()).append("\n");
        }
    } else {
        sb.append("No hay grupos registrados.");
    }

    return sb.toString();
}
```

### 10. Alquilar una película a un cliente — VideoDaw

```java
public boolean alquilarPelicula(Pelicula pelicula, Cliente cliente) {
    boolean alquilado = false;

    if (pelicula != null && cliente != null) {
        int indexPelicula = this.buscarPeliculaCodigo(pelicula);
        int indexCliente = this.buscarClienteDni(cliente);

        if (indexPelicula != -1 && indexCliente != -1) {
            Pelicula p = this.peliculasRegistradas[indexPelicula];
            Cliente c = this.clientesRegistrados[indexCliente];

            if (!p.isAlquilada() && p.getFechaBaja() == null && c.getFechaBaja() == null) {
                c.alquilarPelicula(p);
                p.setAlquilada(true);
                p.setFechaAlquiler(LocalDateTime.now());
                alquilado = true;
            }
        }
    }

    return alquilado;
}
```

### 11. Añadir la película al array del cliente — Cliente

```java
public void alquilarPelicula(Pelicula pelicula) {
    if (this.numPeliculas == this.peliculasAlquiladas.length) {
        this.aumentarPeliculas();
    }

    this.peliculasAlquiladas[this.numPeliculas] = pelicula;
    this.numPeliculas++;
}
```

### 12. Comprobar si un cliente tiene alquileres pendientes — Cliente

```java
public boolean tienePeliculasAlquiladas() {
    for (int i = 0; i < this.numPeliculas; i++) {
        if (this.peliculasAlquiladas[i].isAlquilada()) {
            return true;
        }
    }

    return false;
}
```

### 13. Devolver una película y comprobar las 48 horas — VideoDaw

```java
public boolean devolverPelicula(Pelicula pelicula, Cliente cliente) {
    boolean devuelta = false;

    if (pelicula != null && cliente != null) {
        int indexPelicula = this.buscarPeliculaCodigo(pelicula);
        int indexCliente = this.buscarClienteDni(cliente);

        if (indexPelicula != -1 && indexCliente != -1) {
            Pelicula p = this.peliculasRegistradas[indexPelicula];
            Cliente c = this.clientesRegistrados[indexCliente];

            if (p.isAlquilada() && p.getFechaAlquiler() != null) {
                if (c.devolverPelicula(p)) {
                    LocalDateTime limite = p.getFechaAlquiler().plusHours(48);

                    if (LocalDateTime.now().isAfter(limite)) {
                        System.out.println("Aviso: se han superado las 48 horas.");
                    }

                    p.setAlquilada(false);
                    p.setFechaAlquiler(null);
                    devuelta = true;
                }
            }
        }
    }

    return devuelta;
}
```

### 14. Eliminar un objeto del array y recolocar los elementos — Cliente

```java
public boolean devolverPelicula(Pelicula pelicula) {
    boolean eliminada = false;

    if (pelicula != null) {
        for (int i = 0; i < this.numPeliculas; i++) {
            if (this.peliculasAlquiladas[i].getCodigo().equals(pelicula.getCodigo())) {
                int ultimaPosicion = this.numPeliculas - 1;

                this.peliculasAlquiladas[i] = this.peliculasAlquiladas[ultimaPosicion];
                this.peliculasAlquiladas[ultimaPosicion] = null;
                this.numPeliculas--;

                eliminada = true;
                break;
            }
        }
    }

    return eliminada;
}
```

### 15. Vaciar un inventario — Grupo

```java
public void vaciarMiembros() {
    for (int i = 0; i < this.contadorMiembros; i++) {
        this.miembros[i] = null;
    }

    this.contadorMiembros = 0;
}
```

### 16. Mostrar datos heredados y propios con super.toString() — Guerrero

```java
@Override
public String toString() {
    StringBuilder sb = new StringBuilder(super.toString());

    sb.append("Fuerza: ").append(this.fuerza).append("\n");
    sb.append("Escudo: ").append(this.escudo ? "Sí" : "No").append("\n");

    return sb.toString();
}
```

### 17. Comprobar un patrón y volver a pedir el dato — MyUtils

```java
public static String comprobarPatronRepetidamente(Scanner sc, String patron, String mensaje) {
    String texto;
    boolean correcto;

    do {
        System.out.println(mensaje);
        texto = sc.nextLine();
        correcto = texto.matches(patron);

        if (!correcto) {
            System.out.println("Formato incorrecto. Vuelve a intentarlo.");
        }
    } while (!correcto);

    return texto;
}
```

### 18. Dar la vuelta a un array — Main2

```java
public static double[] darVueltaDoubleArray(double[] miArray) {
    double[] array = new double[miArray.length];

    for (int i = 0; i < miArray.length; i++) {
        array[i] = miArray[miArray.length - 1 - i];
    }

    return array;
}
```

### 19. Ingresar dinero — CuentaBancaria

```java
public boolean ingresar(double cantidad) {
    boolean resultado = false;

    this.saldo += Math.abs(cantidad);
    this.generarMovimiento(Math.abs(cantidad), Tipo.INGRESO);
    resultado = true;

    return resultado;
}
```

### 20. Retirar dinero — CuentaBancaria

```java
public boolean retirar(double cantidad) {
    boolean resultado = false;

    if (this.saldo - Math.abs(cantidad) >= -50) {
        this.saldo -= Math.abs(cantidad);
        this.generarMovimiento(Math.abs(cantidad), Tipo.RETIRADA);
        resultado = true;
    }

    return resultado;
}
```


---

# 2. DAW Fitness: métodos del proyecto

Los siguientes métodos están extraídos de las clases `Socio`, `Grupo` y `Gimnasio` del ZIP `SimulacroExamen2.0.zip`.

### Socio.darBajaSocio()

Marcar la fecha de baja desde el propio socio.

```java
public boolean darBajaSocio(){
        boolean resultado= false;

        if (this.fechaBaja==null){
            fechaBaja = LocalDate.now();
            resultado = true;
        }
        return resultado;
    }
```

### Socio.estaActivoSocio()

Comprobar si el socio sigue activo.

```java
public boolean estaActivoSocio(){
        boolean resultado= false;
        if (this.fechaBaja==null){
            resultado = true;
        }
        return resultado;
    }
```

### Grupo.registrarSocio()

Añadir un socio al grupo, evitando nulos y duplicados y comprobando que esté activo.

```java
public boolean registrarSocio(Socio socio) {
        boolean resultado = false;

        boolean socioDuplicado = false;
        if (socio != null) {
            for (int i = 0; i < socios.length; i++) { //buscador de duplicados
                if (socios[i] != null) {
                    if (socios[i].getNumSocio().equals(socio.getNumSocio())) {
                        socioDuplicado = true;
                        break;
                    }
                }
            }
        }

        if (socio != null && !socioDuplicado) {
            if (socio.estaActivoSocio() == true) {

                for (int j = 0; j < socios.length; j++) {
                    if (socios[j] == null) {

                        socios[j] = socio;
                        resultado = true;
                        break;
                    }
                }
            }

        }

        return resultado;



//        boolean resultado = false;
//        if (socio != null) {
//            if (socio.estaActivoSocio() == true) {
//                for (int i = 0; i < socios.length; i++) {
//                    if (socios[i] == null) { //posicion vacia
//                        socios[i] = socio;
//                        contadorSocios++;
//                        resultado = true;
//                        break;
//                    }
//                }
//            }
//        }
//        return resultado;
    }
```

### Grupo.buscarSocio()

Buscar un socio dentro del grupo y devolver su posición.

```java
public int buscarSocio ( Socio socio){


            int index = -1;
            if(socio != null) {
                for (int i = 0; i < this.socios.length; i++) {
                    if (socios[i] != null){
                        if (this.socios[i].getNumSocio().equalsIgnoreCase(socio.getNumSocio())) {
                            index = i;
                            break;
                        }
                    }
                }
            }
            return index;
        }
```

### Grupo.eliminarSocioGrupo()

Quitar un socio del grupo desplazando el array.

```java
public boolean eliminarSocioGrupo(Socio socio) {
        boolean resultado = false;

        if (socio != null) {
            int index = -1;
            for (int i = 0; i < socios.length; i++) {
                if (socios[i] != null) {
                    if (socios[i] == socio) {
                        index = i;
                        break;
                    }
                }
            }
            if (index != -1) {
                for (int i = index; i < socios.length - 1; i++) {
                    // [i+1] Porque quiero copiar el elemento que está a la derecha en la posición actual, desplazándolo una posición hacia la izquierda.
                    socios[i] = socios[i + 1];

                }
                socios[socios.length - 1] = null;
                resultado = true;
            }
        }

        return resultado;
    }
```

### Grupo.mostrarSocioGrupo()

Obtener un texto con los socios inscritos en el grupo.

```java
public String mostrarSocioGrupo() {
        String mostrarSocioGrupo = "";

        for (int i = 0; i < socios.length; i++) {
            if (socios[i] != null) {
                mostrarSocioGrupo += socios[i].toString();

            }
        }

        return mostrarSocioGrupo;
    }
```

### Gimnasio.registrarSocio()

Registrar un socio en el gimnasio, evitando duplicados y buscando un hueco libre.

```java
public boolean registrarSocio(Socio socio) {
        boolean resultado = false;

        boolean socioDuplicado = false;
        if (socio != null) {
            for (int i = 0; i < socios.length; i++) { //buscador de duplicados
                if (socios[i] != null) {
                    if (socios[i].getDni().equals(socio.getDni())) {
                        socioDuplicado = true;
                        break;
                    }
                }
            }
        }

        if (socio != null && !socioDuplicado) {
            if (socio.estaActivoSocio() == true) {

                for (int j = 0; j < socios.length; j++) {
                    if (socios[j] == null) {

                        socios[j] = socio;
                        resultado = true;
                        break;
                    }
                }
            }

        }

        return resultado;
    }
```

### Gimnasio.buscarSocio()

Buscar un socio por DNI y devolver su posición.

```java
public int buscarSocio ( Socio socio){


        int index = -1;
        if(socio != null) {
            for (int i = 0; i < this.socios.length; i++) {
                if (socios[i] != null){
                    if (this.socios[i].getDni().equalsIgnoreCase(socio.getDni())) {
                        index = i;
                        break;
                    }
                }
            }
        }
        return index;
    }
```

### Gimnasio.darBajaSocio()

Marcar la baja del socio registrado en el gimnasio.

```java
public boolean darBajaSocio(Socio socio) {
        boolean estado = false;
        if (socio != null) {
            int index = this.buscarSocio(socio);
            if(index != -1) {
                    this.socios[index].setFechaBaja(LocalDate.now());
                    estado = true;
            }
        }
        return estado;
    }
```

### Gimnasio.registrarEntrenador()

Registrar un entrenador sin duplicar el DNI.

```java
public boolean registrarEntrenador(Entrenador entrenador){
        boolean resultado = false;
        boolean entrenadorDuplicado = false;

        if (entrenador != null) {
            for (int i = 0; i < entrenadores.length; i++) { //buscador de duplicados
                if (entrenadores[i] != null) {
                    if (entrenadores[i].getDni().equals(entrenador.getDni())) {
                        entrenadorDuplicado = true;
                        break;
                    }
                }
            }
        }

        if (entrenador != null && !entrenadorDuplicado) {
                for (int j = 0; j < entrenadores.length; j++) {
                    if (entrenadores[j] == null) {

                        entrenadores[j] = entrenador;
                        resultado = true;
                        break;
                    }
                }
        }

        return resultado;

    }
```

### Gimnasio.buscarEntrenador()

Buscar un entrenador y devolver su posición.

```java
public int buscarEntrenador (Entrenador entrenador){


        int index = -1;
        if(entrenador != null) {
            for (int i = 0; i < this.entrenadores.length; i++) {
                if (entrenadores[i] != null){
                    if (this.entrenadores[i].getDni().equalsIgnoreCase(entrenador.getDni())) {
                        index = i;
                        break;
                    }
                }
            }
        }
        return index;
    }
```

### Gimnasio.buscarEntrenadorDni()

Buscar un entrenador directamente por DNI.

```java
public int buscarEntrenadorDni (String dni){

        int index = -1;
        if(entrenadores != null) {
            for (int i = 0; i < this.entrenadores.length; i++) {
                if (entrenadores[i] != null && dni != null) {
                    if (this.entrenadores[i].getDni().equalsIgnoreCase(dni)) {
                        index = i;
                        break;
                    }
                }
            }
        }
        return index;
    }
```

### Gimnasio.buscarEntrenadorCambiandoDniPorObjeto()

Buscar por DNI y devolver el objeto Entrenador o null.

```java
public Entrenador buscarEntrenadorCambiandoDniPorObjeto (String dni){
            for (int i = 0; i < entrenadores.length; i++) {
                if (entrenadores[i] != null && dni != null) {
                    if (entrenadores[i].getDni().equalsIgnoreCase(dni)) {
                        return entrenadores[i];
                    }
                }
            }
            return null;
        }
```

### Gimnasio.buscarSocioCambiandoDniPorObjeto()

Buscar por DNI y devolver el objeto Socio o null.

```java
public Socio buscarSocioCambiandoDniPorObjeto (String dni){
        for (int i = 0; i < socios.length; i++) {
            if (socios[i] != null && dni != null) {
                if (socios[i].getDni().equalsIgnoreCase(dni)) {
                    return socios[i];
                }
            }
        }
        return null;
    }
```

### Gimnasio.buscarGrupoCambiandoNombrePorObjeto()

Buscar por nombre y devolver el objeto Grupo o null.

```java
public Grupo buscarGrupoCambiandoNombrePorObjeto (String nombre){
        for (int i = 0; i < grupos.length; i++) {
            if (grupos[i] != null && nombre != null) {
                if (grupos[i].getNombre().equalsIgnoreCase(nombre)) {
                    return grupos[i];
                }
            }
        }

        return null;
    }
```

### Gimnasio.crearGrupo()

Registrar un grupo evitando nombres duplicados.

```java
public boolean crearGrupo(Grupo grupo){
        boolean resultado = false;
        boolean grupoDuplicado = false;
        if (grupo != null) {
            for (int i = 0; i < grupos.length; i++) { //buscador de duplicados
                if (grupos[i] != null) {
                    if (grupos[i].getNombre().equals(grupo.getNombre())) {
                        grupoDuplicado = true;
                        break;
                    }
                }
            }
        }

        if (grupo != null && !grupoDuplicado) {

                for (int j = 0; j < grupos.length; j++) {
                    if (grupos[j] == null) {

                        grupos[j] = grupo;
                        resultado = true;
                        break;
                    }
                }
        }
        return resultado;
    }
```

### Gimnasio.buscarGrupo()

Buscar un grupo por nombre y devolver su posición.

```java
public int buscarGrupo (Grupo grupo){

        int index = -1;
        if(grupo != null) {
            for (int i = 0; i < this.grupos.length; i++) {
                if (grupos[i] != null){
                    if (this.grupos[i].getNombre().equalsIgnoreCase(grupo.getNombre())) {
                        index = i;
                        break;
                    }
                }
            }
        }
        return index;
    }
```

### Gimnasio.mostrarSociosGimnasio()

Mostrar los socios registrados.

```java
public String mostrarSociosGimnasio() {
        String mostrarSocioGimnasio = "";

        for (int i = 0; i < socios.length; i++) {
            if (socios[i] != null) {
                mostrarSocioGimnasio += socios[i].toString();
            }
        }
        return mostrarSocioGimnasio;
    }
```

### Gimnasio.mostrarEntrenadoresGimnasio()

Mostrar los entrenadores registrados.

```java
public String mostrarEntrenadoresGimnasio() {
        String mostrarEntrenadoresGimnasio = "";

        for (int i = 0; i < entrenadores.length; i++) {
            if (entrenadores[i] != null) {
                mostrarEntrenadoresGimnasio += entrenadores[i].toString();
            }
        }
        return mostrarEntrenadoresGimnasio;

    }
```

### Gimnasio.mostrarGruposGimnasio()

Mostrar los grupos registrados.

```java
public String mostrarGruposGimnasio() {
        String mostrarGruposGimnasio = "";

        for (int i = 0; i < grupos.length; i++) {
            if (grupos[i] != null) {
                mostrarGruposGimnasio += grupos[i].toString();
            }
        }
        return mostrarGruposGimnasio;
    }
```

### Gimnasio.anadirSocioGrupo()

Comprobar que socio y grupo existen y pedir al grupo que añada al socio.

```java
public boolean anadirSocioGrupo(Socio socio, Grupo grupo) {
        boolean resultado = false;

        if (socio != null && grupo != null) {
            if (buscarSocio(socio) != -1 && buscarGrupo(grupo) != -1) { //-1 pq es lo que devuelven metodos.
                grupo.registrarSocio(socio);
                resultado = true;
            }
        }
        return resultado;
    }
```


---


## 2.1. Getters, setters y `toString()` de DAW Fitness

También están estos métodos de las clases del proyecto. Los getters permiten consultar atributos privados, el setter modifica la fecha de baja y `toString()` prepara los datos del objeto en forma de texto.

### Persona.getDni()

```java
public String getDni() {
        return this.dni;
    }
```

### Persona.getNombre()

```java
public String getNombre() {
        return this.nombre;
    }
```

### Persona.getApellido()

```java
public String getApellido() {
        return this.apellido;
    }
```

### Persona.getTelefono()

```java
public String getTelefono() {
        return this.telefono;
    }
```

### Persona.toString()

```java
public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DNI:").append(this.dni).append("\n");
        sb.append("Nombre:").append(this.nombre).append("\n");
        sb.append("Apellido:").append(this.apellido).append("\n");
        sb.append("Telefono:").append(this.telefono).append("\n");
        return sb.toString();
    }
```

### Socio.getNumSocio()

```java
public String getNumSocio() {
        return numSocio;
    }
```

### Socio.getFechaAlta()

```java
public LocalDate getFechaAlta() {
        return fechaAlta;
    }
```

### Socio.getFechaBaja()

```java
public LocalDate getFechaBaja() {
        return fechaBaja;
    }
```

### Socio.setFechaBaja()

```java
public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }
```

### Socio.toString()

```java
public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Numero Socio:").append(this.numSocio).append("\n");
        sb.append("Fecha Alta:").append(this.fechaAlta.format(dtf)).append("\n");
        sb.append("Fecha de Baja: ").append(this.fechaBaja == null ? "Socio activo" : this.fechaBaja.format(dtf)).append("\n");
        return sb.toString();
    }
```

### Entrenador.getNumEmpleado()

```java
public String getNumEmpleado() {
        return numEmpleado;
    }
```

### Entrenador.getEspecialidad()

```java
public Actividad getEspecialidad() {
        return especialidad;
    }
```

### Entrenador.toString()

```java
public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Numero Empleado: ").append(this.numEmpleado).append("\n");
        sb.append("Especialidad: ").append(this.especialidad).append("\n");
        return sb.toString();
    }
```

### Grupo.getNombre()

```java
public String getNombre() {
        return nombre;
    }
```

### Grupo.getActividad()

```java
public Actividad getActividad() {
        return actividad;
    }
```

### Grupo.getEntrenador()

```java
public Entrenador getEntrenador() {
        return entrenador;
    }
```

### Grupo.getSocios()

```java
public Socio[] getSocios() {
        return socios;
    }
```

### Grupo.toString()

```java
public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Actividad: ").append(this.actividad).append("\n");
        sb.append("Entrenador:").append(this.entrenador).append("\n");
        sb.append("Socios inscritos: ").append(mostrarSocioGrupo()).append("\n");
        return sb.toString();
    }
```

---

# 3. Herramientas extra útiles

Son patrones cortos que pueden venir bien si el ejercicio pide algo parecido. No son métodos nuevos que hayamos usado obligatoriamente en DAW Fitness.

## 3.1. Buscar el primer hueco libre de un array

```java
int hueco = -1;

for (int i = 0; i < socios.length; i++) {
    if (socios[i] == null) {
        hueco = i;
        break;
    }
}
```

## 3.2. Comprobar si un texto está vacío

```java
if (texto == null || texto.isEmpty()) {
    // No se ha introducido texto.
}
```

## 3.3. Comprobar si un objeto existe antes de utilizarlo

```java
if (socio != null) {
    gimnasio.darBajaSocio(socio);
} else {
    IO.println("No se ha encontrado el socio.");
}
```

## 3.4. Buscar un objeto y devolverlo directamente

```java
public Socio buscarSocioPorDni(String dni) {
    for (int i = 0; i < socios.length; i++) {
        if (socios[i] != null && dni != null) {
            if (socios[i].getDni().equalsIgnoreCase(dni)) {
                return socios[i];
            }
        }
    }

    return null;
}
```

## 3.5. Recorrer un array y contar los objetos que hay

```java
public int contarSocios() {
    int contador = 0;

    for (int i = 0; i < socios.length; i++) {
        if (socios[i] != null) {
            contador++;
        }
    }

    return contador;
}
```

## 3.6. Vaciar un array completo

```java
public void vaciarSocios() {
    for (int i = 0; i < socios.length; i++) {
        socios[i] = null;
    }
}
```

---

# 4. Lo que más conviene recordar

## Buscar y devolver una posición (`int`)

- Empieza con `index = -1`.
- Recorre el array.
- Comprueba que la posición no sea `null`.
- Si encuentra el elemento, guarda `i` y puede hacer `break`.
- Devuelve `index`.

## Buscar y devolver el objeto

- Recorre el array.
- Si encuentra el elemento, devuelve directamente el objeto.
- Si termina el bucle sin encontrarlo, devuelve `null`.

## Dar de baja no es eliminar

- **Dar de baja:** se cambia la fecha de baja. El objeto sigue dentro del array.
- **Eliminar:** se quita del array. Si se usa desplazamiento, los elementos posteriores ocupan el hueco.

## Registrar en un array fijo sin contador

1. Comprobar que el objeto no sea `null`.
2. Comprobar que no esté duplicado.
3. Recorrer el array buscando una posición `null`.
4. Guardar el objeto en ese hueco.
5. Devolver `true` si se ha podido registrar.

## Registrar en un array con contador

1. Comprobar que no exista ya.
2. Comprobar si el array está lleno.
3. Guardar el objeto en `array[contador]`.
4. Incrementar el contador.

## Eliminar desplazando elementos

Si el elemento está en `index`, se copia cada posición de la derecha una posición hacia la izquierda. Al final se pone `null` en la última posición.

## Relacionar objetos de dos clases

Por ejemplo, para añadir un socio a un grupo:

- Buscar el socio en el gimnasio.
- Buscar el grupo en el gimnasio.
- Si ambos existen, llamar al método del grupo que registra al socio.

## Diferencia entre `null` y `-1`

- `null`: no se ha encontrado un objeto.
- `-1`: no se ha encontrado una posición válida en el array.

## `equals` y `equalsIgnoreCase`

- `equals`: compara textos respetando mayúsculas y minúsculas.
- `equalsIgnoreCase`: compara textos sin distinguir mayúsculas y minúsculas.

## `break`

Se utiliza para salir de un bucle cuando ya se ha encontrado lo que se buscaba o cuando ya se ha realizado la operación.

---

**Consejo:** cuando te pidan un método nuevo, identifica primero qué debe devolver (`boolean`, `int`, un objeto o `String`) y qué array tiene que recorrer. Después adapta uno de estos patrones. No copies un método sin cambiar los nombres y las condiciones que correspondan al ejercicio.

---

# 5. Mini tutorial: cómo relacionar clases y acceder a sus objetos

Esta parte es importante para entender cómo trabajar con varias clases en un mismo ejercicio.

## 5.1. Clase, objeto y array: no son lo mismo

- **Clase:** es el molde. Por ejemplo, `Persona`.
- **Objeto:** es una persona concreta creada a partir de esa clase.
- **Array:** es una variable que guarda varios objetos de una clase.

Ejemplo de las tres ideas:

```java
Persona persona1 = new Persona(...); // Un objeto
Persona[] personas = new Persona[10]; // Un array de objetos
personas[0] = persona1; // Guardamos el objeto en la posición 0
```

La clase `Persona` por sí sola no representa a una persona concreta. Para llamar a un método normal de objeto necesitas una variable que tenga un objeto.

## 5.2. ¿Cuándo escribo `persona.getDni()` y cuándo `personas[i].getDni()`?

Depende de lo que tengas delante:

**Caso A: tienes una variable que guarda un objeto**

```java
Persona persona = new Persona(...);

persona.getDni();
```

Se escribe `persona.getDni()` porque `persona` es un objeto.

**Caso B: tienes un array de objetos**

```java
Persona[] personas = new Persona[10];

for (int i = 0; i < personas.length; i++) {
    if (personas[i] != null) {
        personas[i].getDni();
    }
}
```

Se escribe `personas[i].getDni()` porque `personas` es el array y `personas[i]` es el objeto concreto que hay en esa posición.

**Ojo:** no puedes escribir `personas.getDni()`, porque `personas` es el array completo, no una Persona individual.

Tampoco puedes escribir `Persona.getDni()` si `getDni()` es un método normal (no `static`). En ese caso necesitas un objeto.

## 5.3. ¿Y si quiero acceder a un objeto que está dentro de otra clase?

Imagina que `Gimnasio` tiene este atributo:

```java
private Socio[] socios;
```

El array pertenece al objeto `Gimnasio`. Desde fuera no deberías intentar acceder directamente a `gimnasio.socios` si el atributo es `private`.

Lo normal es llamar a un método público de `Gimnasio` que trabaje con ese array:

```java
gimnasio.buscarSocio(socio);
gimnasio.mostrarSociosGimnasio();
```

Es decir:

- `gimnasio` es el objeto de la clase `Gimnasio`.
- `buscarSocio(...)` es un método de ese objeto.
- Dentro del método, `this.socios` permite acceder al array que pertenece a ese gimnasio.
- Después, para consultar un socio concreto, se utiliza `this.socios[i].getDni()`.

`this` significa que estamos hablando del atributo o método del objeto actual.

## 5.4. ¿Cómo utilizo un método de otra clase?

Si tienes un objeto, puedes llamar a los métodos públicos de su clase usando el punto.

Por ejemplo, si tienes un socio:

```java
Socio socio = ...;

socio.getDni();
socio.getNumSocio();
socio.estaActivoSocio();
```

Si tienes un grupo:

```java
Grupo grupo = ...;

grupo.registrarSocio(socio);
grupo.mostrarSocioGrupo();
```

Y si tienes un gimnasio:

```java
Gimnasio gimnasio = ...;

gimnasio.registrarSocio(socio);
gimnasio.buscarSocio(socio);
```

La pregunta que debes hacerte es: **¿qué objeto tengo y en qué clase está declarado el método que quiero llamar?**

Por ejemplo, `registrarSocio(socio)` de `Grupo` se llama desde un objeto `Grupo`; `registrarSocio(socio)` de `Gimnasio` se llama desde un objeto `Gimnasio`. Aunque los métodos tengan el mismo nombre, pertenecen a clases distintas.

## 5.5. ¿Cómo se relacionan dos clases mediante objetos?

Una clase puede guardar un objeto de otra clase como atributo.

En DAW Fitness, un grupo tiene un entrenador:

```java
private Entrenador entrenador;
```

Eso significa que cada objeto `Grupo` puede guardar una referencia a un objeto `Entrenador`.

Por eso, si tienes un grupo, puedes acceder al entrenador que tiene asignado:

```java
grupo.getEntrenador().getDni();
```

Se lee así:

1. `grupo`: tengo un objeto Grupo.
2. `getEntrenador()`: obtengo el objeto Entrenador guardado dentro del grupo.
3. `getDni()`: llamo al método del entrenador obtenido.

Antes de encadenar llamadas, asegúrate de que los objetos no sean `null`. Si el grupo todavía no tiene entrenador, `getEntrenador()` podría devolver `null`.

Otro ejemplo: un grupo tiene un array de socios. Para llegar a un socio concreto se recorre el array:

```java
for (int i = 0; i < socios.length; i++) {
    if (socios[i] != null) {
        socios[i].getDni();
    }
}
```

## 5.6. Herencia: ¿qué puedo utilizar desde una clase hija?

Si una clase hereda de otra con `extends`, la clase hija hereda sus métodos y atributos accesibles.

Ejemplo:

```java
public class Socio extends Persona {
    private String numSocio;
}
```

`Socio` hereda de `Persona`. Por eso, un objeto `Socio` puede utilizar métodos públicos heredados como:

```java
socio.getDni();
socio.getNombre();
```

Y también puede utilizar sus propios métodos:

```java
socio.getNumSocio();
socio.estaActivoSocio();
```

No necesitas crear otro objeto `Persona` para consultar el DNI del socio. El propio objeto `Socio` ya tiene la parte heredada de `Persona`.

**Importante:** la herencia no significa que desde cualquier clase puedas escribir `getDni()` sin más. Necesitas estar dentro de un contexto que tenga acceso a ese método, normalmente mediante un objeto, como `socio.getDni()`, o desde la propia clase hija cuando corresponda.

## 5.7. `super` y `this`: ¿para qué sirven?

- `super(...)`: llama al constructor de la clase padre. Por ejemplo, desde el constructor de `Socio`, `super(dni, nombre, apellido, telefono)` inicializa la parte heredada de `Persona`.
- `super.toString()`: llama al `toString()` de la clase padre para reutilizar sus datos.
- `this`: se refiere al objeto actual. Por ejemplo, `this.socios` es el array de socios del gimnasio actual, y `this.nombre` es el atributo `nombre` de ese objeto.

Ejemplo de idea:

```java
public Socio(...) {
    super(...); // Inicializa los datos heredados de Persona
    this.numSocio = ...; // Inicializa un atributo propio de Socio
}
```

## 5.8. ¿Cómo paso un objeto de una clase a un método de otra?

Un método puede recibir un objeto como parámetro. Así una clase puede trabajar con objetos creados en otra clase.

Por ejemplo:

```java
public boolean registrarSocio(Socio socio) {
    // Aquí puedo utilizar el objeto recibido:
    // socio.getDni()
    // socio.getNumSocio()
    // socio.estaActivoSocio()
}
```

Cuando llamas al método, le pasas el objeto:

```java
gimnasio.registrarSocio(socio);
```

El parámetro `Socio socio` recibe ese objeto. Dentro del método puedes utilizar sus métodos públicos.

También puedes pasar dos objetos:

```java
gimnasio.anadirSocioGrupo(socio, grupo);
```

El método recibe el socio y el grupo para comprobarlos y relacionarlos.

## 5.9. Resumen rápido: ¿qué pongo antes del punto?

| Lo que tienes | Cómo accedes |
|---|---|
| Un objeto llamado `socio` | `socio.getDni()` |
| Un array llamado `socios` | `socios[i].getDni()` |
| Un objeto gimnasio | `gimnasio.buscarSocio(socio)` |
| Un objeto grupo que guarda un entrenador | `grupo.getEntrenador().getDni()` |
| El objeto actual dentro de su clase | `this.socios` |
| La parte heredada de la clase padre | `super.toString()` |

**Truco para el examen:** mira siempre qué hay a la izquierda del punto. Si es un objeto, llamas a un método de ese objeto. Si es un array, primero tienes que indicar qué posición quieres (`[i]`). Si quieres llamar a un método de otra clase, necesitas tener un objeto de esa clase, normalmente recibido como parámetro, guardado como atributo o recuperado mediante una búsqueda.
