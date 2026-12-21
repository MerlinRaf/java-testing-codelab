package com.codelab.model;

public class Task {
    private final long id;
    private final String titulo;
    private boolean completada;

    public Task(long id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.completada = false;
    }

    public long getId() { return id; }
    public String getTitulo() { return titulo; }
    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }
}
