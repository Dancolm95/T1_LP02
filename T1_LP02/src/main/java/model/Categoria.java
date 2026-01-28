package model;

import jakarta.persistence.*;

@Entity
@Table(name = "categoria")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cate")
    private Integer idCate;

    @Column(nullable = false, length = 50)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(name = "frecuencia_compra", nullable = false)
    private FrecuenciaCompra frecuenciaCompra;

    // getters y setters
}
