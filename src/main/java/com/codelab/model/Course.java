package com.codelab.model;

public class Course {
    private final String slug;
    private final String nombre;
    private final String nivel;
    private final String descripcion;
    private final String instructor;

    public Course(String slug, String nombre, String nivel, String descripcion, String instructor) {
        this.slug = slug;
        this.nombre = nombre;
        this.nivel = nivel;
        this.descripcion = descripcion;
        this.instructor = instructor;
    }

    public String getSlug() { return slug; }
    public String getNombre() { return nombre; }
    public String getNivel() { return nivel; }
    public String getDescripcion() { return descripcion; }
    public String getInstructor() { return instructor; }
}
