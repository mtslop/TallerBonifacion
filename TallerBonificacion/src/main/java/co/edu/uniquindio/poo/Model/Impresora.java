package co.edu.uniquindio.poo.Model;

public interface Impresora {

    void imprimir(Documento documento);
    void conectar();
    void desconectar();
    EstadoImpresora getEstado();
    String getNombreImpresora();
}