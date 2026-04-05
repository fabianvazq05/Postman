package fes.aragon.apiLibros.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data; // Si usas Lombok, si no, bórralo y crea Getters/Setters

@Entity
@Table(name = "libros")
@Data
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    private String autor;

    @NotBlank(message = "La editorial es obligatoria")
    private String editorial;

    @Email(message = "El correo electrónico debe ser válido")
    @NotBlank(message = "El correo de la editorial es obligatorio")
    @Column(name = "correo_editorial")
    private String correoEditorial;

    @Positive(message = "El precio debe ser mayor a cero")
    private Double precio;

    @NotBlank(message = "El género es obligatorio")
    private String genero;
}