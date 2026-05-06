package co.edu.uniquindio.poo.Model;

public class Impresora3D extends ImpresoraMadre {

    public Impresora3D(String nombreImpresora, EstadoImpresora estadoActual) {
        super(nombreImpresora, estadoActual);
    }

    @Override
    public void imprimir(Documento documento) {
        estadoActual = EstadoImpresora.IMPRIMIENDO;
        System.out.println("Imprimiendo en 3D: " + documento.getTitulo());
    }
}