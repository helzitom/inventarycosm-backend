package com.cosmetics.inventarycosm_backend.categoria;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;


/**
 * Entidad categoria (para los productos xd)
 */
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    private String descripcion;

    public Categoria(String nombre, String descripcion) {
        // Validamos que el nombre no ingrese vacio al constructor  con el método
        //  creado anteriormente porque es obligatoriopara JPA),
        //  si no lanzará error
        validarNombre(nombre);

        //Si todo sale bien, se establece le nombre y descripcion (esta última es opcional
        //asi que puede quedar vacía sin problemas
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public Long getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * Método para actualizar la descripcion o nombre de la categoría*/
    public void actualizar(String nombre, String descripcion){

        //De la misma forma que el constructor, se válida el nombre
        // de la categoría antes de ingresarla/establecerla
        validarNombre(nombre);

        //Si todo bien, se prosigue a actulizar los valores
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    /**
     * Método para validar que el nombre ingresado no llegue vacio/nulo*/
    public void validarNombre(String nombre){
        if (nombre == null || nombre.isBlank()){
            //Si es que llega vacio se lanza excepcion
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
    }
}

