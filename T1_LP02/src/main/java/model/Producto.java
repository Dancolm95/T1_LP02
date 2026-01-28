package model;

import jakarta.persistence.*;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prod")
    private Integer idProd;

    @Column(name = "nom_prod", nullable = false, length = 60)
    private String nomProd;

    @ManyToOne
    @JoinColumn(name = "id_cate", nullable = false)
    private Categoria categoria;

    @Column(name = "stock_actual", nullable = false)
    private Integer stockActual;

    // getters y setters
}
