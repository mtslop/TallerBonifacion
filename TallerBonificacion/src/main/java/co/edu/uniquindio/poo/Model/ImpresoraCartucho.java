package co.edu.uniquindio.poo.Model;

public class ImpresoraCartucho extends ImpresoraMadre {

    public ImpresoraCartucho(String nombreImpresora, EstadoImpresora estadoActual) {
        super(nombreImpresora, estadoActual);
    }

    @Override
    public void imprimir(Documento documento) {
        estadoActual = EstadoImpresora.IMPRIMIENDO;
        System.out.println("Imprimiendo con cartucho: " + documento.getTitulo());
    }
}