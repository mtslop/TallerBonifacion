package co.edu.uniquindio.poo.Model;

public abstract class ImpresoraMadre implements Impresora {

    protected String nombreImpresora;
    protected EstadoImpresora estadoActual;

    public ImpresoraMadre(String nombreImpresora, EstadoImpresora estadoActual) {
        this.nombreImpresora = nombreImpresora;
        this.estadoActual = estadoActual;
    }

    @Override
    public String getNombreImpresora() {
        return nombreImpresora;
    }

    public void setNombreImpresora(String nombreImpresora) {
        this.nombreImpresora = nombreImpresora;
    }

    @Override
    public EstadoImpresora getEstado() {
        return estadoActual;
    }

    public void setEstadoActual(EstadoImpresora estadoActual) {
        this.estadoActual = estadoActual;
    }

    @Override
    public void conectar() {
        estadoActual = EstadoImpresora.CONECTADA;
        System.out.println(nombreImpresora + " conectada.");
    }

    @Override
    public void desconectar() {
        estadoActual = EstadoImpresora.DESCONECTADA;
        System.out.println(nombreImpresora + " desconectada.");
    }

    @Override
    public abstract void imprimir(Documento documento);

    @Override
    public String toString() {
        return "Impresora{" +
                "nombre='" + nombreImpresora + '\'' +
                ", estado=" + estadoActual +
                '}';
    }
}