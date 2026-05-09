package com.portfolio.app;

import java.util.List;

public class Projeto {
    private String titulo;
    private String descricao;
    private String tecnologia;
    private String icone;
    private String link;

    public Projeto(String titulo, String descricao, String tecnologia, String icone, String link) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.tecnologia = tecnologia;
        this.icone = icone;
        this.link = link;
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public String getTecnologia() { return tecnologia; }
    public String getIcone() { return icone; }
    public String getLink() { return link; }
}
