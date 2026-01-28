package model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "inventario")
public class Inventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nro_inventario")
    private Integer nroInventario;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @ManyToOne
    @JoinColumn(name = "id_prod", nullable = false)
    private Producto producto;

    @Column(name = "costo_ingreso", nullable = false)
    private Double costoIngreso;

    @Column(name = "motivo_ingreso", nullable = false, length = 100)
    private String motivoIngreso;

    @Transient // ⬅ NO se persiste, NO se serializa
    private int estado;

    // getters y setters
    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

	public Integer getNroInventario() {
		return nroInventario;
	}

	public void setNroInventario(Integer nroInventario) {
		this.nroInventario = nroInventario;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public Double getCostoIngreso() {
		return costoIngreso;
	}

	public void setCostoIngreso(Double costoIngreso) {
		this.costoIngreso = costoIngreso;
	}

	public String getMotivoIngreso() {
		return motivoIngreso;
	}

	public void setMotivoIngreso(String motivoIngreso) {
		this.motivoIngreso = motivoIngreso;
	}

}

