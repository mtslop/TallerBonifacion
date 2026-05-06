package co.edu.uniquindio.poo.Model;

public class ColaImpresora extends Thread {

    private Impresora impresoraAsignada;
    private CentroImpresion centroImpresion;

    public ColaImpresora(Impresora impresoraAsignada, CentroImpresion centroImpresion) {
        this.impresoraAsignada = impresoraAsignada;
        this.centroImpresion = centroImpresion;
    }

    public Impresora getImpresoraAsignada() {
        return impresoraAsignada;
    }

    public void setImpresoraAsignada(Impresora impresoraAsignada) {
        this.impresoraAsignada = impresoraAsignada;
    }

    public CentroImpresion getCentroImpresion() {
        return centroImpresion;
    }

    public void setCentroImpresion(CentroImpresion centroImpresion) {
        this.centroImpresion = centroImpresion;
    }

    @Override
    public void run() {
        while (true) {
            Documento doc = centroImpresion.tomarDocumento();
            if (impresoraAsignada.getEstado() == EstadoImpresora.CONECTADA) {
                impresoraAsignada.imprimir(doc);
            }
        }
    }

    @Override
    public String toString() {
        return "HiloImpresora{" +
                "impresoraAsignada=" + impresoraAsignada +
                '}';
    }
}