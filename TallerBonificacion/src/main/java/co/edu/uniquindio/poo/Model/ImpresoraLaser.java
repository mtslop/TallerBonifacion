package co.edu.uniquindio.poo.Model;

public class ImpresoraLaser extends ImpresoraMadre {

    public ImpresoraLaser(String nombreImpresora, EstadoImpresora estadoActual) {
        super(nombreImpresora, estadoActual);
    }

    @Override
    public void imprimir(Documento documento) {
        estadoActual = EstadoImpresora.IMPRIMIENDO;
        System.out.println("Imprimiendo a laser: " + documento.getTitulo());
    }
}