package utng.gtid2.adcl.modelo;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Criterios {
    private int idCriterio;
    private String idCategoria;
    private String descripcion;
    private  double peso;
    private String nombreCategoria;

    //Esto sirve para aparecer cuando el texto cumple
    private final StringProperty cumplimientoSeleccionado = new SimpleStringProperty("Cumple");
    private final StringProperty observacionesCapturadas = new SimpleStringProperty("");


    private Criterios(){}


    public Criterios(int idCriterio, String idCategoria, String descripcion, double peso) {
        this.idCriterio = idCriterio;
        this.idCategoria = idCategoria;
        this.descripcion = descripcion;
        this.peso = peso;
    }


    public int getIdCriterio() {
        return idCriterio;
    }


    public void setIdCriterio(int idCriterio) {
        this.idCriterio = idCriterio;
    }


    public String getIdCategoria() {
        return idCategoria;
    }


    public void setIdCategoria(String idCategoria) {
        this.idCategoria = idCategoria;
    }


    public String getDescripcion() {
        return descripcion;
    }


    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }


    public double getPeso() {
        return peso;
    }


    public void setPeso(double peso) {
        this.peso = peso;
    }


    public String getNombreCategoria() {
        return nombreCategoria;
    }


    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }


    public StringProperty getCumplimientoSeleccionado() {
        return cumplimientoSeleccionado;
    }


    public StringProperty getObservacionesCapturadas() {
        return observacionesCapturadas;
    }

    @Override
    public String toString() {
        return descripcion;
    }
    
    
}
