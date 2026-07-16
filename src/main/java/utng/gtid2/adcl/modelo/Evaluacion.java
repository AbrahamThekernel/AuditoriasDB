package utng.gtid2.adcl.modelo;

import java.time.LocalDate;

public class Evaluacion {
    private int idEvaluacion;
    private int idAuditoria;
    private int idCriterio;
    private String cumplimiento;
    private String obsevaciones;
    private String evidenciaRef;
    private LocalDate fechaCaptura;

    //Auxiliares para mostrar en las tablas
    private String descripcionCriterio;
    private String nombreCategoria;

    public Evaluacion(){}

    

    public Evaluacion(int idAuditoria, int idCriterio, String cumplimiento, String obsevaciones, String evidenciaRef) {
        this.idAuditoria = idAuditoria;
        this.idCriterio = idCriterio;
        this.cumplimiento = cumplimiento;
        this.obsevaciones = obsevaciones;
        this.evidenciaRef = evidenciaRef;
    }
    private String observaciones;
    public String getObservaciones() {
    return observaciones;
}

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }



    public int getIdEvaluacion() {
        return idEvaluacion;
    }

    public void setIdEvaluacion(int idEvaluacion) {
        this.idEvaluacion = idEvaluacion;
    }

    public int getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(int idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public int getIdCriterio() {
        return idCriterio;
    }

    public void setIdCriterio(int idCriterio) {
        this.idCriterio = idCriterio;
    }

    public String getCumplimiento() {
        return cumplimiento;
    }

    public void setCumplimiento(String cumplimiento) {
        this.cumplimiento = cumplimiento;
    }

    public String getObsevaciones() {
        return obsevaciones;
    }

    public void setObsevaciones(String obsevaciones) {
        this.obsevaciones = obsevaciones;
    }

    public String getEvidenciaRef() {
        return evidenciaRef;
    }

    public void setEvidenciaRef(String evidenciaRef) {
        this.evidenciaRef = evidenciaRef;
    }

    public LocalDate getFechaCaptura() {
        return fechaCaptura;
    }

    public void setFechaCaptura(LocalDate fechaCaptura) {
        this.fechaCaptura = fechaCaptura;
    }

    public String getDescripcionCriterio() {
        return descripcionCriterio;
    }

    public void setDescripcionCriterio(String descripcionCriterio) {
        this.descripcionCriterio = descripcionCriterio;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }
    
}
