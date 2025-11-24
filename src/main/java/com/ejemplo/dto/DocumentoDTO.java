package com.ejemplo.dto;

public class DocumentoDTO {

    private String id;
    private String texto;

    public DocumentoDTO() {}

    public DocumentoDTO(String id, String texto) {
        this.id = id;
        this.texto = texto;
    }

    // Getters y setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }
}
