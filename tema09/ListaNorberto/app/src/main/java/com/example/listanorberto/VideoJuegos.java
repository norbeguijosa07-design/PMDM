package com.example.listanorberto;

public class VideoJuegos {
    private int id;
    private String titulo;
    private String plataforma;
    private String imagen;
    public VideoJuegos(int id, String titulo, String plataforma, String imagen) {
        this.id = id;
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.imagen = imagen;
    }
    public String getTitulo() {
        return titulo;
    }
    public String getPlataforma() {
        return plataforma;
    }
    public String getImagen() {
        return imagen;
    }
    public int getId() {
        return id;
    }

}
