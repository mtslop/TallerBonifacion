package co.edu.uniquindio.poo.Model;

public class Departamento {

    private String nombreDepartamento;
    private CentroImpresion centroImpresion;

    public Departamento(String nombreDepartamento, CentroImpresion centroImpresion) {
        this.nombreDepartamento = nombreDepartamento;
        this.centroImpresion = centroImpresion;
    }

    public String getNombreDepartamento() {
        return nombreDepartamento;
    }

    public void setNombreDepartamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
    }

    public CentroImpresion getCentroImpresion() {
        return centroImpresion;
    }

    public void setCentroImpresion(CentroImpresion centroImpresion) {
        this.centroImpresion = centroImpresion;
    }

    public void enviarDocumento(String tituloDocumento) {
        Documento doc = new Documento(tituloDocumento, this);
        centroImpresion.recibirDocumento(doc);
    }

    @Override
    public String toString() {
        return "Departamento{" +
                "nombreDepartamento='" + nombreDepartamento + '\'' +
                '}';
    }
}