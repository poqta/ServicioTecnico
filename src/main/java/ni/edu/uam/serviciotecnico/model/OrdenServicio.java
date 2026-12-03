package ni.edu.uam.serviciotecnico.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class OrdenServicio {

    private int idOrden;
    private int idCliente;
    private LocalDate fechaOrden;
    private String tipoServicio;
    private BigDecimal costo;
    private String estado;

    public OrdenServicio() {
    }

    public OrdenServicio(int idOrden, int idCliente,
                         LocalDate fechaOrden, String tipoServicio,
                         BigDecimal costo, String estado) {
        this.idOrden = idOrden;
        this.idCliente = idCliente;
        this.fechaOrden = fechaOrden;
        this.tipoServicio = tipoServicio;
        this.costo = costo;
        this.estado = estado;
    }

    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public LocalDate getFechaOrden() {
        return fechaOrden;
    }

    public void setFechaOrden(LocalDate fechaOrden) {
        this.fechaOrden = fechaOrden;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}