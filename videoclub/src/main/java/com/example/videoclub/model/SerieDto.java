package com.example.videoclub.model;

public class SerieDto {

    private Long id;
    private String nombreSerie;
    private String generoSerie;
    private Integer numeroCapitulos;
    private Boolean visto;

    public SerieDto() {}

    public SerieDto(Long id, String nombreSerie, String generoSerie,
                    Integer numeroCapitulos, Boolean visto) {
        this.id = id;
        this.nombreSerie = nombreSerie;
        this.generoSerie = generoSerie;
        this.numeroCapitulos = numeroCapitulos;
        this.visto = visto;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombreSerie() { return nombreSerie; }
    public void setNombreSerie(String nombreSerie) { this.nombreSerie = nombreSerie; }

    public String getGeneroSerie() { return generoSerie; }
    public void setGeneroSerie(String generoSerie) { this.generoSerie = generoSerie; }

    public Integer getNumeroCapitulos() { return numeroCapitulos; }
    public void setNumeroCapitulos(Integer numeroCapitulos) { this.numeroCapitulos = numeroCapitulos; }

    public Boolean getVisto() { return visto; }
    public void setVisto(Boolean visto) { this.visto = visto; }
}