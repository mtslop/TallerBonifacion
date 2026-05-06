package co.edu.uniquindio.poo.Model;

import java.util.LinkedList;
import java.util.Queue;

public class CentroImpresion {

    private Queue<Documento> colaDocumentos;
    private GestorImpresora gestorImpresoras;

    public CentroImpresion() {
        this.colaDocumentos = new LinkedList<>();
        this.gestorImpresoras = new GestorImpresora();
    }

    public Queue<Documento> getColaDocumentos() {
        return colaDocumentos;
    }

    public void setColaDocumentos(Queue<Documento> colaDocumentos) {
        this.colaDocumentos = colaDocumentos;
    }

    public GestorImpresora getGestorImpresoras() {
        return gestorImpresoras;
    }

    public void setGestorImpresoras(GestorImpresora gestorImpresoras) {
        this.gestorImpresoras = gestorImpresoras;
    }

    public synchronized void recibirDocumento(Documento doc) {
        colaDocumentos.add(doc);
        notifyAll();
    }

    public synchronized Documento tomarDocumento() {
        while (colaDocumentos.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return colaDocumentos.poll();
    }

    public synchronized String imprimirDocumentosEnOrden() {

        if (colaDocumentos.isEmpty()) {
            return "No hay documentos en la cola.";
        }

        LinkedList<Impresora> impresorasConectadas = new LinkedList<>();
        for (Impresora imp : gestorImpresoras.getListaImpresoras()) {
            if (imp.getEstado() == EstadoImpresora.CONECTADA) {
                impresorasConectadas.add(imp);
            }
        }

        if (impresorasConectadas.isEmpty()) {
            return "No hay impresoras conectadas para imprimir.";
        }

        StringBuilder resultado = new StringBuilder("Documentos impresos en orden:\n");
        int turno = 0;

        while (!colaDocumentos.isEmpty()) {
            Documento doc = colaDocumentos.poll();

            Impresora impresoraAsignada = impresorasConectadas.get(turno % impresorasConectadas.size());
            impresoraAsignada.imprimir(doc);

            resultado.append("- ").append(doc.getTitulo())
                    .append(" (desde ").append(doc.getOrigen().getNombreDepartamento())
                    .append(") impreso en: ").append(impresoraAsignada.getNombreImpresora()).append("\n");

            turno++;
        }

        return resultado.toString();
    }

    @Override
    public String toString() {
        return "CentroImpresion{" +
                "colaDocumentos=" + colaDocumentos +
                ", gestorImpresoras=" + gestorImpresoras +
                '}';
    }
}
