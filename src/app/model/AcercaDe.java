
package app.model;

public class AcercaDe {
    private int id;
    private String carne;
    private String nombres;
    private String numeroCarne;
    private String fotoPath;
    private String proyecto;
    private String version;
    private String fecha;
    public AcercaDe() {}
    // getters and setters
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getCarne(){return carne;} public void setCarne(String carne){this.carne=carne;}
    public String getNombres(){return nombres;} public void setNombres(String nombres){this.nombres=nombres;}
    public String getNumeroCarne(){return numeroCarne;} public void setNumeroCarne(String numeroCarne){this.numeroCarne=numeroCarne;}
    public String getFotoPath(){return fotoPath;} public void setFotoPath(String fotoPath){this.fotoPath=fotoPath;}
    public String getProyecto(){return proyecto;} public void setProyecto(String proyecto){this.proyecto=proyecto;}
    public String getVersion(){return version;} public void setVersion(String version){this.version=version;}
    public String getFecha(){return fecha;} public void setFecha(String fecha){this.fecha=fecha;}
}
