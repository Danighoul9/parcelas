package com.daw.parcelas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;


@Entity(name = "sensors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Sensor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "{sensor.name.obligatorio}")
    @Size(max = 60, message = "{sensor.name.longitud}")
    private String name;

    @NotBlank(message = "{sensor.model.obligatorio}")
    @Size(max = 60, message = "{sensor.model.longitud}")
    private String model;

    @NotBlank(message = "{sensor.unidadMedida.obligatoria}")
    private String unidadMedida;

    @NotBlank(message = "{sensor.estado.obligatorio}")
    private String estado;

    @NotNull(message = "{sensor.tipo.obligatorio}")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "tipo_sensor")
    private TipoSensor tipo;

    @NotNull(message = "{sensor.latitud.obligatoria}")
    private Double latitud;

    @NotNull(message = "{sensor.longitud.obligatoria}")
    private Double longitud;

    @NotNull(message = "{sensor.fechaInstalacion.obligatoria}")
    @PastOrPresent(message = "{sensor.fechaInstalacion.futura}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Column(name = "fecha_instalacion", nullable = false)
    private LocalDate fechaInstalacion;


    // Relacion ManyToOne con la clase Parcela
    // NO ponemos el notNull porque al crear un sensor no se le asigna parcela
    //@NotNull(message = "{sensor.parcela.obligatoria}")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parcela_id", nullable = false)
    private Parcela parcela;


    // Atributo codigo con validaciones y restricciones
    @NotBlank(message = "{sensor.codigo.obligatorio}")
    @Size(max = 20, message = "{sensor.codigo.longitud}")
    @Column(nullable = false, unique = true, length = 20)
    private String codigo;


}