package utng.gtid2.adcl.modelo;

public class Empresa {
    private int idEmpresa;
    private String nombreEmpresa;
    private String razonSocial;
    private String rfc;
    private String sector;
    private int numeroEmpleados;
    private String email;

    public Empresa(){}

    

    public Empresa(int idEmpresa, String nombreEmpresa, String razonSocial, String rfc, String sector,
            int numeroEmpleados, String email) {
        this.idEmpresa = idEmpresa;
        this.nombreEmpresa = nombreEmpresa;
        this.razonSocial = razonSocial;
        this.rfc = rfc;
        this.sector = sector;
        this.numeroEmpleados = numeroEmpleados;
        this.email = email;
    }



    public int getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(int idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getRfc() {
        return rfc;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public int getNumeroEmpleados() {
        return numeroEmpleados;
    }

    public void setNumeroEmpleados(int numeroEmpleados) {
        this.numeroEmpleados = numeroEmpleados;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return razonSocial;
    }

    public String getContactoEmail() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int getNumEmpleados() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    
    
}
