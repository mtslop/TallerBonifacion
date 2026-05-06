package co.edu.uniquindio.poo.Model;

public class Documento {

    private String titulo;
    private Departamento origen;

    public Documento(String titulo, Departamento origen) {
        this.titulo = titulo;
        this.origen = origen;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Departamento getOrigen() {
        return origen;
    }

    public void setOrigen(Departamento origen) {
        this.origen = origen;
    }

    @Override
    public String toString() {
        return "Documento{" +
                "titulo='" + titulo + '\'' +
                ", origen=" + origen.getNombreDepartamento() +
                '}';
    }
}