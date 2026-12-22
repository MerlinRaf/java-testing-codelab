package com.codelab.model;

import java.util.List;

public class Course {
    private final String slug;
    private final String nombre;
    private final String nivel;
    private final String descripcion;
    private final String instructor;
    private final String duracion;
    private final String precio;
    private final List<String> temario;

    public Course(String slug, String nombre, String nivel, String descripcion, String instructor,
                  String duracion, String precio, List<String> temario) {
        this.slug = slug;
        this.nombre = nombre;
        this.nivel = nivel;
        this.descripcion = descripcion;
        this.instructor = instructor;
        this.duracion = duracion;
        this.precio = precio;
        this.temario = temario;
    }

    public String getSlug() { return slug; }
    public String getNombre() { return nombre; }
    public String getNivel() { return nivel; }
    public String getDescripcion() { return descripcion; }
    public String getInstructor() { return instructor; }
    public String getDuracion() { return duracion; }
    public String getPrecio() { return precio; }
    public List<String> getTemario() { return temario; }
}
