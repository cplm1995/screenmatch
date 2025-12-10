package com.aluracursos.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DatosSerie {
     @JsonAlias("Title") String titulo;
     @JsonAlias("totalSeasons") Integer totalTemporadas;
     @JsonAlias("imdbRating") String evaluacion;
    // private String poster;
    // private String genero;
    // private String actores;
    // private String sinopsis;
    // private String fechaLanzamiento;
}
