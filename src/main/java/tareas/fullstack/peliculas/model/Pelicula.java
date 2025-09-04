package tareas.fullstack.peliculas.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "PELICULA")
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 255)
    private String titulo;

    @NotNull
    @Min(1888)
    @Max(2100)
    @Column(name = "ANIO")
    private Integer anio;

    @NotBlank
    @Size(max = 255)
    private String director;

    @Size(max = 200)
    private String genero;

    @Size(max = 400)
    private String sinopsis;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    @JsonProperty("año")
    public Integer getAnio() { return anio; }
    @JsonProperty("año")
    public void setAnio(Integer anio) { this.anio = anio; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    @JsonProperty("género")
    public String getGenero() { return genero; }
    @JsonProperty("género")
    public void setGenero(String genero) { this.genero = genero; }

    public String getSinopsis() { return sinopsis; }
    public void setSinopsis(String sinopsis) { this.sinopsis = sinopsis; }
}
